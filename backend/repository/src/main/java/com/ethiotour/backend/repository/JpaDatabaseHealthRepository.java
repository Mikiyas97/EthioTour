package com.ethiotour.backend.repository;

import com.ethiotour.backend.service.repository.DatabaseHealthRepository;
import com.ethiotour.backend.domain.enums.SystemStatus;
import com.ethiotour.backend.domain.valueobject.ServiceHealth;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

/**
 * JPA-backed implementation of {@link DatabaseHealthRepository}.
 */
@Repository
public class JpaDatabaseHealthRepository implements DatabaseHealthRepository {

    private static final Logger log = LoggerFactory.getLogger(JpaDatabaseHealthRepository.class);

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public ServiceHealth checkDatabaseHealth() {
        try {
            entityManager.createNativeQuery("SELECT 1").getSingleResult();
            return new ServiceHealth("database", SystemStatus.UP, "PostgreSQL connection healthy");
        } catch (Exception ex) {
            log.warn("Database health check failed: {}", ex.getMessage());
            return new ServiceHealth("database", SystemStatus.DOWN, "Database unreachable");
        }
    }
}
