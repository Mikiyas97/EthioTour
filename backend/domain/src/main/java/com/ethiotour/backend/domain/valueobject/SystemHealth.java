package com.ethiotour.backend.domain.valueobject;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.enums.SystemStatus;
import com.ethiotour.backend.domain.exception.DomainException;

import java.time.Instant;
import java.util.List;

/**
 * Aggregate value object representing overall system health derived from component states.
 */
public record SystemHealth(
        String serviceName,
        SystemStatus status,
        Instant checkedAt,
        List<ServiceHealth> components
) {

    public SystemHealth {
        if (serviceName == null || serviceName.isBlank()) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Service name must not be blank");
        }
        if (status == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "System status must not be null");
        }
        if (checkedAt == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "checkedAt must not be null");
        }
        components = components == null ? List.of() : List.copyOf(components);
    }

    /**
     * Derives overall status from component health checks: any DOWN yields DOWN, else any DEGRADED yields DEGRADED.
     */
    public static SystemHealth evaluate(String serviceName, Instant checkedAt, List<ServiceHealth> components) {
        List<ServiceHealth> safeComponents = components == null ? List.of() : List.copyOf(components);
        SystemStatus overall = SystemStatus.UP;
        for (ServiceHealth component : safeComponents) {
            if (component.status() == SystemStatus.DOWN) {
                overall = SystemStatus.DOWN;
                break;
            }
            if (component.status() == SystemStatus.DEGRADED) {
                overall = SystemStatus.DEGRADED;
            }
        }
        return new SystemHealth(serviceName, overall, checkedAt, safeComponents);
    }
}
