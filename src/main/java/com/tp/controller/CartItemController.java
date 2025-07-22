package com.tp.controller;

import com.tp.constants.Constant;
import com.tp.model.dto.CartDto;
import com.tp.model.dto.CartItemDto;
import com.tp.model.dto.ResponseDto;
import com.tp.service.CartItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cartItem")
@RequiredArgsConstructor
public class CartItemController {
    private final CartItemService cartItemService;
    @PostMapping("/addItem")
    public ResponseEntity<ResponseDto>addItems(@RequestBody CartItemDto cartItemDto){
        CartDto cartDto=cartItemService.addItems(cartItemDto);
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto<>(HttpStatus.OK.value(), Constant.ITEM_ADDED_SUCCESS,cartDto));
    }
    @PutMapping("/{id}/updateQuantity")
    public ResponseEntity<ResponseDto<String>> updateQuantity(
            @PathVariable("id") int cartItemId,
            @RequestParam("action") String action) {
        String message = cartItemService.updateCartItemQuantity(cartItemId, action);
        return ResponseEntity.ok(new ResponseDto<>(HttpStatus.OK.value(), Constant.UPDATE_QUANTITY_SUCCESS, message));
    }
    @DeleteMapping("/delete/{userId}/{productId}")
    public ResponseEntity<ResponseDto<String>> deleteCartItemByProductId(
            @PathVariable int userId,
            @PathVariable int productId) {
        cartItemService.deleteCartItemByProductId(userId, productId);
        return ResponseEntity.ok(new ResponseDto<>
                (HttpStatus.OK.value(), Constant.CART_ITEM_DELETED_SUCCESSFULLY, null));
    }
}
