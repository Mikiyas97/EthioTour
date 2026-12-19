package com.ethiotour.backend.domain.valueobject;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.enums.SystemStatus;
import com.ethiotour.backend.domain.exception.DomainException;

/**
 * Immutable value object representing the health of an individual dependency or component.
 */
public record ServiceHealth(String name, SystemStatus status, String detail) {

    public ServiceHealth {
        if (name == null || name.isBlank()) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Component name must not be blank");
        }
        if (status == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Component status must not be null");
        }
        name = name.trim();
        detail = (detail == null || detail.isBlank()) ? null : detail.trim();
    }
}
