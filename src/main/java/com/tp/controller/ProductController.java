package com.tp.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tp.model.dto.ProductDto;
import com.tp.model.dto.ResponseDto;
import com.tp.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.Principal;

@RestController
@RequestMapping("/admin/products")
public class ProductController {

    @Autowired
    private ProductService productService;

//    @PostMapping("/add")
//    public ResponseEntity<ResponseDto<ProductDto>> addProduct(@RequestBody @Valid ProductDto productDto, @RequestParam String email) {
//       ProductDto productDto1 = productService.addProduct(productDto, email);
//        return ResponseEntity.ok(new ResponseDto<>(200, "Product successfully added!", productDto1));
//    }

//    @PostMapping(value = "/add", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//    public ResponseEntity<ResponseDto<ProductDto>> addProductWithImage(@RequestPart("product") @Valid @ModelAttribute ProductDto productDto,
//                                          @RequestPart("image") MultipartFile image,
//                                          @RequestParam String email) throws IOException {
//
//        // Set image bytes into DTO
//        productDto.setImage(image.getBytes());
//
//        // Call service
//        ProductDto productDto1 = productService.addProduct(productDto, email);
//        return ResponseEntity.ok(new ResponseDto<>(200, "Product successfully added!", productDto1));
//    }

//    @PostMapping(value = "/add", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//    public ResponseEntity<String> addProduct(
//            @RequestPart("product") ProductDto productDto,
//            @RequestPart("image") MultipartFile image,
//            Principal principal) {
//        try {
//            productService.addProductWithImage(productDto, image, principal);
//            return ResponseEntity.ok("Product added successfully");
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body("Failed to add product: " + e.getMessage());
//        }
//    }

    @PostMapping(value = "/add", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> addProduct(
            @RequestPart("product") String productJson,
            @RequestPart("image") MultipartFile imageFile,
            Principal principal
    ) throws JsonProcessingException {
        ProductDto productDto = new ObjectMapper().readValue(productJson, ProductDto.class);
        // your logic
        try {
            productService.addProductWithImage(productDto, imageFile, principal);
            return ResponseEntity.ok("Product added successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to add product: " + e.getMessage());
        }
    }
}
