package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.Destination;
import com.ethiotour.backend.service.repository.DestinationRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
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
        return destinationRepository.search(
                normalizeOptional(query),
                normalizeOptional(region),
                normalizeOptional(category),
                false,
                pageable
        );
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
        return createDestination(
                code, slug, name, region, category,
                category != null && !category.isBlank() ? List.of(category) : List.of(),
                summary, description, null, null, null, null, null, null,
                highlights, bestTimeToVisit, imageUrl, List.of(), false, featured, true
        );
    }

    @Transactional
    public Destination createDestination(
            String code,
            String slug,
            String name,
            String region,
            String category,
            List<String> categories,
            String summary,
            String description,
            String culturalNote,
            String safetyGuideline,
            String ticketPriceRaw,
            BigDecimal entryFeeEtb,
            String openingHoursRaw,
            String openingHoursDisplay,
            List<String> highlights,
            String bestTimeToVisit,
            String imageUrl,
            List<String> gallery,
            boolean unesco,
            boolean featured,
            boolean published
    ) {
        String normalizedCode = (code == null || code.isBlank())
                ? generateNextCode()
                : normalizeRequired(code, "Code");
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
        String primaryCategory = normalizePrimaryCategory(category, categories);
        Destination destination = new Destination(
                UUID.randomUUID(),
                normalizedCode,
                normalizedSlug,
                normalizeRequired(name, "Name"),
                normalizeRequired(region, "Region"),
                primaryCategory,
                normalizeStringList(categories, false),
                normalizeRequired(summary, "Summary"),
                normalizeRequired(description, "Description"),
                normalizeOptional(culturalNote),
                normalizeOptional(safetyGuideline),
                normalizeOptional(ticketPriceRaw),
                entryFeeEtb,
                normalizeOptional(openingHoursRaw),
                normalizeOptional(openingHoursDisplay),
                normalizeHighlights(highlights),
                normalizeOptional(bestTimeToVisit),
                normalizeOptional(imageUrl),
                normalizeStringList(gallery, false),
                unesco,
                featured,
                published,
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
        return updateDestination(
                id, code, slug, name, region, category,
                existing.getCategories(), summary, description,
                existing.getCulturalNote(), existing.getSafetyGuideline(),
                existing.getTicketPriceRaw(), existing.getEntryFeeEtb(),
                existing.getOpeningHoursRaw(), existing.getOpeningHoursDisplay(),
                highlights, bestTimeToVisit, imageUrl, existing.getGallery(),
                existing.isUnesco(), featured, existing.isPublished()
        );
    }

    @Transactional
    public Destination updateDestination(
            UUID id,
            String code,
            String slug,
            String name,
            String region,
            String category,
            List<String> categories,
            String summary,
            String description,
            String culturalNote,
            String safetyGuideline,
            String ticketPriceRaw,
            BigDecimal entryFeeEtb,
            String openingHoursRaw,
            String openingHoursDisplay,
            List<String> highlights,
            String bestTimeToVisit,
            String imageUrl,
            List<String> gallery,
            boolean unesco,
            boolean featured,
            boolean published
    ) {
        Destination existing = getDestinationById(id);
        String normalizedCode = (code == null || code.isBlank())
                ? generateNextCode()
                : normalizeRequired(code, "Code");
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

        String primaryCategory = normalizePrimaryCategory(category, categories);
        Destination updated = new Destination(
                existing.getId(),
                normalizedCode,
                normalizedSlug,
                normalizeRequired(name, "Name"),
                normalizeRequired(region, "Region"),
                primaryCategory,
                normalizeStringList(categories, false),
                normalizeRequired(summary, "Summary"),
                normalizeRequired(description, "Description"),
                normalizeOptional(culturalNote),
                normalizeOptional(safetyGuideline),
                normalizeOptional(ticketPriceRaw),
                entryFeeEtb,
                normalizeOptional(openingHoursRaw),
                normalizeOptional(openingHoursDisplay),
                normalizeHighlights(highlights),
                normalizeOptional(bestTimeToVisit),
                normalizeOptional(imageUrl),
                normalizeStringList(gallery, false),
                unesco,
                featured,
                published,
                existing.getCreatedAt(),
                Instant.now()
        );
        return destinationRepository.save(updated);
    }

    @Transactional
    public Destination updatePublishStatus(UUID id, boolean published) {
        Destination existing = getDestinationById(id);
        Destination updated = new Destination(
                existing.getId(),
                existing.getCode(),
                existing.getSlug(),
                existing.getName(),
                existing.getRegion(),
                existing.getCategory(),
                existing.getCategories(),
                existing.getSummary(),
                existing.getDescription(),
                existing.getCulturalNote(),
                existing.getSafetyGuideline(),
                existing.getTicketPriceRaw(),
                existing.getEntryFeeEtb(),
                existing.getOpeningHoursRaw(),
                existing.getOpeningHoursDisplay(),
                existing.getHighlights(),
                existing.getBestTimeToVisit(),
                existing.getImageUrl(),
                existing.getGallery(),
                existing.isUnesco(),
                existing.isFeatured(),
                published,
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

    private String normalizePrimaryCategory(String category, List<String> categories) {
        if (category != null && !category.isBlank()) {
            return category.trim();
        }
        if (categories != null && !categories.isEmpty()) {
            return normalizeRequired(categories.getFirst(), "Category");
        }
        throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Category must not be blank");
    }

    private String normalizeSlug(String slug) {
        return normalizeRequired(slug, "Slug").toLowerCase(Locale.ROOT);
    }

    private String generateNextCode() {
        List<Destination> existing = destinationRepository
                .search(null, null, null, false, Pageable.unpaged())
                .getContent();
        int maxNum = 0;
        for (Destination d : existing) {
            String c = d.getCode();
            if (c != null && c.toUpperCase(Locale.ROOT).startsWith("ETD-")) {
                String suffix = c.substring(4).trim();
                if (!suffix.isEmpty() && suffix.chars().allMatch(Character::isDigit)) {
                    try {
                        maxNum = Math.max(maxNum, Integer.parseInt(suffix));
                    } catch (NumberFormatException ignored) {
                        // Ignore oversized numeric suffixes
                    }
                }
            }
        }
        int next = maxNum + 1;
        String candidate = String.format("ETD-%02d", next);
        while (destinationRepository.existsByCodeIgnoreCase(candidate)) {
            next++;
            candidate = String.format("ETD-%02d", next);
        }
        return candidate;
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
        return normalizeStringList(raw, true);
    }

    private List<String> normalizeStringList(List<String> raw, boolean forbidCommas) {
        if (raw == null || raw.isEmpty()) {
            return List.of();
        }
        return raw.stream()
                .filter(item -> item != null && !item.isBlank())
                .map(item -> {
                    String trimmed = item.trim();
                    if (forbidCommas && trimmed.contains(",")) {
                        throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Highlight entries must not contain commas");
                    }
                    return trimmed;
                })
                .toList();
    }
}
