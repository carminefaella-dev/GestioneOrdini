package com.example.esercitazione01.exception;

public class OrdineNotFoundException extends RuntimeException {
    public OrdineNotFoundException(String message) {
        super(message);
    }
}