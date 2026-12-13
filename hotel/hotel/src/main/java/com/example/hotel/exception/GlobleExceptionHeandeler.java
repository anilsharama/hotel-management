package com.example.hotel.exception;


import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.Map;

@RestControllerAdvice
public class GlobleExceptionHeandeler {
    @ExceptionHandler (SourceNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleSourceNotFound(SourceNotFoundException ex) {
        Map<String, Object> response = Map.of(
                "message", ex.getMessage(),
                "success", false,
                "Status", false
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
    
}
