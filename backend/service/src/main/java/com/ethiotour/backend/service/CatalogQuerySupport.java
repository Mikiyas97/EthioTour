package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Function;

/**
 * Shared pagination, allowlisted sorting, and id-or-slug lookup helpers for catalog services.
 */
public final class CatalogQuerySupport {

    public static final int MAX_PAGE_SIZE = 100;

    private CatalogQuerySupport() {
    }

    public static Pageable buildPageable(
            int page,
            int size,
            String sortParam,
            Map<String, String> allowedSortFields,
            String defaultSortProperty
    ) {
        if (page < 0) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Page index must be 0 or greater");
        }
        if (size < 1 || size > MAX_PAGE_SIZE) {
            throw new DomainException(
                    DomainErrorCode.VALIDATION_ERROR,
                    "Page size must be between 1 and " + MAX_PAGE_SIZE
            );
        }
        Sort sort = parseSort(sortParam, allowedSortFields, defaultSortProperty);
        return PageRequest.of(page, size, sort);
    }

    public static <T> T resolveByIdOrSlug(
            String idOrSlug,
            Function<UUID, Optional<T>> byIdLookup,
            Function<String, Optional<T>> bySlugLookup,
            String resourceLabel
    ) {
        if (idOrSlug == null || idOrSlug.isBlank()) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, resourceLabel + " identifier must not be blank");
        }
        String trimmed = idOrSlug.trim();
        Optional<T> found;
        try {
            UUID id = UUID.fromString(trimmed);
            found = byIdLookup.apply(id);
        } catch (IllegalArgumentException ex) {
            found = bySlugLookup.apply(trimmed.toLowerCase(Locale.ROOT));
        }
        return found.orElseThrow(() ->
                new DomainException(DomainErrorCode.NOT_FOUND, resourceLabel + " not found: " + trimmed));
    }

    private static Sort parseSort(
            String sortParam,
            Map<String, String> allowedSortFields,
            String defaultSortProperty
    ) {
        if (sortParam == null || sortParam.isBlank()) {
            return Sort.by(Sort.Order.asc(defaultSortProperty), Sort.Order.asc("id"));
        }

        String[] parts = sortParam.split(",", -1);
        if (parts.length > 2) {
            throw new DomainException(
                    DomainErrorCode.VALIDATION_ERROR,
                    "Sort parameter must follow 'field' or 'field,asc|desc'"
            );
        }

        String requestedField = parts[0].trim();
        String mappedProperty = allowedSortFields.get(requestedField);
        if (mappedProperty == null) {
            throw new DomainException(
                    DomainErrorCode.VALIDATION_ERROR,
                    "Unsupported sort field: " + requestedField
            );
        }

        Sort.Direction direction = Sort.Direction.ASC;
        if (parts.length == 2 && !parts[1].isBlank()) {
            String rawDirection = parts[1].trim().toLowerCase(Locale.ROOT);
            direction = switch (rawDirection) {
                case "asc" -> Sort.Direction.ASC;
                case "desc" -> Sort.Direction.DESC;
                default -> throw new DomainException(
                        DomainErrorCode.VALIDATION_ERROR,
                        "Unsupported sort direction: " + parts[1].trim()
                );
            };
        }

        return Sort.by(new Sort.Order(direction, mappedProperty), Sort.Order.asc("id"));
    }
}
