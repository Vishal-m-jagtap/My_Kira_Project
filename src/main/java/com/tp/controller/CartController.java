package com.tp.controller;

import com.tp.constants.Constant;
import com.tp.model.dto.CartDto;
import com.tp.model.dto.ResponseDto;
import com.tp.model.dto.UserDto;
import com.tp.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;

    @GetMapping("/view/{userId}")
public ResponseEntity<ResponseDto<CartDto>> viewCartByUserId(@PathVariable int userId){
    CartDto cartDto=cartService.viewCartByUserId(userId);
    return ResponseEntity.ok(new ResponseDto<>(HttpStatus.OK.value(), Constant.CART_FETCHED_SUCCESSFULLY,cartDto));
}
}

