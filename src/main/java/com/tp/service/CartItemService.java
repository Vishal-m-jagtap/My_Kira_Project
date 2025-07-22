package com.tp.service;

import com.tp.model.dto.CartDto;
import com.tp.model.dto.CartItemDto;

public interface CartItemService {
    CartDto addItems(CartItemDto cartItemDto);
    public String updateCartItemQuantity(int cartItemId, String action);
}
