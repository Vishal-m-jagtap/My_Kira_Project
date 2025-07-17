package com.tp.exceptions;

public class ReviewsAreNotPresentForThisProduct extends RuntimeException{
   public ReviewsAreNotPresentForThisProduct(String message){
       super(message);
    }
}
