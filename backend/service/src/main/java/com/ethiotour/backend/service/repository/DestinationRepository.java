package com.ethiotour.backend.service.repository;

import com.ethiotour.backend.domain.model.Destination;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;

/**
 * Persistence boundary for tourism destination catalog queries.
 */
public interface DestinationRepository {

    default Page<Destination> search(String query, String region, String category, Pageable pageable) {
        return search(query, region, category, false, pageable);
    }

    Page<Destination> search(String query, String region, String category, boolean publishedOnly, Pageable pageable);

    Optional<Destination> findById(UUID id);

    Optional<Destination> findBySlug(String slug);

    boolean existsBySlug(String slug);

    boolean existsByCodeIgnoreCase(String code);

    Destination save(Destination destination);

    void deleteById(UUID id);

    long countAll();
}
