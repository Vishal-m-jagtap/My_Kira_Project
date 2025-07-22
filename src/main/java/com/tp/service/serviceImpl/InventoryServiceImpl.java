package com.tp.service.serviceImpl;

import com.tp.constants.ExceptionConstant;
import com.tp.exceptions.StockNotAvailable;
import com.tp.model.dto.InventoryDto;
import com.tp.model.dto.StockResponseDto;
import com.tp.model.entities.Inventory;
import com.tp.repository.InventoryRepository;
import com.tp.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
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

    @Override
    public int getQuantityOfProductById(int productId) {
        return 0;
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

}
