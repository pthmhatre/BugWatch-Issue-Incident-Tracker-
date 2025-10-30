package com.example.bugwatch.exception;

import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<?> validation(MethodArgumentNotValidException ex){
    var errors = ex.getBindingResult().getFieldErrors().stream()
      .collect(Collectors.toMap(FieldError::getField, DefaultMessageSourceResolvable::getDefaultMessage));
    return ResponseEntity.badRequest().body(Map.of("error","VALIDATION","fields",errors));
  }

  @ExceptionHandler(RuntimeException.class)
  public ResponseEntity<?> runtime(RuntimeException ex){
    return ResponseEntity.status(HttpStatus.NOT_FOUND)
      .body(Map.of("error","NOT_FOUND","message", ex.getMessage()));
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<?> generic(Exception ex){
    return ResponseEntity.status(500).body(Map.of("error","INTERNAL","message","Unexpected error"));
  }
}
