package org.example.hitachimobile.exception;

public class InvalidEmailException extends RuntimeException {
    public InvalidEmailException() {
        super("Invalid email details!");
    }
}
