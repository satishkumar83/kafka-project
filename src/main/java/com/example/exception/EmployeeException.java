package com.example.exception;

public class EmployeeException extends RuntimeException {

    private String errorCode;
    private String errorMessage;

    public EmployeeException(String message, String errorCode, String errorMessage) {
        super(message);
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
    }
}
