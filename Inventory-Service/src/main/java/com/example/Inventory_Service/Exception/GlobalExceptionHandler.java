package com.example.Inventory_Service.Exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {


    // =====================================================
    // INVENTORY NOT FOUND
    // =====================================================

    @ExceptionHandler(
            InventoryNotFoundException.class)
    public ResponseEntity<Map<String, Object>>
    handleInventoryNotFound(
            InventoryNotFoundException exception) {

        return buildResponse(

                HttpStatus.NOT_FOUND,

                "Inventory Not Found",

                exception.getMessage()
        );
    }


    // =====================================================
    // INSUFFICIENT STOCK
    // =====================================================

    @ExceptionHandler(
            InSufficientStockException.class
    )
    public ResponseEntity<Map<String, Object>>
    handleInsufficientStock(
            InSufficientStockException exception) {

        return buildResponse(

                HttpStatus.BAD_REQUEST,

                "Insufficient Stock",

                exception.getMessage()
        );
    }


    // =====================================================
    // VALIDATION
    // =====================================================

    @ExceptionHandler(
            MethodArgumentNotValidException.class
    )
    public ResponseEntity<Map<String, Object>>
    handleValidation(
            MethodArgumentNotValidException exception) {

        Map<String, String> errors =
                new HashMap<>();

        exception
                .getBindingResult()
                .getFieldErrors()
                .forEach(error ->
                        errors.put(
                                error.getField(),
                                error.getDefaultMessage()
                        )
                );

        Map<String, Object> response =
                new HashMap<>();

        response.put(
                "timestamp",
                LocalDateTime.now()
        );

        response.put(
                "status",
                HttpStatus.BAD_REQUEST.value()
        );

        response.put(
                "errors",
                errors
        );

        return ResponseEntity
                .badRequest()
                .body(response);
    }


    // =====================================================
    // ILLEGAL ARGUMENT
    // =====================================================

    @ExceptionHandler(
            IllegalArgumentException.class
    )
    public ResponseEntity<Map<String, Object>>
    handleIllegalArgument(
            IllegalArgumentException exception) {

        return buildResponse(

                HttpStatus.BAD_REQUEST,

                "Bad Request",

                exception.getMessage()
        );
    }


    // =====================================================
    // GENERIC
    // =====================================================

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>>
    handleGeneric(Exception exception) {

        return buildResponse(

                HttpStatus.INTERNAL_SERVER_ERROR,

                "Internal Server Error",

                exception.getMessage()
        );
    }


    // =====================================================
    // COMMON RESPONSE
    // =====================================================

    private ResponseEntity<Map<String, Object>>
    buildResponse(

            HttpStatus status,

            String error,

            String message) {

        Map<String, Object> response =
                new HashMap<>();

        response.put(
                "timestamp",
                LocalDateTime.now()
        );

        response.put(
                "status",
                status.value()
        );

        response.put(
                "error",
                error
        );

        response.put(
                "message",
                message
        );

        return ResponseEntity
                .status(status)
                .body(response);
    }
}