package com.tp.controller;

import com.tp.constants.Constant;
import com.tp.model.dto.ResponseDto;
import com.tp.service.CartItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cartItems")
@RequiredArgsConstructor
public class CartItemController {
    private final CartItemService cartItemService;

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
