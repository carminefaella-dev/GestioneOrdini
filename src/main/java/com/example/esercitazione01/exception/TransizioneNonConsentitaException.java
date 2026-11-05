package com.example.esercitazione01.exception;

public class TransizioneNonConsentitaException extends RuntimeException {
    public TransizioneNonConsentitaException(String message) {
        super(message);
    }
}