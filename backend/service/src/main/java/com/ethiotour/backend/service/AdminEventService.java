package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.EventFestival;
import com.ethiotour.backend.service.repository.EventFestivalRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/**
 * Coordinates administrator CRUD operations for Ethiopian events and festivals.
 */
@Service
public class AdminEventService {

    private static final Map<String, String> ALLOWED_SORT_FIELDS = Map.of(
            "name", "name",
            "region", "region",
            "category", "category",
            "eventMonth", "eventMonth",
            "eventDate", "eventDate",
            "location", "location",
            "createdAt", "createdAt",
            "updatedAt", "updatedAt"
    );

    private final EventFestivalRepository eventFestivalRepository;

    public AdminEventService(EventFestivalRepository eventFestivalRepository) {
        this.eventFestivalRepository = eventFestivalRepository;
    }

    @Transactional(readOnly = true)
    public Page<EventFestival> listEvents(
            String query,
            String region,
            String eventMonth,
            int page,
            int size,
            String sort
    ) {
        Pageable pageable = CatalogQuerySupport.buildPageable(page, size, sort, ALLOWED_SORT_FIELDS, "eventDate");
        return eventFestivalRepository.search(
                normalizeOptional(query),
                normalizeOptional(region),
                normalizeOptional(eventMonth),
                pageable
        );
    }

    @Transactional(readOnly = true)
    public EventFestival getEventById(UUID id) {
        return eventFestivalRepository.findById(id)
                .orElseThrow(() -> new DomainException(DomainErrorCode.NOT_FOUND, "Event not found: " + id));
    }

    @Transactional
    public EventFestival createEvent(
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
        String normalizedSlug = normalizeSlug(slug);
        if (eventFestivalRepository.existsBySlug(normalizedSlug)) {
            throw new DomainException(DomainErrorCode.CONFLICT, "Event slug already exists: " + normalizedSlug);
        }

        Instant now = Instant.now();
        EventFestival event = new EventFestival(
                UUID.randomUUID(),
                normalizedSlug,
                normalizeRequired(name, "Name"),
                normalizeRequired(region, "Region"),
                normalizeRequired(category, "Category"),
                normalizeRequired(eventMonth, "Event month"),
                eventDate,
                normalizeRequired(location, "Location"),
                normalizeRequired(summary, "Summary"),
                normalizeRequired(description, "Description"),
                normalizeOptional(imageUrl),
                now,
                now
        );
        return eventFestivalRepository.save(event);
    }

    @Transactional
    public EventFestival updateEvent(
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
        EventFestival existing = getEventById(id);
        String normalizedSlug = normalizeSlug(slug);

        if (!existing.getSlug().equalsIgnoreCase(normalizedSlug)
                && eventFestivalRepository.existsBySlug(normalizedSlug)) {
            throw new DomainException(DomainErrorCode.CONFLICT, "Event slug already exists: " + normalizedSlug);
        }

        EventFestival updated = new EventFestival(
                existing.getId(),
                normalizedSlug,
                normalizeRequired(name, "Name"),
                normalizeRequired(region, "Region"),
                normalizeRequired(category, "Category"),
                normalizeRequired(eventMonth, "Event month"),
                eventDate,
                normalizeRequired(location, "Location"),
                normalizeRequired(summary, "Summary"),
                normalizeRequired(description, "Description"),
                normalizeOptional(imageUrl),
                existing.getCreatedAt(),
                Instant.now()
        );
        return eventFestivalRepository.save(updated);
    }

    @Transactional
    public void deleteEvent(UUID id) {
        getEventById(id);
        eventFestivalRepository.deleteById(id);
    }

    private String normalizeSlug(String slug) {
        return normalizeRequired(slug, "Slug").toLowerCase(Locale.ROOT);
    }

    private String normalizeRequired(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, fieldName + " must not be blank");
        }
        return value.trim();
    }

    private String normalizeOptional(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }
}
