package com.tp.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class InsufficientStock extends RuntimeException{

    public InsufficientStock(String msg) {
        super(msg);
    }
}
