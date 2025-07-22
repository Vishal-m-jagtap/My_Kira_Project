package com.tp.service;

import com.tp.model.dto.InventoryDto;

import java.util.List;
import com.tp.model.dto.StockResponseDto;
import com.tp.model.entities.Inventory;

import java.util.List;

public interface InventoryService {

    public int getQuantityOfProductById(int productId);
    public int getInventoryByProductId(int productId);
    InventoryDto getStockByProductName(String productName);

//    void updateAvailableStock(int productId, int newStock);

    List<StockResponseDto> getAllStocks();
}
