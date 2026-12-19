package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.SystemStatus;
import com.ethiotour.backend.domain.valueobject.ServiceHealth;
import com.ethiotour.backend.domain.valueobject.SystemHealth;
import com.ethiotour.backend.service.repository.DatabaseHealthRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class HealthServiceTest {

    @Mock
    private DatabaseHealthRepository databaseHealthRepository;

    @Test
    void checkHealthReturnsDownWhenDatabaseIsUnreachable() {
        when(databaseHealthRepository.checkDatabaseHealth())
                .thenReturn(new ServiceHealth("database", SystemStatus.DOWN, "Database unreachable"));

        HealthService service = new HealthService(databaseHealthRepository, "ethiotour-backend");
        SystemHealth health = service.checkHealth();

        assertThat(health.status()).isEqualTo(SystemStatus.DOWN);
        assertThat(health.components())
                .extracting(ServiceHealth::name)
                .containsExactly("api", "database");
    }
}
