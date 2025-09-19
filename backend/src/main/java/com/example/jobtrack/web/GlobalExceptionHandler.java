package com.example.jobtrack.web;

import com.example.jobtrack.web.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.validation.FieldError;
import jakarta.validation.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.stream.Collectors;

/**
 * Global Exception Handler
 * 
 * This class handles all unhandled exceptions across the application and provides
 * consistent error responses to clients. It logs errors appropriately and returns
 * user-friendly error messages while hiding sensitive implementation details.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
    
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * Handle validation errors from request body validation
     * 
     * @param ex The method argument validation exception
     * @return Error response with validation failure details
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationErrors(MethodArgumentNotValidException ex) {
        String errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining(", "));
        
        logger.warn("Input validation failed: {}", errors);
        return ResponseEntity.badRequest()
                .body(new ErrorResponse("Input validation failed", errors));
    }

    /**
     * Handle constraint violation errors from entity validation
     * 
     * @param ex The constraint violation exception
     * @return Error response with constraint violation details
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponse> handleConstraintViolation(ConstraintViolationException ex) {
        String errors = ex.getConstraintViolations()
                .stream()
                .map(jakarta.validation.ConstraintViolation::getMessage)
                .collect(Collectors.joining(", "));
        
        logger.warn("Data validation failed: {}", errors);
        return ResponseEntity.badRequest()
                .body(new ErrorResponse("Data validation failed", errors));
    }

    /**
     * Handle illegal argument exceptions (business logic violations)
     * 
     * @param ex The illegal argument exception
     * @return Error response with argument error details
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgument(IllegalArgumentException ex) {
        logger.warn("Request parameter error: {}", ex.getMessage());
        return ResponseEntity.badRequest()
                .body(new ErrorResponse("Request parameter error", ex.getMessage()));
    }

    /**
     * Handle runtime exceptions (unexpected application errors)
     * 
     * @param ex The runtime exception
     * @return Error response with generic server error message
     */
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponse> handleRuntimeException(RuntimeException ex) {
        logger.error("Runtime error: ", ex);
        // Development environment can show more error details
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse("Internal server error", ex.getMessage()));
    }

    /**
     * Handle all other unhandled exceptions
     * 
     * @param ex The generic exception
     * @return Error response with generic error message
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        logger.error("Unhandled exception: ", ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse("Internal server error", "An unknown error occurred, please check the logs"));
    }
}