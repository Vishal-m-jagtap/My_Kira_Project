package com.tp.exceptions;

public class CartIsNotPresent extends RuntimeException{

    public CartIsNotPresent(String msg) {
        super(msg);
    }
}
