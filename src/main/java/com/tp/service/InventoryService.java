package com.tp.service;

import com.tp.model.dto.InventoryDto;
import com.tp.model.dto.StockResponseDto;

import java.util.List;

public interface InventoryService {
    List<InventoryDto> getReserveStock();

    InventoryDto addStock(int productId, int stock);
    public int getInventoryByProductId(int productId);


    List<StockResponseDto> getAllStocks();
}
