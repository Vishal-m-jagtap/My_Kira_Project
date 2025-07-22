package com.tp.service.serviceImpl;

import com.tp.constants.ExceptionConstant;
import com.tp.exceptions.OrderNotAvailable;
import com.tp.model.dto.OrderDto;
import com.tp.model.entities.Order;
import com.tp.repository.OrderRepository;
import com.tp.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;

    @Override
    public List<OrderDto> getOrdersByUserId(Integer userId) {
        List<Order> orderList = orderRepository.findByUserId(userId);

        if (orderList.isEmpty()) {
            throw new OrderNotAvailable(ExceptionConstant.ORDER_NOT_AVAILABLE);
        }
        List<OrderDto> orderDtoList = new ArrayList<>();

        for (Order order : orderList) {
            OrderDto dto = new OrderDto();
            dto.setId(order.getId());
            dto.setUserId(order.getUser().getId());
            dto.setTotalAmount(order.getTotalAmount());
            dto.setUserName(order.getUser().getName());
            dto.setStatus(String.valueOf(order.getStatus()));
            dto.setOrderDate(String.valueOf(LocalDateTime.now()));

            orderDtoList.add(dto);
        }
            return orderDtoList;
    }
}


