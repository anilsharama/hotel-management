package com.example.hotel.exception;

import org.springframework.web.bind.annotation.RestController;

@RestController 
public class SourceNotFoundException extends RuntimeException {

    public SourceNotFoundException(String message) {
        super(message);
    }
    
}
