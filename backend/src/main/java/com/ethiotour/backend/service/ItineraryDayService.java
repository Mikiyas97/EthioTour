package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.Itinerary;
import com.ethiotour.backend.domain.model.ItineraryDay;
import com.ethiotour.backend.repository.ItineraryDayRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * Coordinates itinerary day management with strict ownership, date-range, and uniqueness validation.
 */
@Service
public class ItineraryDayService {

    private final ItineraryService itineraryService;
    private final ItineraryDayRepository itineraryDayRepository;

    public ItineraryDayService(
            ItineraryService itineraryService,
            ItineraryDayRepository itineraryDayRepository
    ) {
        this.itineraryService = itineraryService;
        this.itineraryDayRepository = itineraryDayRepository;
    }

    @Transactional
    public ItineraryDay addDay(
            UUID ownerUserId,
            UUID itineraryId,
            int dayNumber,
            LocalDate dayDate,
            String title,
            String location,
            String notes,
            UUID destinationId
    ) {
        Itinerary itinerary = itineraryService.getOwnedItinerary(ownerUserId, itineraryId);
        ensureDestinationExists(destinationId);

        ItineraryDay day = ItineraryDay.create(itinerary, dayNumber, dayDate, title, location, notes, destinationId);

        if (itineraryDayRepository.existsByItineraryIdAndDayNumber(itineraryId, dayNumber)) {
            throw new DomainException(
                    DomainErrorCode.CONFLICT,
                    "Day number " + dayNumber + " already exists in this itinerary"
            );
        }
        if (itineraryDayRepository.existsByItineraryIdAndDayDate(itineraryId, dayDate)) {
            throw new DomainException(
                    DomainErrorCode.CONFLICT,
                    "Date " + dayDate + " is already scheduled in this itinerary"
            );
        }

        return itineraryDayRepository.save(day);
    }

    @Transactional(readOnly = true)
    public List<ItineraryDay> listDays(UUID ownerUserId, UUID itineraryId) {
        itineraryService.getOwnedItinerary(ownerUserId, itineraryId);
        return itineraryDayRepository.findByItineraryId(itineraryId);
    }

    @Transactional(readOnly = true)
    public ItineraryDay getDay(UUID ownerUserId, UUID itineraryId, UUID dayId) {
        itineraryService.getOwnedItinerary(ownerUserId, itineraryId);
        return loadDay(itineraryId, dayId);
    }

    @Transactional
    public ItineraryDay updateDay(
            UUID ownerUserId,
            UUID itineraryId,
            UUID dayId,
            int dayNumber,
            LocalDate dayDate,
            String title,
            String location,
            String notes,
            UUID destinationId
    ) {
        Itinerary itinerary = itineraryService.getOwnedItinerary(ownerUserId, itineraryId);
        ItineraryDay existing = loadDay(itineraryId, dayId);
        ensureDestinationExists(destinationId);

        existing.updateDetails(itinerary, dayNumber, dayDate, title, location, notes, destinationId);

        if (itineraryDayRepository.existsByItineraryIdAndDayNumberAndIdNot(itineraryId, dayNumber, dayId)) {
            throw new DomainException(
                    DomainErrorCode.CONFLICT,
                    "Day number " + dayNumber + " already exists in this itinerary"
            );
        }
        if (itineraryDayRepository.existsByItineraryIdAndDayDateAndIdNot(itineraryId, dayDate, dayId)) {
            throw new DomainException(
                    DomainErrorCode.CONFLICT,
                    "Date " + dayDate + " is already scheduled in this itinerary"
            );
        }

        return itineraryDayRepository.save(existing);
    }

    @Transactional
    public void deleteDay(UUID ownerUserId, UUID itineraryId, UUID dayId) {
        itineraryService.getOwnedItinerary(ownerUserId, itineraryId);
        ItineraryDay existing = loadDay(itineraryId, dayId);
        itineraryDayRepository.deleteById(existing.getId());
    }

    private ItineraryDay loadDay(UUID itineraryId, UUID dayId) {
        return itineraryDayRepository.findByIdAndItineraryId(dayId, itineraryId)
                .orElseThrow(() -> new DomainException(
                        DomainErrorCode.NOT_FOUND,
                        "Itinerary day not found: " + dayId
                ));
    }

    private void ensureDestinationExists(UUID destinationId) {
        if (destinationId != null && !itineraryDayRepository.destinationExists(destinationId)) {
            throw new DomainException(
                    DomainErrorCode.NOT_FOUND,
                    "Referenced destination not found: " + destinationId
            );
        }
    }
}
