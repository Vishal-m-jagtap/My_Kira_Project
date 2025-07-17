package com.tp.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class OrderItemDto {
    private int id;
    private int orderId;
    private int productId;
    private String productName;
    private int quantity;
}