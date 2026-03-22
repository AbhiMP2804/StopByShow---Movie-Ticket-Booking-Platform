package com.cinema.cinema.exception;

public class ResourceNotFoundException extends Exception {
    public ResourceNotFoundException(String s) {
        System.out.println("Resource Not Found -> "+ s);
    }
}
