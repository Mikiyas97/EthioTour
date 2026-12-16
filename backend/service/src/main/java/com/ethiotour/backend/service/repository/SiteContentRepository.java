package com.ethiotour.backend.service.repository;

import com.ethiotour.backend.domain.model.SiteContent;

import java.util.Optional;

/**
 * Persistence boundary for curated homepage content and featured selections.
 */
public interface SiteContentRepository {

    Optional<SiteContent> findCurrent();

    SiteContent save(SiteContent content);
}
