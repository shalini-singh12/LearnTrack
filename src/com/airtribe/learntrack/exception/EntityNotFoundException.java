package com.airtribe.learntrack.exception;

public class EntityNotFoundException extends RuntimeException {

    public EntityNotFoundException(String message) {
        super(message);
    }

    public EntityNotFoundException(String entityName, int id) {
        this(entityName + " with ID " + id + " was not found.");
    }
}