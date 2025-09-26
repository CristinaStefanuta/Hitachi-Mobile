package org.example.hitachimobile.exception;

public class DetailsDoesNotExistException extends RuntimeException {
    public DetailsDoesNotExistException() {
        super("No request placed for you.");
    }
}
