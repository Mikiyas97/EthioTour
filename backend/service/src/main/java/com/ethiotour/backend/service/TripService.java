package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.Trip;
import com.ethiotour.backend.domain.model.TripItem;
import com.ethiotour.backend.domain.valueobject.CatalogItemSummary;
import com.ethiotour.backend.domain.valueobject.CatalogItemSummary.CatalogKey;
import com.ethiotour.backend.service.repository.FavoriteCatalogRepository;
import com.ethiotour.backend.service.repository.TripRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/**
 * Coordinates visitor trip itinerary creation, updates, and catalog stop management.
 */
@Service
public class TripService {

    private final TripRepository tripRepository;
    private final FavoriteCatalogRepository catalogRepository;

    public TripService(TripRepository tripRepository, FavoriteCatalogRepository catalogRepository) {
        this.tripRepository = tripRepository;
        this.catalogRepository = catalogRepository;
    }

    @Transactional(readOnly = true)
    public List<TripView> listUserTrips(UUID userId) {
        List<Trip> trips = tripRepository.findByUserId(userId);
        return enrichTrips(trips);
    }

    @Transactional(readOnly = true)
    public TripView getUserTrip(UUID userId, UUID tripId) {
        Trip trip = loadOwnedTrip(userId, tripId);
        return enrichTrips(List.of(trip)).getFirst();
    }

    @Transactional
    public TripView createTrip(UUID userId, String title, LocalDate startDate, LocalDate endDate, String notes) {
        Trip created = Trip.create(userId, title, startDate, endDate, notes);
        Trip saved = tripRepository.save(created);
        return new TripView(saved, Map.of());
    }

    @Transactional
    public TripView updateTrip(UUID userId, UUID tripId, String title, LocalDate startDate, LocalDate endDate, String notes) {
        Trip trip = loadOwnedTrip(userId, tripId);
        trip.updateDetails(title, startDate, endDate, notes);
        Trip saved = tripRepository.save(trip);
        return enrichTrips(List.of(saved)).getFirst();
    }

    @Transactional
    public void deleteTrip(UUID userId, UUID tripId) {
        loadOwnedTrip(userId, tripId);
        tripRepository.deleteById(tripId);
    }

    @Transactional
    public TripView addItem(UUID userId, UUID tripId, ContentType contentType, UUID itemId, int dayNumber) {
        Trip trip = loadOwnedTrip(userId, tripId);
        catalogRepository.findSummary(contentType, itemId)
                .orElseThrow(() -> new DomainException(
                        DomainErrorCode.NOT_FOUND,
                        contentType.name() + " not found: " + itemId
                ));
        trip.addItem(contentType, itemId, Math.max(1, dayNumber));
        Trip saved = tripRepository.save(trip);
        return enrichTrips(List.of(saved)).getFirst();
    }

    @Transactional
    public TripView removeItem(UUID userId, UUID tripId, UUID tripItemId) {
        Trip trip = loadOwnedTrip(userId, tripId);
        trip.removeItem(tripItemId);
        Trip saved = tripRepository.save(trip);
        return enrichTrips(List.of(saved)).getFirst();
    }

    private Trip loadOwnedTrip(UUID userId, UUID tripId) {
        Trip trip = tripRepository.findById(tripId)
                .orElseThrow(() -> new DomainException(DomainErrorCode.NOT_FOUND, "Trip not found: " + tripId));
        if (!trip.getUserId().equals(userId)) {
            throw new DomainException(DomainErrorCode.FORBIDDEN, "You do not have permission to access this trip");
        }
        return trip;
    }

    private List<TripView> enrichTrips(List<Trip> trips) {
        Set<UUID> destIds = new HashSet<>();
        Set<UUID> expIds = new HashSet<>();
        Set<UUID> tourIds = new HashSet<>();
        Set<UUID> hotelIds = new HashSet<>();

        for (Trip trip : trips) {
            for (TripItem item : trip.getItems()) {
                switch (item.getContentType()) {
                    case DESTINATION -> destIds.add(item.getItemId());
                    case EXPERIENCE -> expIds.add(item.getItemId());
                    case TOUR_PACKAGE -> tourIds.add(item.getItemId());
                    case ACCOMMODATION -> hotelIds.add(item.getItemId());
                    default -> { }
                }
            }
        }

        Map<CatalogKey, CatalogItemSummary> summaries = catalogRepository.findSummariesBatch(
                destIds, expIds, tourIds, hotelIds
        );
        return trips.stream().map(trip -> new TripView(trip, summaries)).toList();
    }

    public record TripView(Trip trip, Map<CatalogKey, CatalogItemSummary> itemSummaries) {
    }
}
