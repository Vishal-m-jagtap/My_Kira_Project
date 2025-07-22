package com.tp.controller;

import com.tp.constants.Constant;
import com.tp.model.dto.CartDto;
import com.tp.model.dto.InventoryDto;
import com.tp.model.dto.ResponseDto;
import com.tp.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @GetMapping("/stock")
    public ResponseEntity<InventoryDto> getStockByProductName(@RequestParam String productName) {
        InventoryDto inventoryDto = inventoryService.getStockByProductName(productName);
        return ResponseEntity.ok(new ResponseDto<>(HttpStatus.OK.value(), Constant.STOCK_FETCHED_SUCCESSFULLY,inventoryDto).getData());
    }
}