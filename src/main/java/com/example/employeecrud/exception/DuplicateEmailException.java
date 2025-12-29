package com.example.employeecrud.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Custom Exception for Duplicate Email scenarios.
 *
 * This exception is thrown when attempting to create or update an employee
 * with an email address that already exists in the database.
 */
@ResponseStatus(value = HttpStatus.CONFLICT)
public class DuplicateEmailException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private String email;

    /**
     * Constructor with email parameter.
     *
     * @param email The duplicate email address
     */
    public DuplicateEmailException(String email) {
        super(String.format("An employee with email '%s' already exists", email));
        this.email = email;
    }

    /**
     * Constructor with custom message.
     *
     * @param message Custom error message
     * @param email   The duplicate email address
     */
    public DuplicateEmailException(String message, String email) {
        super(message);
        this.email = email;
    }

    public String getEmail() {
        return email;
    }
}
