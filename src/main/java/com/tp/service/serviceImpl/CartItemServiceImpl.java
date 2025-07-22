package com.tp.service.serviceImpl;

import com.tp.constants.ExceptionConstant;
import com.tp.exceptions.CartItemNotFound;
import com.tp.exceptions.CartItemNotFoundException;
import com.tp.model.entities.Cart;
import com.tp.model.entities.CartItem;
import com.tp.model.entities.Product;
import com.tp.repository.CartItemRepository;
import com.tp.repository.CartRepository;
import com.tp.repository.ProductRepository;
import com.tp.service.CartItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CartItemServiceImpl implements CartItemService {
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;

    private final ProductRepository productRepository;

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
