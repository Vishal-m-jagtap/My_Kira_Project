package com.tp.service.serviceImpl;

import com.tp.constants.ExceptionConstant;
import com.tp.exceptions.ProductsNotAvailable;
import com.tp.exceptions.StockNotAvailable;
import com.tp.model.dto.InventoryDto;
import com.tp.model.dto.StockResponseDto;
import com.tp.model.entities.Inventory;
import com.tp.repository.InventoryRepository;
import com.tp.service.InventoryService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class InventoryServiceImpl implements InventoryService {
    private final InventoryRepository inventoryRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<InventoryDto> getReserveStock() {
        List<Inventory> inventories = inventoryRepository.findReserveStock();
        return inventories.stream().
                map(inventory -> modelMapper.map(inventory, InventoryDto.class)).
                collect(Collectors.toList());
    }

    public int getQuantityOfProductById(int productId) {
        return inventoryRepository.findAvailableStockByProduct_Id(productId);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Override
    public InventoryDto addStock(int productId, int stock) {
        Inventory inventory = inventoryRepository.findByProductId(productId);
        if (inventory == null) {
            throw new ProductsNotAvailable(ExceptionConstant.PRODUCTS_NOT_AVAILABLE);
        }
        inventory.setAvailableStock(inventory.getAvailableStock() + stock);
        Inventory inventory1 = inventoryRepository.save(inventory);
        return modelMapper.map(inventory1, InventoryDto.class);
    }

    public int getInventoryByProductId(int productId) {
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
    @Override
    public InventoryDto getStockByProductName(String productName) {
        Inventory inventory = inventoryRepository.findByProductNameIgnoreCase(productName)
                .orElseThrow(() -> new StockNotAvailable(ExceptionConstant.STOCK_NOT_AVAILABLE));
        return modelMapper.map(inventory, InventoryDto.class);
    }
}