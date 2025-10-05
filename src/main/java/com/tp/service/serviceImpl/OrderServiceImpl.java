package com.tp.service.serviceImpl;
import com.tp.constants.ExceptionConstant;
import com.tp.exceptions.*;
import com.tp.model.dto.*;
import com.tp.model.entities.*;
import com.tp.model.enums.OrderStatus;
import com.tp.repository.*;
import com.tp.service.EmailService;
import com.tp.service.OrderService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;



@Transactional
@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final ModelMapper modelMapper;
    private final UserRepository userRepository;
    private final InventoryRepository inventoryRepository;
    private final CartRepository cartRepository;
    private final EmailService emailService;
    private final CartItemRepository cartItemRepository;
    private final AddressRepository addressRepository;

    @Override
    public OrderResponseDto createOrder(OrderDto orderDto) {
        Optional<User> userOptional = userRepository.findById(orderDto.getUserId());
        if (userOptional.isEmpty()) {
            throw new UserNotFoundException(ExceptionConstant.USER_NOT_FOUND);
        }
        User user = userOptional.get();
        Cart cart = user.getCart();
        Optional<Address> addressOptional=addressRepository.findById(orderDto.getOrderId());
        if (!addressOptional.isPresent()){
            throw new AddressIsNotPresent(ExceptionConstant.ADDRESS_IS_NOT_PRESENT);
        }

        List<CartItem> cartItemList = new ArrayList<>(cart.getCartItems());

        if (cartItemList.isEmpty()) {
            throw new CartIsEmpty(ExceptionConstant.CART_IS_EMPTY);
        }

        double totalPrice = 0.0;

        for (CartItem item : cartItemList) {
            Product product = item.getProduct();
            int quantity = item.getQuantity();

            if (quantity > product.getMaxPurchaseQuantity()) {
                throw new CanNotPurchaseMoreThenMaxQuantity(
                        "Cannot purchase more than " + product.getMaxPurchaseQuantity() +
                                " units of product: " + product.getName());
            }
            Inventory inventory = product.getInventory();
            if (inventory.getAvailableStock() < quantity) {
                throw new ProductIsOutOfStock(product.getName() + " " + ExceptionConstant.PRODUCT_IS_OUTOFSTOCK);
            }
            inventory.setAvailableStock(inventory.getAvailableStock() - quantity);
            inventory.setReservedStock(inventory.getReservedStock() + quantity);
            inventoryRepository.save(inventory);

            totalPrice += (product.getPrice() - product.getDiscount()) * quantity;
        }
        Address address=addressOptional.get();
        Order order = new Order();
        order.setUser(user);
        order.setTotalAmount(totalPrice);
        order.setAddress(address);
        order.setStatus(OrderStatus.PENDING);

        List<OrderItem> orderItemList = new ArrayList<>();
        for (CartItem cartItem : cartItemList) {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(cartItem.getProduct());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItemList.add(orderItem);
        }
        order.setOrderItems(orderItemList);
        Order savedOrder = orderRepository.save(order);

        List<OrderItemDto> orderItemDtos = savedOrder.getOrderItems().stream()
                .map(orderItem -> {
                    OrderItemDto dto = new OrderItemDto();
                    dto.setId(orderItem.getId());
                    dto.setOrderId(savedOrder.getId());
                    dto.setProductId(orderItem.getProduct().getId());
                    dto.setProductName(orderItem.getProduct().getName());
                    dto.setQuantity(orderItem.getQuantity());
                    return dto;
                })
                .collect(Collectors.toList());


        cartItemRepository.deleteByCart(cart);
        cart.getCartItems().clear();
        cartRepository.save(cart);

        emailService.sendOrderPlacedMail(
                user.getEmail(),
                user.getName(),
                savedOrder,
                savedOrder.getOrderItems(),
                savedOrder.getAddress()
        );
        return new OrderResponseDto(
                savedOrder.getId(),
                user.getId(),
                savedOrder.getStatus(),
                totalPrice,
                savedOrder.getPurchaseDate(),
                null,
                orderItemDtos

        );
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Override
    public OrderResponseDto updateOrderStatus(int orderId, String status) {
        Optional<Order> orderOptional = orderRepository.findById(orderId);
        if (orderOptional.isEmpty()) {
            throw new OrderNotAvailable(ExceptionConstant.ORDER_IS_NOT_AVAILABLE);
        }

        Order order = orderOptional.get();
        User user = order.getUser();
        List<OrderItem> orderItemList = new ArrayList<>(order.getOrderItems());

        List<OrderItemDto> orderItemDtos = orderItemList.stream()
                .map(item -> new OrderItemDto(
                        item.getId(),
                        order.getId(),
                        item.getProduct().getId(),
                        item.getProduct().getName(),
                        item.getQuantity()
                ))
                .collect(Collectors.toList());

        LocalDateTime deliveredDate = null;

        if (status.equalsIgnoreCase("DELIVERED")) {
            order.setStatus(OrderStatus.DELIVERED);
            deliveredDate = LocalDateTime.now();

            for (OrderItem orderItem : orderItemList) {
                Inventory inventory = orderItem.getProduct().getInventory();
                inventory.setReservedStock(inventory.getReservedStock() - orderItem.getQuantity());
                inventoryRepository.save(inventory);
            }
            order.setDeliveredDate(deliveredDate);
            orderRepository.save(order);
            emailService.sendOrderDeliveredMail(user.getEmail(), user.getName(), orderItemList);

            return new OrderResponseDto(
                    order.getId(),
                    user.getId(),
                    order.getStatus(),
                    order.getTotalAmount(),
                    order.getPurchaseDate(),
                    deliveredDate,
                    orderItemDtos
            );
        } else if (status.equalsIgnoreCase("CANCELLED")) {
            order.setStatus(OrderStatus.CANCELLED);

            for (OrderItem orderItem : orderItemList) {
                int quantity = orderItem.getQuantity();
                Inventory inventory = orderItem.getProduct().getInventory();
                inventory.setReservedStock(inventory.getReservedStock() - quantity);
                inventory.setAvailableStock(inventory.getAvailableStock() + quantity);
                inventoryRepository.save(inventory);
            }

            orderRepository.save(order);
            emailService.sendOrderCancelledMail(user.getEmail(), user.getName(), orderItemList);

            return new OrderResponseDto(
                    order.getId(),
                    user.getId(),
                    order.getStatus(),
                    order.getTotalAmount(),
                    order.getPurchaseDate(),
                    null,
                    orderItemDtos
            );
        } else {
            throw new IllegalArgumentException("Invalid order status: " + status);
        }
    }

    @Override
    @PreAuthorize("hasRole('USER')")
    public OrderResponseDto cancelOrder(int orderId) {
        Optional<Order> orderOptional = orderRepository.findById(orderId);
        if (orderOptional.isEmpty()) {
            throw new OrderNotAvailable(ExceptionConstant.ORDER_IS_NOT_AVAILABLE);
        }

        Order order = orderOptional.get();
        User user = order.getUser();
        List<OrderItem> orderItemList = new ArrayList<>(order.getOrderItems());

        List<OrderItemDto> orderItemDtos = orderItemList.stream()
                .map(item -> new OrderItemDto(
                        item.getId(),
                        order.getId(),
                        item.getProduct().getId(),
                        item.getProduct().getName(),
                        item.getQuantity()
                ))
                .collect(Collectors.toList());

        order.setStatus(OrderStatus.CANCELLED);

        // Inventory restore logic
        for (OrderItem orderItem : orderItemList) {
            int quantity = orderItem.getQuantity();
            Inventory inventory = orderItem.getProduct().getInventory();
            inventory.setReservedStock(inventory.getReservedStock() - quantity);
            inventory.setAvailableStock(inventory.getAvailableStock() + quantity);
            inventoryRepository.save(inventory);
        }

        orderRepository.save(order);


        emailService.sendOrderCancelledMail(user.getEmail(), user.getName(), orderItemList);

        return new OrderResponseDto(
                order.getId(),
                user.getId(),
                order.getStatus(),
                order.getTotalAmount(),
                order.getPurchaseDate(),
                null,
                orderItemDtos
        );
    }

    @Override
    @PreAuthorize("hasRole('USER')")
    public OrderResponseDto updateOrderAddress(int orderId, int newAddressId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotAvailable(ExceptionConstant.ORDER_IS_NOT_AVAILABLE));

        Address newAddress = addressRepository.findById(newAddressId)
                .orElseThrow(() -> new AddressIsNotPresent(ExceptionConstant.ADDRESS_IS_NOT_PRESENT));

        order.setAddress(newAddress);
        orderRepository.save(order);

        List<OrderItemDto> itemDtos = order.getOrderItems().stream()
                .map(item -> new OrderItemDto(
                        item.getId(),
                        order.getId(),
                        item.getProduct().getId(),
                        item.getProduct().getName(),
                        item.getQuantity()
                )).collect(Collectors.toList());

        return new OrderResponseDto(
                order.getId(),
                order.getUser().getId(),
                order.getStatus(),
                order.getTotalAmount(),
                order.getPurchaseDate(),
                order.getDeliveredDate(),
                itemDtos
        );
    }

    @Override
    @PreAuthorize("hasRole('USER')")
    public List<OrderResponseDto> getOrdersByUserId(int userId) {
        Optional<User> userOptional = userRepository.findById(userId);
        if (userOptional.isEmpty()) {
            throw new UserNotFoundException(ExceptionConstant.USER_NOT_FOUND);
        }

        List<Order> orders = orderRepository.findByUserId(userId);
        List<OrderResponseDto> responseList = new ArrayList<>();

        for (Order order : orders) {
            List<OrderItemDto> items = order.getOrderItems().stream()
                    .map(item -> new OrderItemDto(
                            item.getId(),
                            order.getId(),
                            item.getProduct().getId(),
                            item.getProduct().getName(),
                            item.getQuantity()
                    )).collect(Collectors.toList());

            OrderResponseDto dto = new OrderResponseDto(
                    order.getId(),
                    userId,
                    order.getStatus(),
                    order.getTotalAmount(),
                    order.getPurchaseDate(),
                    order.getDeliveredDate(),
                    items
            );
            responseList.add(dto);
        }
        return responseList;
    }

}
