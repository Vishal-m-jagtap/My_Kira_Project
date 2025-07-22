package com.tp.controller;

import com.tp.constants.Constant;
import com.tp.model.dto.ResponseDto;
import com.tp.service.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cartitem")
@RequiredArgsConstructor
public class CartItemController {
    private final AddressService.CartItemService cartItemService;

    @DeleteMapping("/delete/{userId}/{productId}")
    public ResponseEntity<ResponseDto<String>> deleteCartItemByProductId(
            @PathVariable int userId,
            @PathVariable int productId) {
        cartItemService.deleteCartItemByProductId(userId, productId);
        return ResponseEntity.ok(new ResponseDto<>
                (HttpStatus.OK.value(), Constant.CART_ITEM_DELETED_SUCCESSFULLY, null));
    }
}
