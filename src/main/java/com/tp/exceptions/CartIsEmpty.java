package com.tp.exceptions;

public class CartIsEmpty extends RuntimeException {
    public CartIsEmpty(String message) {
        super(message);
    }
}
