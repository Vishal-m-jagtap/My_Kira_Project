package com.tp.controller;

import com.tp.constants.Constant;
import com.tp.model.dto.InventoryDto;
import com.tp.model.dto.ResponseDto;
import com.tp.model.dto.StockResponseDto;
import com.tp.model.entities.Inventory;
import com.tp.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryController {
    private final InventoryService inventoryService;

    @GetMapping("/getReserveStock")
    public ResponseEntity<ResponseDto>getReserveStock(){
        List<InventoryDto>inventoryDtos=inventoryService.getReserveStock();
        return ResponseEntity.status(HttpStatus.OK).
                body(new ResponseDto(HttpStatus.OK.value(), Constant.RESERVE_STOCK_FETCHED_SUCCESS,inventoryDtos));
    }
    @PostMapping("/AddStock")
    public ResponseEntity<ResponseDto>addStock(@RequestParam int productId,@RequestParam int stock){
        InventoryDto inventoryDto=inventoryService.addStock(productId,stock);
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(HttpStatus.OK.value(),Constant.STOCK_ADDED_SUCCESS,inventoryDto));

    }

    @GetMapping("/quantityById/{productId}")
    public ResponseEntity<ResponseDto<Integer>> getProductQuantityById(@PathVariable int productId) {
        int stock = inventoryService.getQuantityOfProductById(productId);
        return ResponseEntity.ok(new ResponseDto<>(HttpStatus.OK.value(), Constant.GET_PRODUCT_QUANTITY_SUCCESS, stock));
    }

    @GetMapping("/allStocks")
    public ResponseEntity<ResponseDto<List<StockResponseDto>>> getAllStocks() {
        List<StockResponseDto> stockList = inventoryService.getAllStocks();
        return ResponseEntity.ok(new ResponseDto<>(HttpStatus.OK.value(), Constant.GET_ALL_STOCK_SUCCESS, stockList));
    }
    @GetMapping("/stock")
    public ResponseEntity<InventoryDto> getStockByProductName(@RequestParam String productName) {
        InventoryDto inventoryDto = inventoryService.getStockByProductName(productName);
        return ResponseEntity.ok(new ResponseDto<>(HttpStatus.OK.value(), Constant.STOCK_FETCHED_SUCCESSFULLY,inventoryDto).getData());
    }



}
