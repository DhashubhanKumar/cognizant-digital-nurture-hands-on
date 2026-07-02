package com.testing.friend.model;

public class CustomExceptionThrower {
    public void validateString(String input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("String cannot be empty");
        }
    }
}
