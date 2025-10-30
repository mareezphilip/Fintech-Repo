package com.task.fintech.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.transaction.InvalidTransactionException;

@RestControllerAdvice
public class GlobalExceptionHandler {

@ExceptionHandler(InvalidTransactionException.class)
public ResponseEntity<?> handleInvalidTransaction(InvalidTransactionException ex) {
    return ResponseEntity.badRequest().body(
        new ErrorResponse(ex.getMessage())
    );
}


    static class ErrorResponse {
        private String message;

        public ErrorResponse(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }
    }
}