package com.tp.exceptions;

public class ProductIsOutOfStock extends Throwable {
    public ProductIsOutOfStock(String s) {
        super(s);
    }
}
