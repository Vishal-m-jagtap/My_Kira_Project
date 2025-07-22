package com.tp.service;

public interface CartItemService {
    public void deleteCartItemByProductId(int userId, int productId);

    public String updateCartItemQuantity(int cartItemId, String action);
}
