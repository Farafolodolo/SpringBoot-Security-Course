package com.biblioteca.biblioteca_app.exceptions;

public class UsernameAlreadyExistsException extends RuntimeException {
    public UsernameAlreadyExistsException(String mensaje) {
        super(mensaje);
    }
}