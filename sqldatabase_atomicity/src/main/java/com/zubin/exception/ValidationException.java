package com.zubin.exception;

public class ValidationException extends BusinessException {
    private final String resourceType;
    private final Object objectIdentifier;

    public ValidationException() {
        resourceType = null;
        objectIdentifier = null;
        super();
    }

    public ValidationException(String message) {
        super(message);
        resourceType = null;
        objectIdentifier = null;
    }

    public ValidationException(String resourceType, Object objectIdentifier, String message) {
        super(message);
        this.resourceType = resourceType;
        this.objectIdentifier = objectIdentifier;
    }
}
