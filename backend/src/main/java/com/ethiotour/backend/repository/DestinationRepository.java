package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.model.Destination;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Persistence boundary for tourism destination catalog queries.
 */
public interface DestinationRepository {

    Page<Destination> search(String query, String region, String category, Pageable pageable);
}
