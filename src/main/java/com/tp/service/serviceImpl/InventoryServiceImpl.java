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
}
