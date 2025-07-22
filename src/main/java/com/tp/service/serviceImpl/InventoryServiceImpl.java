package com.tp.service.serviceImpl;

import com.tp.constants.ExceptionConstant;
import com.tp.exceptions.StockNotAvailable;
import com.tp.model.dto.InventoryDto;
import com.tp.model.entities.Inventory;
import com.tp.repository.InventoryRepository;
import com.tp.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {
    private final InventoryRepository inventoryRepository;
    private final ModelMapper modelMapper;

    @Override
    public InventoryDto getStockByProductName(String productName) {
        Inventory inventory = inventoryRepository.findByProductNameIgnoreCase(productName)
                .orElseThrow(() -> new StockNotAvailable(ExceptionConstant.STOCK_NOT_AVAILABLE));
        return modelMapper.map(inventory, InventoryDto.class);
    }
    public int getInventoryByProductId(int productId) {
        return inventoryRepository.findAvailableStockByProduct_Id(productId);
    }

    @Override
    public List<StockResponseDto> getAllStocks() {
        return inventoryRepository.findAll()
                .stream()
                .map(inventory -> {
                    StockResponseDto dto = new StockResponseDto();
                    dto.setProductId(inventory.getProduct().getId());
                    dto.setAvailableStock(inventory.getAvailableStock());
                    return dto;
                })
                .collect(Collectors.toList());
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
