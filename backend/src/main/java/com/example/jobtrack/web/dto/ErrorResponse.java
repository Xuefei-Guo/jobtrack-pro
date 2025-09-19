package com.example.jobtrack.web.dto;

public record ErrorResponse(
    String message,
    String details,
    long timestamp
) {
    public ErrorResponse(String message, String details) {
        this(message, details, System.currentTimeMillis());
    }
    
    public ErrorResponse(String message) {
        this(message, null, System.currentTimeMillis());
    }
}