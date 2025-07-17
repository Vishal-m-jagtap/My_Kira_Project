package com.tp.exceptions;

public class ProductAlreadyExist extends RuntimeException{
    public ProductAlreadyExist(String msg) {
        super(msg);
    }
}
