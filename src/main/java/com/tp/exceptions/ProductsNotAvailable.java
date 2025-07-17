package com.tp.exceptions;

public class ProductsNotAvailable extends RuntimeException{
   public ProductsNotAvailable(String message){
       super(message);
    }
}
