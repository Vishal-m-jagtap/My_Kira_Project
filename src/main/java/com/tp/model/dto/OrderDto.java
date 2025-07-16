package com.tp.model.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDto {
    private int id;

    @NotNull(message = "User ID is required")
    private Integer userId;

    private String userName;

    @NotBlank(message = "Status is required")
    private String status;

    @DecimalMin(value = "0.0", message = "Total amount must be positive")
    private double totalAmount;

    private String orderDate;
}
