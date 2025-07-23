package com.tp.service;

import com.tp.model.dto.OrderDto;
import com.tp.model.dto.OrderResponseDto;

import java.util.List;

public interface OrderService {
    OrderResponseDto createOrder(OrderDto orderDto);

    OrderResponseDto updateOrderStatus(int orderId, String status);
    OrderResponseDto cancelOrder(int orderId);
    OrderResponseDto updateOrderAddress(int orderId, int newAddressId);
    List<OrderResponseDto> getOrdersByUserId(int userId);
}
