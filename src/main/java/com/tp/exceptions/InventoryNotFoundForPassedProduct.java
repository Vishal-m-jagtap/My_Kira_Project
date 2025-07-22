package com.tp.exceptions;

public class InventoryNotFoundForPassedProduct extends RuntimeException{

    public InventoryNotFoundForPassedProduct(String msg) {
        super(msg);
    }
}
