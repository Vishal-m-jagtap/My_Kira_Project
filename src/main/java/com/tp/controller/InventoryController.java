package com.tp.controller;

import com.tp.constants.Constant;
import com.tp.model.dto.InventoryDto;
import com.tp.model.dto.ResponseDto;
import com.tp.model.dto.StockResponseDto;
import com.tp.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
        int stock = inventoryService.getInventoryByProductId(productId);
        return ResponseEntity.ok(new ResponseDto<>(HttpStatus.OK.value(), "You can buy product!", stock));
    }

    @GetMapping("/allStocks")
    public ResponseEntity<List<StockResponseDto>> getAllStocks() {
        List<StockResponseDto> stockList = inventoryService.getAllStocks();
        return ResponseEntity.ok(stockList);
    }
}
