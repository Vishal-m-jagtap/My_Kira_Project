package com.tp.service;

import com.tp.model.dto.OrderDto;
import com.tp.model.dto.OrderResponseDto;

public interface OrderService {
    OrderResponseDto createOrder(OrderDto orderDto);

    OrderResponseDto updateOrderStatus(int orderId, String status);
    OrderResponseDto cancelOrder(int orderId);

}
