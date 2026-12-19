package com.ethiotour.backend.domain.valueobject;

import com.ethiotour.backend.domain.enums.SystemStatus;
import com.ethiotour.backend.domain.exception.DomainException;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class SystemHealthTest {

    @Test
    void evaluateReturnsUpWhenAllComponentsAreUp() {
        SystemHealth result = SystemHealth.evaluate(
                "ethiotour-backend",
                Instant.now(),
                List.of(
                        new ServiceHealth("api", SystemStatus.UP, "running"),
                        new ServiceHealth("database", SystemStatus.UP, "connected")
                )
        );

        assertThat(result.status()).isEqualTo(SystemStatus.UP);
        assertThat(result.components()).hasSize(2);
    }

    @Test
    void evaluateReturnsDownWhenAnyComponentIsDown() {
        SystemHealth result = SystemHealth.evaluate(
                "ethiotour-backend",
                Instant.now(),
                List.of(
                        new ServiceHealth("api", SystemStatus.UP, null),
                        new ServiceHealth("database", SystemStatus.DOWN, "unreachable")
                )
        );

        assertThat(result.status()).isEqualTo(SystemStatus.DOWN);
    }

    @Test
    void serviceHealthRejectsBlankComponentName() {
        assertThatThrownBy(() -> new ServiceHealth("   ", SystemStatus.UP, null))
                .isInstanceOf(DomainException.class)
                .hasMessageContaining("Component name");
    }
}
