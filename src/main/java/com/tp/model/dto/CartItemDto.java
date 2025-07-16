package com.tp.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItemDto {
    private int id;

    @NotNull(message = "Cart ID is required")
    private int cartId;

    @NotNull(message = "Product ID is required")
    private int productId;

    private String productName;

    @Min(value = 1, message = "Quantity must be at least 1")
    private int quantity;

    private double price;
}
