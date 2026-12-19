package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.Destination;
import com.ethiotour.backend.service.repository.DestinationRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/**
 * Coordinates administrator CRUD operations for tourism destinations.
 */
@Service
public class AdminDestinationService {

    private static final Map<String, String> ALLOWED_SORT_FIELDS = Map.of(
            "name", "name",
            "region", "region",
            "category", "category",
            "code", "code",
            "featured", "featured",
            "createdAt", "createdAt",
            "updatedAt", "updatedAt"
    );

    private final DestinationRepository destinationRepository;

    public AdminDestinationService(DestinationRepository destinationRepository) {
        this.destinationRepository = destinationRepository;
    }

    @Transactional(readOnly = true)
    public Page<Destination> listDestinations(
            String query,
            String region,
            String category,
            int page,
            int size,
            String sort
    ) {
        Pageable pageable = CatalogQuerySupport.buildPageable(page, size, sort, ALLOWED_SORT_FIELDS, "code");
        return destinationRepository.search(normalizeOptional(query), normalizeOptional(region), normalizeOptional(category), pageable);
    }

    @Transactional(readOnly = true)
    public Destination getDestinationById(UUID id) {
        return destinationRepository.findById(id)
                .orElseThrow(() -> new DomainException(DomainErrorCode.NOT_FOUND, "Destination not found: " + id));
    }

    @Transactional
    public Destination createDestination(
            String code,
            String slug,
            String name,
            String region,
            String category,
            String summary,
            String description,
            List<String> highlights,
            String bestTimeToVisit,
            String imageUrl,
            boolean featured
    ) {
        String normalizedCode = normalizeRequired(code, "Code");
        String normalizedSlug = normalizeSlug(slug);

        if (destinationRepository.existsByCodeIgnoreCase(normalizedCode)) {
            throw new DomainException(
                    DomainErrorCode.CONFLICT,
                    "Destination code already exists: " + normalizedCode
            );
        }
        if (destinationRepository.existsBySlug(normalizedSlug)) {
            throw new DomainException(
                    DomainErrorCode.CONFLICT,
                    "Destination slug already exists: " + normalizedSlug
            );
        }

        Instant now = Instant.now();
        Destination destination = new Destination(
                UUID.randomUUID(),
                normalizedCode,
                normalizedSlug,
                normalizeRequired(name, "Name"),
                normalizeRequired(region, "Region"),
                normalizeRequired(category, "Category"),
                normalizeRequired(summary, "Summary"),
                normalizeRequired(description, "Description"),
                normalizeHighlights(highlights),
                normalizeOptional(bestTimeToVisit),
                normalizeOptional(imageUrl),
                featured,
                now,
                now
        );
        return destinationRepository.save(destination);
    }

    @Transactional
    public Destination updateDestination(
            UUID id,
            String code,
            String slug,
            String name,
            String region,
            String category,
            String summary,
            String description,
            List<String> highlights,
            String bestTimeToVisit,
            String imageUrl,
            boolean featured
    ) {
        Destination existing = getDestinationById(id);
        String normalizedCode = normalizeRequired(code, "Code");
        String normalizedSlug = normalizeSlug(slug);

        if (!existing.getCode().equalsIgnoreCase(normalizedCode)
                && destinationRepository.existsByCodeIgnoreCase(normalizedCode)) {
            throw new DomainException(
                    DomainErrorCode.CONFLICT,
                    "Destination code already exists: " + normalizedCode
            );
        }
        if (!existing.getSlug().equalsIgnoreCase(normalizedSlug)
                && destinationRepository.existsBySlug(normalizedSlug)) {
            throw new DomainException(
                    DomainErrorCode.CONFLICT,
                    "Destination slug already exists: " + normalizedSlug
            );
        }

        Destination updated = new Destination(
                existing.getId(),
                normalizedCode,
                normalizedSlug,
                normalizeRequired(name, "Name"),
                normalizeRequired(region, "Region"),
                normalizeRequired(category, "Category"),
                normalizeRequired(summary, "Summary"),
                normalizeRequired(description, "Description"),
                normalizeHighlights(highlights),
                normalizeOptional(bestTimeToVisit),
                normalizeOptional(imageUrl),
                featured,
                existing.getCreatedAt(),
                Instant.now()
        );
        return destinationRepository.save(updated);
    }

    @Transactional
    public void deleteDestination(UUID id) {
        getDestinationById(id);
        destinationRepository.deleteById(id);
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

    private List<String> normalizeHighlights(List<String> raw) {
        if (raw == null || raw.isEmpty()) {
            return List.of();
        }
        return raw.stream()
                .map(item -> {
                    if (item == null || item.isBlank()) {
                        throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Highlight entries must not be blank");
                    }
                    String trimmed = item.trim();
                    if (trimmed.contains(",")) {
                        throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Highlight entries must not contain commas");
                    }
                    return trimmed;
                })
                .toList();
    }
}
