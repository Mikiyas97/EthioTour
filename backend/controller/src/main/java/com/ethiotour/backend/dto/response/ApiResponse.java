package com.ethiotour.backend.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.Instant;
import java.util.List;

/**
 * Standard JSON response envelope shared across all REST endpoints.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse<T>(
        boolean success,
        String message,
        String errorCode,
        T data,
        List<FieldErrorDetail> errors,
        Instant timestamp
) {

    public static <T> ApiResponse<T> ok(T data) {
        return new ApiResponse<>(true, "Success", null, data, null, Instant.now());
    }

    public static <T> ApiResponse<T> ok(String message, T data) {
        return new ApiResponse<>(true, message, null, data, null, Instant.now());
    }

    public static <T> ApiResponse<T> of(boolean success, String message, T data) {
        return new ApiResponse<>(success, message, null, data, null, Instant.now());
    }

    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(false, message, null, null, null, Instant.now());
    }

    public static <T> ApiResponse<T> error(String errorCode, String message) {
        return new ApiResponse<>(false, message, errorCode, null, null, Instant.now());
    }

    public static <T> ApiResponse<T> error(String message, List<FieldErrorDetail> errors) {
        return new ApiResponse<>(false, message, null, null, errors, Instant.now());
    }

    public static <T> ApiResponse<T> error(String errorCode, String message, List<FieldErrorDetail> errors) {
        return new ApiResponse<>(false, message, errorCode, null, errors, Instant.now());
    }

    public record FieldErrorDetail(String field, String message) {
    }
}
