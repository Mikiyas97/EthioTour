package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.Destination;
import com.ethiotour.backend.service.repository.DestinationRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

/**
 * Coordinates public destination catalog discovery, filtering, pagination, and sorting.
 */
@Service
public class DestinationService {

    public static final int DEFAULT_PAGE = 0;
    public static final int DEFAULT_SIZE = 20;
    public static final int MAX_SIZE = 50;
    public static final String DEFAULT_SORT = "name,asc";

    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of(
            "name",
            "region",
            "category",
            "code",
            "featured",
            "createdAt"
    );

    private final DestinationRepository destinationRepository;

    public DestinationService(DestinationRepository destinationRepository) {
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
        if (page < 0) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Page index must be 0 or greater");
        }
        if (size < 1 || size > MAX_SIZE) {
            throw new DomainException(
                    DomainErrorCode.VALIDATION_ERROR,
                    "Page size must be between 1 and " + MAX_SIZE
            );
        }

        Pageable pageable = PageRequest.of(page, size, parseSort(sort));
        return destinationRepository.search(normalize(query), normalize(region), normalize(category), true, pageable);
    }

    @Transactional(readOnly = true)
    public Destination getByIdOrSlug(String idOrSlug) {
        String normalized = normalize(idOrSlug);
        if (normalized == null) {
            throw new DomainException(DomainErrorCode.NOT_FOUND, "Destination not found");
        }

        Optional<UUID> parsedId = tryParseUuid(normalized);
        Optional<Destination> found = parsedId.isPresent()
                ? destinationRepository.findById(parsedId.get())
                : destinationRepository.findBySlug(normalized.toLowerCase(Locale.ROOT));

        return found.orElseThrow(() -> new DomainException(
                DomainErrorCode.NOT_FOUND,
                "Destination not found for identifier '" + normalized + "'"
        ));
    }

    private Optional<UUID> tryParseUuid(String value) {
        try {
            return Optional.of(UUID.fromString(value));
        } catch (IllegalArgumentException ex) {
            return Optional.empty();
        }
    }

    private Sort parseSort(String sortParam) {
        if (sortParam == null || sortParam.isBlank()) {
            return Sort.by(Sort.Direction.ASC, "name");
        }

        String[] parts = sortParam.split(",", -1);
        if (parts.length > 2) {
            throw new DomainException(
                    DomainErrorCode.VALIDATION_ERROR,
                    "Sort parameter must follow 'field' or 'field,asc|desc' format"
            );
        }

        String field = parts[0].trim();
        if (!ALLOWED_SORT_FIELDS.contains(field)) {
            throw new DomainException(
                    DomainErrorCode.VALIDATION_ERROR,
                    "Unsupported sort field '" + field + "'. Allowed fields: " + String.join(", ", ALLOWED_SORT_FIELDS)
            );
        }

        Sort.Direction direction = Sort.Direction.ASC;
        if (parts.length == 2 && !parts[1].isBlank()) {
            String dir = parts[1].trim().toLowerCase(Locale.ROOT);
            direction = switch (dir) {
                case "asc" -> Sort.Direction.ASC;
                case "desc" -> Sort.Direction.DESC;
                default -> throw new DomainException(
                        DomainErrorCode.VALIDATION_ERROR,
                        "Invalid sort direction '" + parts[1].trim() + "'. Allowed directions: asc, desc"
                );
            };
        }

        return Sort.by(direction, field);
    }

    private String normalize(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }
}
