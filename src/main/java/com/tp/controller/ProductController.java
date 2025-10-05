package com.tp.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tp.constants.Constant;
import com.tp.model.dto.*;
import com.tp.repository.CategoryRepository;
import com.tp.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


import java.io.IOException;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;
    private final ModelMapper modelMapper;
    private final CategoryRepository categoryRepository;
    private final Environment environment;

    @GetMapping("/env")
    public ResponseEntity<String>getEnv(){
         return ResponseEntity.status(HttpStatus.OK).body(environment.getProperty("JAVA_HOME"));
    }

    @GetMapping("/getProductsByBrand")
    public ResponseEntity<ResponseDto<Page<ProductDto>>> getProductsByBrand(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam String brand) {

        Page<ProductDto> products = productService.getProductsByBrand(page, size, brand);

        ResponseDto<Page<ProductDto>> response = new ResponseDto<>(
                HttpStatus.OK.value(),
                Constant.ALL_PRODUCTS_FETCHED_SUCCESS,
                products
        );
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
    @GetMapping("/getProducts")
    public ResponseEntity<ResponseDto<Page<ProductDto>>> getProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<ProductDto> products = productService.getProducts(page, size);

        ResponseDto<Page<ProductDto>> response = new ResponseDto<>(
                HttpStatus.OK.value(),
                Constant.ALL_PRODUCTS_FETCHED_SUCCESS,
                products
        );
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

@PatchMapping("/updateProduct")
public ResponseEntity<ResponseDto> updateProduct(@RequestParam int id,@RequestBody ProductUpdateDto productUpdateDto){
    ProductDto productDto1=productService.updateProduct(id,productUpdateDto);
    return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(HttpStatus.OK.value(),Constant.PRODUCT_UPDATED_SUCCESS,productDto1));
}
    @PatchMapping(value = "/updateImage", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ResponseDto> updateProductImage(
            @RequestParam("id") int id,
            @RequestPart("image") MultipartFile imageFile
    ) {
        try {
            UpdateImageDto imageDto = new UpdateImageDto(id, imageFile.getBytes());
            ProductDto updated = productService.updateImage(imageDto);

            return ResponseEntity.ok(new ResponseDto(HttpStatus.OK.value(), Constant.PRODUCT_IMAGE_UPDATED_SUCCESS, updated));
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ResponseDto(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Image upload failed", null));
        }
    }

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
    public ResponseEntity<ResponseDto> deleteProductByName (@RequestParam String name){
        productService.DeleteProductByName(name);
        return ResponseEntity.status(HttpStatus.OK).body(
                (new ResponseDto<>(200, Constant.PRODUCT_DELETED_SUCCESS, null))
        );
    }

    @GetMapping("/getTopBrands")
    public List<BrandRatingDTO> getTopBrands(@RequestParam int categoryId) {
        return productService.getTopBrandsByCategory(categoryId);
    }
    @PostMapping(value = "/add", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> addProduct(
            @RequestPart("product") String productJson,
            @RequestPart("image") MultipartFile imageFile

    ) throws JsonProcessingException {
        ProductDto productDto = new ObjectMapper().readValue(productJson, ProductDto.class);
        // your logic
        try {
            productService.addProductWithImage(productDto, imageFile);
            return ResponseEntity.ok("Product added successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to add product: " + e.getMessage());
        }
    }
    }
