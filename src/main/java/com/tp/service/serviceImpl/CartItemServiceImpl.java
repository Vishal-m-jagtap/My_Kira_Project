package com.tp.service.serviceImpl;

import com.tp.constants.ExceptionConstant;
import com.tp.exceptions.CartItemNotFound;
import com.tp.model.entities.Cart;
import com.tp.repository.CartItemRepository;
import com.tp.repository.CartRepository;
import com.tp.service.AddressService;
import com.tp.service.CartItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CartItemServiceImpl implements CartItemService {
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;

    @Override
    public void deleteCartItemByProductId(int userId, int productId) {
        Cart cart = cartRepository.findByUserId(userId).orElse(null);
        if (cart == null) {
            throw new CartItemNotFound(ExceptionConstant.CART_ITEM_NOT_FOUND);
        }
        cartItemRepository.deleteByCartIdAndProductId(cart.getId(), productId);
    }

}
