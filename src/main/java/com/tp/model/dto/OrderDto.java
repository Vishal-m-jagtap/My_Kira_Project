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

    @NotNull(message = "User ID is required")
    private int orderId;


}
