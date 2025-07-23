package com.tp.service;

import com.tp.model.entities.*;

import com.tp.model.entities.Address;
import com.tp.model.entities.Order;
import com.tp.model.entities.OrderItem;

import java.util.List;

public interface EmailService {
    public void sendOrderDeliveredMail( String to, String name, List<OrderItem> orderItemList);
    public void sendOrderCancelledMail(String to, String name, List<OrderItem> orderItemList);
    public void sendRegistrationEmail(String from, String to, String name);

    void sendOrderPlacedMail(String email, String name, Order savedOrder, List<OrderItem> orderItems, Address address);

    public void notifyUsersAboutNewProduct(Product product);

    //public void sendMail(String to, String subject, String body);
}

