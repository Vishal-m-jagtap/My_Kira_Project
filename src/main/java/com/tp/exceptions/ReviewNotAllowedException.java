package com.tp.exceptions;

public class ReviewNotAllowedException extends RuntimeException{

    public ReviewNotAllowedException(String msg) {
        super(msg);
    }
}
