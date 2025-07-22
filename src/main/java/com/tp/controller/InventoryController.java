package com.tp.controller;

import com.tp.constants.Constant;
import com.tp.model.dto.InventoryDto;
import com.tp.model.dto.ResponseDto;
import com.tp.service.InventoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@RestController
@RequestMapping("/inventory")
public class InventoryController {
    private final InventoryService inventoryService;

    @GetMapping("/stock")
    public ResponseEntity<InventoryDto> getStockByProductName(@RequestParam String productName) {
        InventoryDto inventoryDto = inventoryService.getStockByProductName(productName);
        return ResponseEntity.ok(new ResponseDto<>(HttpStatus.OK.value(), Constant.STOCK_FETCHED_SUCCESSFULLY,inventoryDto).getData());
    }
    @GetMapping("/quantityById/{productId}")
    public ResponseEntity<ResponseDto<Integer>> getProductQuantityById(@PathVariable int productId) {
        int stock = inventoryService.getInventoryByProductId(productId);
        return ResponseEntity.ok(new ResponseDto<>(HttpStatus.OK.value(), "You can buy product!", stock));
    }

    @GetMapping("/allStocks")
    public ResponseEntity<List<StockResponseDto>> getAllStocks() {
        List<StockResponseDto> stockList = inventoryService.getAllStocks();
        return ResponseEntity.ok(stockList);
    }

//    @PutMapping("/updateQuantity/{productId}")
//    public ResponseEntity<ResponseDto<String>> updateQuantity(
//            @PathVariable int productId,
//            @RequestParam int newQuantity) {
//
//        inventoryService.updateAvailableStock(productId, newQuantity);
//        return ResponseEntity.ok(new ResponseDto<>(200, "Quantity updated successfully!", "Product ID: " + productId));
//    }

}