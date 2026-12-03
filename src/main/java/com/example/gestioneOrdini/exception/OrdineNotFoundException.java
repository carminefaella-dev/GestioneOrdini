package com.example.gestioneOrdini.exception;

public class OrdineNotFoundException extends RuntimeException {
    public OrdineNotFoundException(String message) {
        super(message);
    }
}