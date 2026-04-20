package com.sau.travelpro3.exception;

public class resourceAlreadyExistsException extends RuntimeException {
    public resourceAlreadyExistsException(String message) {
        super(message);
    }
}