package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.enums.ItineraryStatus;
import com.ethiotour.backend.domain.enums.PreferredCurrency;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.Itinerary;
import com.ethiotour.backend.domain.model.ItineraryDay;
import com.ethiotour.backend.repository.ItineraryDayRepository;
import com.ethiotour.backend.repository.ItineraryRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * Coordinates visitor-owned travel itinerary CRUD use cases with strict ownership enforcement.
 */
@Service
public class ItineraryService {

    public static final int MAX_PAGE_SIZE = 50;

    private final ItineraryRepository itineraryRepository;
    private final ItineraryDayRepository itineraryDayRepository;

    public ItineraryService(
            ItineraryRepository itineraryRepository,
            ItineraryDayRepository itineraryDayRepository
    ) {
        this.itineraryRepository = itineraryRepository;
        this.itineraryDayRepository = itineraryDayRepository;
    }

    @Transactional
    public Itinerary createItinerary(
            UUID ownerUserId,
            String title,
            String description,
            LocalDate startDate,
            LocalDate endDate,
            PreferredCurrency preferredCurrency
    ) {
        Itinerary itinerary = Itinerary.create(ownerUserId, title, description, startDate, endDate, preferredCurrency);
        return itineraryRepository.save(itinerary);
    }

    @Transactional(readOnly = true)
    public Page<Itinerary> listItineraries(UUID ownerUserId, int page, int size) {
        if (page < 0) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Page index must be 0 or greater");
        }
        if (size < 1 || size > MAX_PAGE_SIZE) {
            throw new DomainException(
                    DomainErrorCode.VALIDATION_ERROR,
                    "Page size must be between 1 and " + MAX_PAGE_SIZE
            );
        }
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Order.desc("createdAt"), Sort.Order.asc("id")));
        return itineraryRepository.findByUserId(ownerUserId, pageable);
    }

    @Transactional(readOnly = true)
    public Itinerary getOwnedItinerary(UUID ownerUserId, UUID itineraryId) {
        Itinerary itinerary = itineraryRepository.findById(itineraryId)
                .orElseThrow(() -> new DomainException(DomainErrorCode.NOT_FOUND, "Itinerary not found: " + itineraryId));
        if (!itinerary.isOwnedBy(ownerUserId)) {
            throw new DomainException(DomainErrorCode.FORBIDDEN, "You do not have permission to access this itinerary");
        }
        return itinerary;
    }

    @Transactional
    public Itinerary updateItinerary(
            UUID ownerUserId,
            UUID itineraryId,
            String title,
            String description,
            LocalDate startDate,
            LocalDate endDate,
            PreferredCurrency preferredCurrency,
            ItineraryStatus status
    ) {
        Itinerary itinerary = getOwnedItinerary(ownerUserId, itineraryId);
        itinerary.updateDetails(title, description, startDate, endDate, preferredCurrency, status);

        List<ItineraryDay> existingDays = itineraryDayRepository.findByItineraryId(itinerary.getId());
        for (ItineraryDay day : existingDays) {
            if (!itinerary.containsDate(day.getDayDate()) || day.getDayNumber() > itinerary.totalDays()) {
                throw new DomainException(
                        DomainErrorCode.BUSINESS_RULE_VIOLATION,
                        "Updated dates conflict with existing scheduled day " + day.getDayNumber()
                                + " (" + day.getDayDate() + ")"
                );
            }
        }

        return itineraryRepository.save(itinerary);
    }

    @Transactional
    public void deleteItinerary(UUID ownerUserId, UUID itineraryId) {
        Itinerary itinerary = getOwnedItinerary(ownerUserId, itineraryId);
        itineraryRepository.deleteById(itinerary.getId());
    }
}
