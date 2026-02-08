package com.devsenior.svacca.user.exception;

public class UserAlreadyExistException extends RuntimeException {
    
    public UserAlreadyExistException() {
        this("Usuario ya existente en el sistema");
    }

    public UserAlreadyExistException(String message) {
        super(message);
    }
}
