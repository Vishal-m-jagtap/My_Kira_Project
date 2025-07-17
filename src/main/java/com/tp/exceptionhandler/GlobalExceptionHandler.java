package com.tp.exceptionhandler;


import com.tp.exceptions.*;
import com.tp.model.dto.ErrorResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> UserNotFoundException(UserNotFoundException userNotFoundException, WebRequest webRequest) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                webRequest.getDescription(false),
                HttpStatus.NOT_FOUND,
                userNotFoundException.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }

    @ExceptionHandler(BrandsNotPresent.class)
    public ResponseEntity<ErrorResponseDto> brandsNotPresent(BrandsNotPresent brandsNotPresent, WebRequest webRequest) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                webRequest.getDescription(false),
                HttpStatus.NOT_FOUND,
                brandsNotPresent.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }

    @ExceptionHandler(CategoryNotPresent.class)
    public ResponseEntity<ErrorResponseDto> categoryNotPresent(CategoryNotPresent categoryNotPresent, WebRequest webRequest) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                webRequest.getDescription(false),
                HttpStatus.NOT_FOUND,
                categoryNotPresent.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }
    @ExceptionHandler(ProductsWithThisBrandNotAvailable.class)
    public ResponseEntity<ErrorResponseDto> productsWithThisBrandNotAvailable(ProductsWithThisBrandNotAvailable productsWithThisBrandNotAvailable, WebRequest webRequest) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                webRequest.getDescription(false),
                HttpStatus.NOT_FOUND,
                productsWithThisBrandNotAvailable.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }
    @ExceptionHandler(ProductsNotAvailable.class)
    public ResponseEntity<ErrorResponseDto> ProductsNotAvailable(ProductsNotAvailable productsNotAvailable, WebRequest webRequest) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                webRequest.getDescription(false),
                HttpStatus.NOT_FOUND,
                productsNotAvailable.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }
    @ExceptionHandler(CartIsEmpty.class)
    public ResponseEntity<ErrorResponseDto> cartIsEmpty(CartIsEmpty cartIsEmpty, WebRequest webRequest) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                webRequest.getDescription(false),
                HttpStatus.NOT_FOUND,
                cartIsEmpty.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }
    @ExceptionHandler(ProductIsOutOfStock.class)
    public ResponseEntity<ErrorResponseDto> productIsOutOfStock(ProductIsOutOfStock productIsOutOfStock, WebRequest webRequest) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                webRequest.getDescription(false),
                HttpStatus.NOT_FOUND,
                productIsOutOfStock.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }
    @ExceptionHandler(OrderNotAvailable.class)
    public ResponseEntity<ErrorResponseDto> orderNotAvailable(OrderNotAvailable orderNotAvailable, WebRequest webRequest) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                webRequest.getDescription(false),
                HttpStatus.NOT_FOUND,
                orderNotAvailable.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }
    @ExceptionHandler(ReviewsAreNotPresentForThisProduct.class)
    public ResponseEntity<ErrorResponseDto> reviewsAreNotPresentForThisProduct(ReviewsAreNotPresentForThisProduct reviewsAreNotPresentForThisProduct, WebRequest webRequest) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                webRequest.getDescription(false),
                HttpStatus.NOT_FOUND,
                reviewsAreNotPresentForThisProduct.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }
    @ExceptionHandler(ProductAlreadyExist.class)
    public ResponseEntity<ErrorResponseDto> handleProductExists(ProductAlreadyExist productAlreadyExist, WebRequest webRequest) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                webRequest.getDescription(false),
                HttpStatus.ALREADY_REPORTED,
                productAlreadyExist.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponseDto);
    }
    @ExceptionHandler(CartIsNotPresent.class)
    public ResponseEntity<ErrorResponseDto> cartIsNotPresent(CartIsNotPresent cartIsNotPresent, WebRequest webRequest) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                webRequest.getDescription(false),
                HttpStatus.NOT_FOUND,
                cartIsNotPresent.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }
    @ExceptionHandler(InsufficientStock.class)
    public ResponseEntity<ErrorResponseDto> insufficientStock(InsufficientStock insufficientStock, WebRequest webRequest) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                webRequest.getDescription(false),
                HttpStatus.NO_CONTENT,
                insufficientStock.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(errorResponseDto);
    }
    @ExceptionHandler(CanNotPurchaseMoreThenMaxQuantity.class)
    public ResponseEntity<ErrorResponseDto>canNotPurchaseMoreThenMaxQuantity (CanNotPurchaseMoreThenMaxQuantity canNotPurchaseMoreThenMaxQuantity, WebRequest webRequest) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                webRequest.getDescription(false),
                HttpStatus.NO_CONTENT,
                canNotPurchaseMoreThenMaxQuantity.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(errorResponseDto);
    }
    @ExceptionHandler(BadCredentials.class)
    public ResponseEntity<ErrorResponseDto>badCredentials (BadCredentials badCredentials, WebRequest webRequest) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                webRequest.getDescription(false),
                HttpStatus.UNAUTHORIZED,
                badCredentials.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponseDto);
    }

}