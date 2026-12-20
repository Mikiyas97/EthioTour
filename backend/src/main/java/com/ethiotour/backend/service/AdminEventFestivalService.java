package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.model.EventFestival;
import com.ethiotour.backend.repository.EventFestivalRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.UUID;

/**
 * Administrator write operations for events and festivals.
 */
@Service
public class AdminEventFestivalService {

    private static final String RESOURCE = "Event";

    private final EventFestivalRepository eventFestivalRepository;

    public AdminEventFestivalService(EventFestivalRepository eventFestivalRepository) {
        this.eventFestivalRepository = eventFestivalRepository;
    }

    @Transactional
    public EventFestival create(
            String slug,
            String name,
            String region,
            String category,
            String eventMonth,
            LocalDate eventDate,
            String location,
            String summary,
            String description,
            String imageUrl
    ) {
        String normalizedSlug = AdminCatalogValidation.normalizeSlug(slug);
        AdminCatalogValidation.ensureSlugAvailable(
                eventFestivalRepository.existsBySlug(normalizedSlug), RESOURCE, normalizedSlug);

        EventFestival event = EventFestival.create(
                normalizedSlug, name, region, category,
                eventMonth, eventDate, location, summary, description, imageUrl
        );
        return eventFestivalRepository.save(event);
    }

    @Transactional
    public EventFestival update(
            UUID id,
            String slug,
            String name,
            String region,
            String category,
            String eventMonth,
            LocalDate eventDate,
            String location,
            String summary,
            String description,
            String imageUrl
    ) {
        EventFestival existing = eventFestivalRepository.findById(id)
                .orElseThrow(() -> AdminCatalogValidation.notFound(RESOURCE, id));

        String normalizedSlug = AdminCatalogValidation.normalizeSlug(slug);
        AdminCatalogValidation.ensureSlugAvailable(
                eventFestivalRepository.existsBySlugAndIdNot(normalizedSlug, id), RESOURCE, normalizedSlug);

        existing.update(
                normalizedSlug, name, region, category,
                eventMonth, eventDate, location, summary, description, imageUrl
        );
        return eventFestivalRepository.save(existing);
    }

    @Transactional
    public void delete(UUID id) {
        EventFestival existing = eventFestivalRepository.findById(id)
                .orElseThrow(() -> AdminCatalogValidation.notFound(RESOURCE, id));
        eventFestivalRepository.deleteById(existing.getId());
    }
}
