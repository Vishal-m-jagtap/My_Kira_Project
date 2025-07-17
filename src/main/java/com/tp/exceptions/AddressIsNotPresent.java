package com.tp.exceptions;

public class AddressIsNotPresent extends RuntimeException{
   public AddressIsNotPresent(String message){
       super(message);
    }
}
