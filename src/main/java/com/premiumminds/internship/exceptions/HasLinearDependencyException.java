package com.premiumminds.internship.exceptions;

public class HasCircularDependencyException extends Exception{
    
    public HasCircularDependencyException(String message){
        super(message);
    }
}
