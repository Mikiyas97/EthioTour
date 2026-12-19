package com.ethiotour.backend.service.repository;

import com.ethiotour.backend.domain.valueobject.ServiceHealth;

/**
 * Persistence boundary for verifying database connectivity without exposing JPA/SQL details to services.
 */
public interface DatabaseHealthRepository {

    ServiceHealth checkDatabaseHealth();
}
