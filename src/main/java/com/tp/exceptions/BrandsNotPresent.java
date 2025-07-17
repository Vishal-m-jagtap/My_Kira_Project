package com.tp.exceptions;

public class BrandsNotPresent extends RuntimeException{
   public BrandsNotPresent(String message){
       super(message);
    }
}
