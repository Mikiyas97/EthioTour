package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.EventFestival;
import com.ethiotour.backend.service.repository.EventFestivalRepository;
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
 * Coordinates public events and festivals discovery, filtering, pagination, sorting, and detail lookup.
 */
@Service
public class EventFestivalService {

    public static final int MAX_SIZE = 50;

    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of(
            "name",
            "region",
            "category",
            "eventMonth",
            "eventDate",
            "location",
            "createdAt"
    );

    private final EventFestivalRepository eventFestivalRepository;

    public EventFestivalService(EventFestivalRepository eventFestivalRepository) {
        this.eventFestivalRepository = eventFestivalRepository;
    }

    @Transactional(readOnly = true)
    public Page<EventFestival> listEvents(
            String query,
            String region,
            String month,
            String eventMonth,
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

        String resolvedMonth = resolveMonthFilter(month, eventMonth);
        Pageable pageable = PageRequest.of(page, size, parseSort(sort));
        return eventFestivalRepository.search(normalize(query), normalize(region), resolvedMonth, pageable);
    }

    @Transactional(readOnly = true)
    public EventFestival getByIdOrSlug(String idOrSlug) {
        String normalized = normalize(idOrSlug);
        if (normalized == null) {
            throw new DomainException(DomainErrorCode.NOT_FOUND, "Event not found");
        }

        Optional<UUID> parsedId = tryParseUuid(normalized);
        Optional<EventFestival> found = parsedId.isPresent()
                ? eventFestivalRepository.findById(parsedId.get())
                : eventFestivalRepository.findBySlug(normalized.toLowerCase(Locale.ROOT));

        return found.orElseThrow(() -> new DomainException(
                DomainErrorCode.NOT_FOUND,
                "Event not found for identifier '" + normalized + "'"
        ));
    }

    private String resolveMonthFilter(String month, String eventMonth) {
        String normMonth = normalize(month);
        String normEventMonth = normalize(eventMonth);
        if (normMonth != null && normEventMonth != null && !normMonth.equalsIgnoreCase(normEventMonth)) {
            throw new DomainException(
                    DomainErrorCode.VALIDATION_ERROR,
                    "Conflicting 'month' and 'eventMonth' query parameters"
            );
        }
        return normMonth != null ? normMonth : normEventMonth;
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
            return Sort.by(Sort.Direction.ASC, "eventDate");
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
