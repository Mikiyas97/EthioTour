package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.SystemStatus;
import com.ethiotour.backend.domain.valueobject.ServiceHealth;
import com.ethiotour.backend.domain.valueobject.SystemHealth;
import com.ethiotour.backend.service.repository.DatabaseHealthRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

/**
 * Application service coordinating system health checks across infrastructure components.
 */
@Service
public class HealthService {

    private final DatabaseHealthRepository databaseHealthRepository;
    private final String applicationName;

    public HealthService(
            DatabaseHealthRepository databaseHealthRepository,
            @Value("${spring.application.name:ethiotour-backend}") String applicationName
    ) {
        this.databaseHealthRepository = databaseHealthRepository;
        this.applicationName = applicationName;
    }

    @Transactional(readOnly = true)
    public SystemHealth checkHealth() {
        ServiceHealth apiHealth = new ServiceHealth("api", SystemStatus.UP, "Application is running");
        ServiceHealth databaseHealth = databaseHealthRepository.checkDatabaseHealth();
        return SystemHealth.evaluate(applicationName, Instant.now(), List.of(apiHealth, databaseHealth));
    }
}
