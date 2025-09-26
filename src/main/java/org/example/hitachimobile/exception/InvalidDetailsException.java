package org.example.hitachimobile.exception;

public class InvalidDetailsException extends RuntimeException {
    public InvalidDetailsException() {
        super("Invalid details, please check again Subscriber Identity Module (SIM)number/Service number!");
    }
}
