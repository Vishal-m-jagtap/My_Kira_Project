package com.tp.service;

import com.tp.model.dto.InventoryDto;
import com.tp.model.dto.InventoryDto;

import java.util.List;
import com.tp.model.dto.StockResponseDto;
import com.tp.model.entities.Inventory;

import java.util.List;

public interface InventoryService {
    List<InventoryDto> getReserveStock();

    InventoryDto addStock(int productId, int stock);

    public int getInventoryByProductId(int productId);
    InventoryDto getStockByProductName(String productName);

//    void updateAvailableStock(int productId, int newStock);

    public int getQuantityOfProductById(int productId);
    List<StockResponseDto> getAllStocks();
}
