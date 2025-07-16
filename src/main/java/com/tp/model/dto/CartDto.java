package com.tp.model.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartDto {
    private int id;

    @NotNull(message = "User ID is required")
    private int userId;

    private List<CartItemDto> cartItems;

    private double totalPrice;
}
