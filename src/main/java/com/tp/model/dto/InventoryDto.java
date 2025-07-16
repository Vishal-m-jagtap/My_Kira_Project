package com.tp.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InventoryDto {
    private int id;

    @NotNull(message = "Product ID is required")
    private Integer productId;

    private String productName;

    @Min(value = 0, message = "Available stock cannot be negative")
    private int availableStock;

    @Min(value = 0, message = "Reserved stock cannot be negative")
    private int reservedStock;
}
