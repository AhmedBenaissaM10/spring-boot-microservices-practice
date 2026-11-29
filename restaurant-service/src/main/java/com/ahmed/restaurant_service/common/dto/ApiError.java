package com.ahmed.restaurant_service.common.dto;

import org.springframework.http.HttpStatus;

import java.time.Instant;
import java.util.Map;

public record ApiError(
        int status,
        String error,
        String message,
        String path,
        Instant timestamp,
        Map<String, String> validationErrors
) {
    public static ApiError of(HttpStatus status, String message, String path) {
        return new ApiError(status.value(), status.getReasonPhrase(), message, path, Instant.now(), null);
    }

    public static ApiError of(HttpStatus status, String message, String path, Map<String, String> validationErrors) {
        return new ApiError(status.value(), status.getReasonPhrase(), message, path, Instant.now(), validationErrors);
    }
}
