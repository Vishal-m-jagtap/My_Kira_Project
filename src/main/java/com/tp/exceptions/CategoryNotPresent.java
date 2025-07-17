package com.tp.exceptions;

public class CategoryNotPresent extends RuntimeException{
   public CategoryNotPresent(String message){
       super(message);
    }
}
