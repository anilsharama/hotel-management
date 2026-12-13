package com.example.user.exceptation;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import feign.FeignException;
import feign.RetryableException;
import java.util.Map;

@RestControllerAdvice
public class GlobleExceptiationHeandler {
    @ExceptionHandler (SourceNotFoundExceptation.class)
    public ResponseEntity<Map<String, Object>> handleSourceNotFound(SourceNotFoundExceptation ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorBody(ex.getMessage()));
    }

    @ExceptionHandler(RetryableException.class)
    public ResponseEntity<Map<String, Object>> handleUnavailableService(RetryableException ex) {
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(errorBody(
                "A required microservice is unavailable. Check that the rating and hotel services are running and registered with Eureka."
        ));
    }

    @ExceptionHandler(FeignException.class)
    public ResponseEntity<Map<String, Object>> handleDownstreamError(FeignException ex) {
        return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(errorBody(
                "A required microservice returned an error."
        ));
    }

    private Map<String, Object> errorBody(String message) {
        return Map.of("message", message, "success", false, "Status", false);
    }
}
