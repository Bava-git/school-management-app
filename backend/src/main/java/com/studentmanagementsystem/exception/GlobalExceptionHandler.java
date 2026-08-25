package com.studentmanagementsystem.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<?> handleResourceNotFoundException(ResourceNotFoundException ex, HttpServletRequest request) {
        return buildErrorResponse(HttpStatus.NOT_FOUND, "ResourceNotFoundException", ex.getMessage(),
                ex.getAllIds(), request);
    }

    @ExceptionHandler(ResourceAlreadyExistException.class)
    public ResponseEntity<?> handleResourceAlreadyExist(ResourceAlreadyExistException ex, HttpServletRequest request) {
        return buildErrorResponse(HttpStatus.CONFLICT, "ResourceAlreadyExist", ex.getMessage(),
                ex.getAllIds(), request);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidationErrors(MethodArgumentNotValidException ex, HttpServletRequest request) {
        Map<String, String> fieldErrors = ex.getBindingResult().getFieldErrors().stream()
                .collect(Collectors.toMap(
                        fieldError -> fieldError.getField(),
                        fieldError -> fieldError.getDefaultMessage() == null
                                ? "Invalid value" : fieldError.getDefaultMessage(),
                        (first, second) -> first));

        Map<String, Object> response = baseBody(HttpStatus.BAD_REQUEST, "ValidationError",
                "Request validation failed", request);
        response.put("errors", fieldErrors);
        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<?> handleBadCredentials(BadCredentialsException ex, HttpServletRequest request) {
        return buildErrorResponse(HttpStatus.UNAUTHORIZED, "Unauthorized", "Invalid Credentials", null, request);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<?> handleIllegalArgument(IllegalArgumentException ex, HttpServletRequest request) {
        return buildErrorResponse(HttpStatus.BAD_REQUEST, "BadRequest", ex.getMessage(), null, request);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleException(Exception ex, HttpServletRequest request) {
        return buildErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR, "InternalServerError",
                "An error occurred " + ex.getMessage(), null, request);
    }

    private ResponseEntity<?> buildErrorResponse(HttpStatus status, String errorCode, String message,
                                                 Map<String, String> ids, HttpServletRequest request) {
        Map<String, Object> response = baseBody(status, errorCode, message, request);
        response.put("ids", ids);
        return ResponseEntity.status(status).body(response);
    }

    private Map<String, Object> baseBody(HttpStatus status, String errorCode, String message,
                                         HttpServletRequest request) {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("status", status.value());
        response.put("errorCode", errorCode);
        response.put("displayMessage", message);
        response.put("timestamp", LocalDateTime.now());
        response.put("path", request.getRequestURI());
        return response;
    }
}