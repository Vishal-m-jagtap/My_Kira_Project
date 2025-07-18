package com.tp.controller;

import com.tp.model.dto.ResponseDto;
import com.tp.model.entities.Inventory;
import com.tp.service.InventoryService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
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
}

