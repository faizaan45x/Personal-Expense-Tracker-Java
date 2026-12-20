package com.expensetracker.exception;

public class ValidationException extends Exception {
    public ValidationException(String message) {
        super(message);
    }
}