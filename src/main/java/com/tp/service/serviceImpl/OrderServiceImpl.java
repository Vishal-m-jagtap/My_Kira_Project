//package com.tp.service.serviceImpl;
//import com.tp.constants.ExceptionConstant;
//import com.tp.exceptions.CartIsEmpty;
//import com.tp.exceptions.OrderNotAvailable;
//import com.tp.exceptions.ProductIsOutOfStock;
//import com.tp.exceptions.UserNotFoundException;
//import com.tp.model.dto.CartItemDto;
//import com.tp.model.dto.OrderDto;
//import com.tp.model.dto.OrderResponseDto;
//import com.tp.model.entities.*;
//import com.tp.model.enums.OrderStatus;
//import com.tp.repository.CartRepository;
//import com.tp.repository.InventoryRepository;
//import com.tp.repository.OrderRepository;
//import com.tp.repository.UserRepository;
//import com.tp.service.EmailService;
//import com.tp.service.OrderService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDateTime;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Optional;
//import java.util.stream.Collectors;
//
//@Service
//@RequiredArgsConstructor
//public class OrderServiceImpl implements OrderService {
//    private final OrderRepository orderRepository;
//    private final UserRepository userRepository;
//    private final InventoryRepository inventoryRepository;
//    private final CartRepository cartRepository;
//    private final EmailService emailService;
//
//    @Override
//    public List<OrderDto> getOrdersByUserId(Integer userId) {
//        List<Order> orderList = orderRepository.findByUserId(userId);
//
//        if (orderList.isEmpty()) {
//            throw new OrderNotAvailable(ExceptionConstant.ORDER_NOT_AVAILABLE);
//        }
//        List<OrderDto> orderDtoList = new ArrayList<>();
//
//        for (Order order : orderList) {
//            OrderDto dto = new OrderDto();
//            dto.setId(order.getId());
//            dto.setUserId(order.getUser().getId());
//            dto.setTotalAmount(order.getTotalAmount());
//            dto.setUserName(order.getUser().getName());
//            dto.setStatus(String.valueOf(order.getStatus()));
//            dto.setOrderDate(String.valueOf(LocalDateTime.now()));
//
//            orderDtoList.add(dto);
//        }
//        return orderDtoList;
//    }
//    @Override
//    public OrderResponseDto createOrder(OrderDto orderDto) {
//        Optional<User> userOptional=userRepository.findById(orderDto.getUserId());
//        if (userOptional.isPresent()){
//            User user=userOptional.get();
//            Cart cart= user.getCart();
//            List<CartItem>cartItemList=cart.getCartItems();
//            if (cartItemList.isEmpty()){
//                throw new CartIsEmpty(ExceptionConstant.CART_IS_EMPTY);
//            }
//            double totalPrice = cartItemList.stream()
//                    .mapToDouble(item -> {
//                        double price = item.getProduct().getPrice();
//                        double discount = item.getProduct().getDiscount();
//                        int quantity = item.getQuantity();
//
//                        Inventory inventory=item.getProduct().getInventory();
//                        if (inventory.getAvailableStock()<item.getQuantity()){
//                            throw new ProductIsOutOfStock(item.getProduct().getName()+" "+ ExceptionConstant.PRODUCT_IS_OUTOFSTOCK);
//                        }
//                        inventory.setAvailableStock(inventory.getAvailableStock()-item.getQuantity());
//                        inventory.setReservedStock(item.getQuantity()+inventory.getReservedStock());
//                        inventoryRepository.save(inventory);
//                        return (price - discount) * quantity;
//
//                    })
//                    .sum();
//            Order order=new Order();
//            order.setUser(user);
//            order.setTotalAmount(totalPrice);
//            Order savedOrder= orderRepository.save(order);
//
//            List<CartItemDto> cartItemDtos = cartItemList.stream()
//                    .map(item -> {
//                        CartItemDto dto = new CartItemDto();
//                        dto.setId(item.getId());
//                        dto.setCartId(cart.getId());
//                        dto.setProductId(item.getProduct().getId());
//                        dto.setQuantity(item.getQuantity());
//                        dto.setProductName(item.getProduct().getName());
//                        return dto;
//                    })
//                    .collect(Collectors.toList());
//
//
//            OrderResponseDto orderResponseDto=new OrderResponseDto();
//            orderResponseDto.setId(savedOrder.getId());
//            orderResponseDto.setStatus(order.getStatus());
//            orderResponseDto.setTotalAmount(totalPrice);
//            orderResponseDto.setItems(cartItemDtos);
//            orderResponseDto.setPurchaseDate(savedOrder.getPurchaseDate());
//            orderResponseDto.setUserId(savedOrder.getUser().getId());
//
////            cartItemRepository.deleteByCart(cart);
////            cart.getCartItems().clear();
//            cartRepository.save(cart);
//
//            return orderResponseDto;
//
//
//        }
//        throw new UserNotFoundException(ExceptionConstant.USER_NOT_FOUND);
//    }
//
//    @Override
//    public OrderResponseDto updateOrderStatus(int orderId, String status) {
//        Optional<Order> orderOptional = orderRepository.findById(orderId);
//        if (orderOptional.isPresent()) {
//            Order order = orderOptional.get();
//            User user = order.getUser();
//            Cart cart = user.getCart();
//            List<CartItem> cartItemList = new ArrayList<>(cart.getCartItems());
//
//            List<CartItemDto> cartItemDtos = cartItemList.stream()
//                    .map(item -> {
//                        CartItemDto dto = new CartItemDto();
//                        dto.setId(item.getId());
//                        dto.setCartId(cart.getId());
//                        dto.setProductId(item.getProduct().getId());
//                        dto.setProductName(item.getProduct().getName());
//                        dto.setQuantity(item.getQuantity());
//                        return dto;
//                    })
//                    .collect(Collectors.toList());
//
//            if (status.equalsIgnoreCase("DELIVERED")) {
//                order.setStatus(OrderStatus.DELIVERED);
//
//                for (CartItem cartItem : cartItemList) {
//                    Inventory inventory = cartItem.getProduct().getInventory();
//                    inventory.setReservedStock(inventory.getReservedStock() - cartItem.getQuantity());
//                    inventoryRepository.save(inventory);
//                }
//
//                orderRepository.save(order);
//                emailService.sendProductDeliveredMail(user.getEmail(), user.getName(), cartItemList);
//
//                cart.getCartItems().clear();
//                cartRepository.save(cart);
//                return new OrderResponseDto(
//                        orderId,
//                        user.getId(),
//                        OrderStatus.DELIVERED,
//                        order.getTotalAmount(),
//                        order.getPurchaseDate(),
//                        LocalDateTime.now(),
//                        cartItemDtos
//                );
//            } else if (status.equalsIgnoreCase("CANCELLED")) {
//                order.setStatus(OrderStatus.CANCELLED);
//
//                for (CartItem cartItem : cartItemList) {
//                    int quantity = cartItem.getQuantity();
//                    Inventory inventory = cartItem.getProduct().getInventory();
//                    inventory.setReservedStock(inventory.getReservedStock() - quantity);
//                    inventory.setAvailableStock(inventory.getAvailableStock() + quantity);
//                    inventoryRepository.save(inventory);
//                }
//
//                orderRepository.save(order);
//
//                emailService.sendOrderCancelledMail(user.getEmail(), user.getName(), cartItemList);
//                cart.getCartItems().clear();
//                cartRepository.save(cart);
//                return new OrderResponseDto(
//                        orderId,
//                        user.getId(),
//                        OrderStatus.CANCELLED,
//                        order.getTotalAmount(),
//                        order.getPurchaseDate(),
//                        LocalDateTime.now(),
//                        cartItemDtos
//                );
//            } else {
//                throw new IllegalArgumentException("Invalid order status: " + status);
//            }
//        }
//        throw new OrderNotAvailable(ExceptionConstant.ORDER_IS_NOT_AVAILABLE);
//    }
//
//
//
//}
//
//
