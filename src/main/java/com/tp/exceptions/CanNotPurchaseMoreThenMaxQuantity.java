package com.tp.exceptions;

public class CanNotPurchaseMoreThenMaxQuantity extends RuntimeException{
   public CanNotPurchaseMoreThenMaxQuantity(String message){
       super(message);
    }
}
