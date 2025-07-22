package com.tp.model.dto;

import com.tp.model.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponseDto {
    private int id;
    private int userId;
    private OrderStatus status;
    private double totalAmount;
    private LocalDateTime purchaseDate;
    private LocalDateTime deliveredDate;
    private List<OrderItemDto> items;
}
