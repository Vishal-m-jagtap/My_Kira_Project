package com.tp.service;

import com.tp.model.dto.StockResponseDto;
import com.tp.model.entities.Inventory;

import java.util.List;

public interface InventoryService {

    public int getQuantityOfProductById(int productId);

//    void updateAvailableStock(int productId, int newStock);

    List<StockResponseDto> getAllStocks();
}
