package com.tp.service;

import com.tp.model.entities.CartItem;

import java.util.List;

public interface EmailService {

    public void sendRegistrationEmail(String from, String to, String name);
    public void sendProductDeliveredMail( String to, String name, List<CartItem> cartItems);
    public void sendOrderCancelledMail(String to, String name, List<CartItem> cart);
}
