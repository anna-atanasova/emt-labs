package com.example.labs.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidAccommodationException extends RuntimeException {
    public InvalidAccommodationException(String message) {
        super(message);
    }
}
