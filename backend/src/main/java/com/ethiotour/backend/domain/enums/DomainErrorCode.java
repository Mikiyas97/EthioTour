package com.ethiotour.backend.domain.enums;

/**
 * Framework-agnostic domain error classification mapped to transport codes in the presentation layer.
 */
public enum DomainErrorCode {
    VALIDATION_ERROR,
    UNAUTHORIZED,
    FORBIDDEN,
    NOT_FOUND,
    CONFLICT,
    BUSINESS_RULE_VIOLATION,
    INTERNAL_ERROR
}
