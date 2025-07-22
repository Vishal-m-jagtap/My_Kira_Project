package com.tp.exceptions;

public class StockNotAvailable extends RuntimeException {
    public StockNotAvailable(String message) {
        super(message);
    }
}
