package com.tp.service.serviceImpl;

import com.tp.exceptions.InventoryNotFoundForPassedProduct;
import com.tp.model.dto.StockResponseDto;
import com.tp.model.entities.Inventory;
import com.tp.repository.InventoryRepository;
import com.tp.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;

    public int getQuantityOfProductById(int productId) {
       return inventoryRepository.findAvailableStockByProduct_Id(productId);
    }

    @Override
    public List<StockResponseDto> getAllStocks() {
        List<Inventory> inventories = inventoryRepository.findAll();
        List<StockResponseDto> stockResponseList = new ArrayList<>();

        for (Inventory inventory : inventories) {
            StockResponseDto dto = new StockResponseDto();
            dto.setProductId(inventory.getProduct().getId());
            dto.setAvailableStock(inventory.getAvailableStock());
            stockResponseList.add(dto);
        }

        return stockResponseList;
    }

//    @Override
//    public void updateAvailableStock(int productId, int newStock) {
//        Inventory inventory = inventoryRepository.findByProduct_Id(productId)
//                .orElseThrow(() -> new InventoryNotFoundForPassedProduct("Inventory not found for product ID: " + productId));
//
//        inventory.setAvailableStock(newStock);
//        inventoryRepository.save(inventory);
//    }

}
