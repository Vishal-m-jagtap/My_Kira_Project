package com.tp.service;

import com.tp.model.dto.OrderDto;

import java.util.List;

public interface OrderService {
    List<OrderDto> getOrdersByUserId(Integer userId);
}
