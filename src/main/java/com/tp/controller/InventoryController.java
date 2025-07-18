package com.tp.controller;

import com.tp.model.dto.ResponseDto;
import com.tp.model.dto.StockResponseDto;
import com.tp.model.entities.Inventory;
import com.tp.service.InventoryService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/inventory")
@AllArgsConstructor
public class InventoryController {

    private InventoryService inventoryService;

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

