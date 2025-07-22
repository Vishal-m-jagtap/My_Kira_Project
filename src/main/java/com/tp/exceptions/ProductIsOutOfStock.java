package com.tp.exceptions;

public class ProductIsOutOfStock extends RuntimeException{
    public ProductIsOutOfStock(String message){
        super(message);
    }
}
