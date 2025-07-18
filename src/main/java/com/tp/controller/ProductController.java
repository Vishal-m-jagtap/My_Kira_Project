package com.tp.controller;

import com.tp.constants.Constant;
import com.tp.model.dto.ProductDto;
import com.tp.model.dto.ResponseDto;
import com.tp.model.dto.UserDto;
import com.tp.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping("/category/{name}")
    public ResponseEntity<ResponseDto<Page<ProductDto>>> getProductsByCategory(
            @PathVariable String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<ProductDto> productPage = productService.getProductsByCategory(name, page, size);
        return ResponseEntity.ok(new ResponseDto<>(200, Constant.ALL_PRODUCT_FETCHED, productPage));
    }

    @GetMapping("/search")
    public ResponseEntity<ResponseDto<Page<ProductDto>>> findProductsByName(
            @RequestParam String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<ProductDto> products = productService.findByName(name, page, size);
        return ResponseEntity.ok(new ResponseDto<>(HttpStatus.OK.value(), Constant.ALL_PRODUCT_FETCHED, products));
    }

    @DeleteMapping("/deleteProduct")
    public ResponseEntity<ResponseDto> deleteProductByName(@RequestParam String name){
        productService.DeleteProductByName(name);
        return ResponseEntity.status(HttpStatus.OK).body(
                (new ResponseDto<>(200, Constant.PRODUCT_DELETED_SUCCESS,null))
        );
    }
}
