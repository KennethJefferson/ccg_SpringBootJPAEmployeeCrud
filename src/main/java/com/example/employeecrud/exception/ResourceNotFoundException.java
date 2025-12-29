package com.example.employeecrud.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Custom Exception for Resource Not Found scenarios.
 *
 * This exception is thrown when a requested resource (e.g., Employee) is not found
 * in the database. The @ResponseStatus annotation ensures that when this exception
 * is thrown, the HTTP response status will be 404 (NOT_FOUND).
 *
 * As discussed in the course:
 * - Custom exceptions help in better error handling
 * - The exception captures the source name, field name, and field value
 * - This provides meaningful error messages to API consumers
 */
@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Name of the resource (e.g., "Employee", "Department")
     */
    private String resourceName;

    /**
     * Name of the field used for lookup (e.g., "id", "email")
     */
    private String fieldName;

    /**
     * Value of the field that was searched for
     */
    private Object fieldValue;

    /**
     * Constructor for ResourceNotFoundException.
     *
     * @param resourceName Name of the resource that was not found
     * @param fieldName    Name of the field used for searching
     * @param fieldValue   Value of the field that was searched
     */
    public ResourceNotFoundException(String resourceName, String fieldName, Object fieldValue) {
        super(String.format("%s not found with %s : '%s'", resourceName, fieldName, fieldValue));
        this.resourceName = resourceName;
        this.fieldName = fieldName;
        this.fieldValue = fieldValue;
    }

    /**
     * Simple constructor with just a message.
     *
     * @param message Error message
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }

    // Getters only (as mentioned in the course - no point setting values at this stage)

    public String getResourceName() {
        return resourceName;
    }

    public String getFieldName() {
        return fieldName;
    }

    public Object getFieldValue() {
        return fieldValue;
    }
}
