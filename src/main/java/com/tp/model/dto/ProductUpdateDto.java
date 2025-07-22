package com.tp.model.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductUpdateDto {


    private String name;

    private String description;

    private double price;

    private int quantity;

    private String brand;

    private double discount;

    @Min(value = 1, message = "Max purchase quantity must be at least 1")
    private int maxPurchaseQuantity;

    private String categoryName;

    @DecimalMin(value = "0.0", message = "Rating must be at least 0.0")
    @DecimalMax(value = "5.0", message = "Rating cannot be more than 5.0")
    private Double rating;
}
