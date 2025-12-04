package com.zubin.exception;

public class ResourceNotFoundException extends BusinessException {

    private final String resourceType;
    private final Object objectIdentifier;

    public ResourceNotFoundException() {
        resourceType = null;
        objectIdentifier = null;
    }

    public ResourceNotFoundException(String resourceType, Object objectIdentifier) {
        super(String.format("%s resource of identifier %s not found", resourceType, objectIdentifier));
        this.resourceType = resourceType;
        this.objectIdentifier = objectIdentifier;
    }

    public ResourceNotFoundException(String message, String resourceType, Object objectIdentifier) {
        super(message);
        this.resourceType = resourceType;
        this.objectIdentifier = objectIdentifier;
    }

    public String getResourceType() {
        return resourceType;
    }

    public Object getObjectIdentifier() {
        return objectIdentifier;
    }
}
