package com.petmanager.exception;

import java.time.Instant;
import java.util.List;

public record ApiError(
        int status,
        String error,
        List<String> messages,
        Instant timestamp
) {
    public static ApiError of(int status, String error, String message) {
        return new ApiError(status, error, List.of(message), Instant.now());
    }

    public static ApiError of(int status, String error, List<String> messages) {
        return new ApiError(status, error, messages, Instant.now());
    }
}