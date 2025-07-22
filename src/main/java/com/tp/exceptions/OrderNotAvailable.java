package com.tp.exceptions;

public class OrderNotAvailable extends RuntimeException {
    public OrderNotAvailable(String message) {
        super(message);
    }
}
