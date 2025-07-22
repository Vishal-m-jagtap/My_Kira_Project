package com.tp.service;

import com.tp.model.dto.InventoryDto;

public interface InventoryService {
    InventoryDto getStockByProductName(String productName);
}
