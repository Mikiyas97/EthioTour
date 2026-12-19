package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.valueobject.ServiceHealth;
import com.ethiotour.backend.domain.valueobject.SystemHealth;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * REST response DTO for system health status, decoupled from internal domain objects.
 */
public record HealthStatusResponse(
        String status,
        String service,
        Instant checkedAt,
        Map<String, ComponentHealthResponse> components
) {

    public static HealthStatusResponse fromDomain(SystemHealth systemHealth) {
        Map<String, ComponentHealthResponse> componentMap = new LinkedHashMap<>();
        for (ServiceHealth component : systemHealth.components()) {
            componentMap.put(
                    component.name(),
                    new ComponentHealthResponse(component.status().name(), component.detail())
            );
        }
        return new HealthStatusResponse(
                systemHealth.status().name(),
                systemHealth.serviceName(),
                systemHealth.checkedAt(),
                componentMap
        );
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public record ComponentHealthResponse(String status, String detail) {
    }
}
