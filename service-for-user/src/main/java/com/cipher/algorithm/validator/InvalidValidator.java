package com.cipher.algorithm.validator;

public class InvalidValidator extends RuntimeException {
    public InvalidValidator(String message) {
        super(message);
    }
}
