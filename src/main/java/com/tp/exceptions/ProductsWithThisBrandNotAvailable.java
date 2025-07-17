package com.tp.exceptions;

public class ProductsWithThisBrandNotAvailable extends RuntimeException{
   public ProductsWithThisBrandNotAvailable(String message){
       super(message);
    }
}
