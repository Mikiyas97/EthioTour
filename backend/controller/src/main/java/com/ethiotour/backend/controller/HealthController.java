package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.enums.SystemStatus;
import com.ethiotour.backend.domain.valueobject.SystemHealth;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.HealthStatusResponse;
import com.ethiotour.backend.service.HealthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST endpoint exposing backend service and database readiness for external clients.
 */
@RestController
@RequestMapping("/api/v1/health")
@Tag(name = "Health", description = "Service and dependency health diagnostics")
public class HealthController {

    private final HealthService healthService;

    public HealthController(HealthService healthService) {
        this.healthService = healthService;
    }

    @GetMapping
    @Operation(summary = "Check API and database health", description = "Returns operational status for the API and PostgreSQL connection.")
    public ResponseEntity<ApiResponse<HealthStatusResponse>> getHealth() {
        SystemHealth health = healthService.checkHealth();
        HealthStatusResponse payload = HealthStatusResponse.fromDomain(health);
        boolean healthy = health.status() != SystemStatus.DOWN;
        HttpStatus httpStatus = healthy ? HttpStatus.OK : HttpStatus.SERVICE_UNAVAILABLE;
        String message = healthy ? "Service is healthy" : "Service degraded or unavailable";
        return ResponseEntity.status(httpStatus).body(ApiResponse.of(healthy, message, payload));
    }
}
