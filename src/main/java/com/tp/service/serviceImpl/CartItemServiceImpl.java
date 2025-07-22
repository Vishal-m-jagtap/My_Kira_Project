package com.tp.service.serviceImpl;

import com.tp.constants.ExceptionConstant;
import com.tp.exceptions.*;
import com.tp.model.entities.*;
import com.tp.repository.*;
import com.tp.exceptions.*;
import com.tp.model.dto.CartDto;
import com.tp.model.dto.CartItemDto;
import com.tp.model.entities.Cart;
import com.tp.model.entities.CartItem;
import com.tp.model.entities.Inventory;
import com.tp.model.entities.Product;
import com.tp.service.CartItemService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class CartItemServiceImpl implements CartItemService {
    private final ModelMapper modelMapper;
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final CartItemRepository cartItemRepository;

    @Override
    public CartDto addItems(CartItemDto cartItemDto) {
        Optional<Cart> cartOptional = cartRepository.findById(cartItemDto.getCartId());
        if (!cartOptional.isPresent()) {
            throw new CartIsNotPresent(ExceptionConstant.CART_IS_NOT_PRESENT);
        }
        Cart cart = cartOptional.get();
        List<CartItem> cartItemList = cart.getCartItems();

        Optional<Product> productOptional = productRepository.findById(cartItemDto.getProductId());
        if (!productOptional.isPresent()){
            throw new ProductsNotAvailable(ExceptionConstant.PRODUCTS_NOT_AVAILABLE);
        }
        Product product=productOptional.get();
        int requestedQuantity = cartItemDto.getQuantity();

        if (requestedQuantity > product.getMaxPurchaseQuantity()) {
            throw new CanNotPurchaseMoreThenMaxQuantity("Cannot purchase more than "
                    + product.getMaxPurchaseQuantity() +
                    " units of product: " + product.getName());
        }

        Inventory inventory = product.getInventory();
        if (requestedQuantity > inventory.getAvailableStock()) {
            throw new InsufficientStock("Not enough stock available for product: "
                    + product.getName() + ". Available: "
                    + inventory.getAvailableStock());
        }

        cartItemList.add(modelMapper.map(cartItemDto, CartItem.class));
        cartRepository.save(cart);

        List<CartItemDto> cartItemDtos = cartItemList.stream()
                .map(cartItem -> modelMapper.map(cartItem, CartItemDto.class))
                .collect(Collectors.toList());

        double totalPrice = cartItemList.stream()
                .mapToDouble(item ->
                        (item.getProduct().getPrice() - item.getProduct().getDiscount())
                                * item.getQuantity())
                .sum();

        CartDto cartDto = modelMapper.map(cart, CartDto.class);
        cartDto.setCartItems(cartItemDtos);
        cartDto.setTotalPrice(totalPrice);

        return cartDto;
    }
    public String updateCartItemQuantity(int cartItemId, String action) {
        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new CartItemNotFoundException(ExceptionConstant.CART_ITEM_NOT_FOUND +" with ID: " + cartItemId));

        Product product = cartItem.getProduct();
        int maxPurchaseQuantity = product.getMaxPurchaseQuantity();

        if ("increase".equalsIgnoreCase(action)) {
            if (cartItem.getQuantity() >= maxPurchaseQuantity) {
                throw new RuntimeException("Cannot increase quantity beyond max allowed: " + maxPurchaseQuantity);
            }
            cartItem.setQuantity(cartItem.getQuantity() + 1);
            cartItemRepository.save(cartItem);
            return "Quantity increased to " + cartItem.getQuantity();

        } else if ("decrease".equalsIgnoreCase(action)) {
            if (cartItem.getQuantity() <= 1) {
                cartItemRepository.delete(cartItem);
                return "Item removed from cart as quantity reached zero";
            }
            cartItem.setQuantity(cartItem.getQuantity() - 1);
            cartItemRepository.save(cartItem);
            return "Quantity decreased to " + cartItem.getQuantity();

        } else {
            throw new IllegalArgumentException("Invalid action: " + action + ". Must be 'increase' or 'decrease'.");
        }
    }
    @Override
    public void deleteCartItemByProductId(int userId, int productId) {
        Cart cart = cartRepository.findByUserId(userId).orElse(null);
        if (cart == null) {
            throw new CartItemNotFound(ExceptionConstant.CART_ITEM_NOT_FOUND);
        }
        cartItemRepository.deleteByCartIdAndProductId(cart.getId(), productId);
    }

}


