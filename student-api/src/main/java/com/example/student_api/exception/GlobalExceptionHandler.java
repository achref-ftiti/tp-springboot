package com.example.student_api.exception;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.MethodArgumentNotValidException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String>
    handleValidation(MethodArgumentNotValidException ex) {
        return
                ResponseEntity.badRequest().body(ex.getFieldError().getDefaultMessage());
    }
}
