package com.tp.service.serviceImpl;

import com.tp.exceptions.InventoryNotFoundForPassedProduct;
import com.tp.model.entities.Inventory;
import com.tp.repository.InventoryRepository;
import com.tp.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;

    public int getInventoryByProductId(int productId) {
       return inventoryRepository.findAvailableStockByProduct_Id(productId);
    }
}
