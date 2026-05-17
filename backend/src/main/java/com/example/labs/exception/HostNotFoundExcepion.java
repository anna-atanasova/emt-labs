package com.example.labs.exception;

import jakarta.persistence.EntityNotFoundException;

public class HostNotFoundExcepion extends EntityNotFoundException {
    public HostNotFoundExcepion(String message) {
        super(message);
    }
}
