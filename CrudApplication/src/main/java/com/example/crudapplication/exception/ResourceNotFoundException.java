package com.example.crudapplication.exception;

/**
 * Thrown when a requested attendance record does not exist.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
