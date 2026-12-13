package com.example.user.exceptation;

public class SourceNotFoundExceptation extends RuntimeException {

    public SourceNotFoundExceptation(String message) {
        super(message);
    }
}
