package com.ethiotour.backend.service.repository;

import com.ethiotour.backend.domain.model.VisitorProfile;

import java.util.Optional;
import java.util.UUID;

/**
 * Persistence boundary for visitor profiles.
 */
public interface VisitorProfileRepository {

    Optional<VisitorProfile> findByUserId(UUID userId);

    VisitorProfile save(VisitorProfile profile);
}
