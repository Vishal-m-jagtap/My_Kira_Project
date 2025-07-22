package com.tp.model.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StockResponseDto {

    private int productId;
    private int availableStock;
}

