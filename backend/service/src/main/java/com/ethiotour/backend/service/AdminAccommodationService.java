package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.Accommodation;
import com.ethiotour.backend.domain.valueobject.HotelRoom;
import com.ethiotour.backend.domain.valueobject.PackagePricingCalculator;
import com.ethiotour.backend.service.repository.AccommodationRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/**
 * Coordinates administrator CRUD operations for accommodations and room options.
 */
@Service
public class AdminAccommodationService {

    private static final Map<String, String> ALLOWED_SORT_FIELDS = Map.of(
            "name", "name",
            "region", "region",
            "category", "category",
            "accommodationType", "accommodationType",
            "priceTier", "priceTier",
            "nightlyRateUsd", "nightlyRateUsd",
            "createdAt", "createdAt",
            "updatedAt", "updatedAt"
    );

    private final AccommodationRepository accommodationRepository;

    public AdminAccommodationService(AccommodationRepository accommodationRepository) {
        this.accommodationRepository = accommodationRepository;
    }

    @Transactional(readOnly = true)
    public Page<Accommodation> listAccommodations(
            String query,
            String region,
            String type,
            String priceTier,
            int page,
            int size,
            String sort
    ) {
        Pageable pageable = CatalogQuerySupport.buildPageable(page, size, sort, ALLOWED_SORT_FIELDS, "name");
        return accommodationRepository.findAll(
                normalizeOptional(query),
                normalizeOptional(region),
                normalizeOptional(type),
                normalizeOptional(priceTier),
                false,
                pageable
        );
    }

    @Transactional(readOnly = true)
    public Accommodation getById(UUID id) {
        return accommodationRepository.findById(id)
                .orElseThrow(() -> new DomainException(DomainErrorCode.NOT_FOUND, "Accommodation not found: " + id));
    }

    @Transactional
    public Accommodation create(
            String slug,
            String name,
            String region,
            String category,
            String accommodationType,
            String priceTier,
            BigDecimal nightlyRateUsd,
            String summary,
            String description,
            String imageUrl,
            List<UUID> destinationIds,
            String priceRangeDisplay,
            BigDecimal minPriceEtb,
            BigDecimal maxPriceEtb,
            BigDecimal rating,
            List<String> amenities,
            List<String> gallery,
            List<HotelRoom> rooms,
            boolean featured,
            boolean published
    ) {
        String normalizedSlug = normalizeRequired(slug, "Slug").toLowerCase(Locale.ROOT);
        if (accommodationRepository.existsBySlug(normalizedSlug)) {
            throw new DomainException(DomainErrorCode.CONFLICT, "Accommodation slug already exists: " + normalizedSlug);
        }

        List<HotelRoom> normalizedRooms = normalizeRooms(rooms);
        BigDecimal computedMin = computeMinEtb(normalizedRooms, minPriceEtb, nightlyRateUsd);
        BigDecimal computedMax = computeMaxEtb(normalizedRooms, maxPriceEtb, computedMin);
        BigDecimal effectiveUsd = nightlyRateUsd != null
                ? nightlyRateUsd.setScale(2, RoundingMode.HALF_UP)
                : computedMin.divide(PackagePricingCalculator.DEFAULT_USD_TO_ETB_RATE, 2, RoundingMode.HALF_UP);

        Instant now = Instant.now();
        Accommodation created = new Accommodation(
                UUID.randomUUID(),
                normalizedSlug,
                normalizeRequired(name, "Name"),
                normalizeRequired(region, "Region"),
                normalizeRequired(category, "Category"),
                normalizeRequired(accommodationType, "Accommodation type"),
                normalizeRequired(priceTier, "Price tier"),
                effectiveUsd,
                normalizeRequired(summary, "Summary"),
                normalizeRequired(description, "Description"),
                normalizeOptional(imageUrl),
                destinationIds,
                normalizeOptional(priceRangeDisplay) != null ? priceRangeDisplay.trim() : computedMin.intValue() + " birr",
                computedMin,
                computedMax,
                rating != null ? rating : new BigDecimal("4.5"),
                amenities,
                gallery,
                normalizedRooms,
                featured,
                published,
                now,
                now
        );
        return accommodationRepository.save(created);
    }

    @Transactional
    public Accommodation update(
            UUID id,
            String slug,
            String name,
            String region,
            String category,
            String accommodationType,
            String priceTier,
            BigDecimal nightlyRateUsd,
            String summary,
            String description,
            String imageUrl,
            List<UUID> destinationIds,
            String priceRangeDisplay,
            BigDecimal minPriceEtb,
            BigDecimal maxPriceEtb,
            BigDecimal rating,
            List<String> amenities,
            List<String> gallery,
            List<HotelRoom> rooms,
            boolean featured,
            boolean published
    ) {
        Accommodation existing = getById(id);
        String normalizedSlug = normalizeRequired(slug, "Slug").toLowerCase(Locale.ROOT);
        if (!existing.slug().equalsIgnoreCase(normalizedSlug) && accommodationRepository.existsBySlug(normalizedSlug)) {
            throw new DomainException(DomainErrorCode.CONFLICT, "Accommodation slug already exists: " + normalizedSlug);
        }

        List<HotelRoom> normalizedRooms = normalizeRooms(rooms);
        BigDecimal computedMin = computeMinEtb(normalizedRooms, minPriceEtb, nightlyRateUsd);
        BigDecimal computedMax = computeMaxEtb(normalizedRooms, maxPriceEtb, computedMin);
        BigDecimal effectiveUsd = nightlyRateUsd != null
                ? nightlyRateUsd.setScale(2, RoundingMode.HALF_UP)
                : computedMin.divide(PackagePricingCalculator.DEFAULT_USD_TO_ETB_RATE, 2, RoundingMode.HALF_UP);

        Accommodation updated = new Accommodation(
                existing.id(),
                normalizedSlug,
                normalizeRequired(name, "Name"),
                normalizeRequired(region, "Region"),
                normalizeRequired(category, "Category"),
                normalizeRequired(accommodationType, "Accommodation type"),
                normalizeRequired(priceTier, "Price tier"),
                effectiveUsd,
                normalizeRequired(summary, "Summary"),
                normalizeRequired(description, "Description"),
                normalizeOptional(imageUrl),
                destinationIds,
                normalizeOptional(priceRangeDisplay) != null ? priceRangeDisplay.trim() : computedMin.intValue() + " birr",
                computedMin,
                computedMax,
                rating != null ? rating : existing.rating(),
                amenities,
                gallery,
                normalizedRooms,
                featured,
                published,
                existing.createdAt(),
                Instant.now()
        );
        return accommodationRepository.save(updated);
    }

    @Transactional
    public Accommodation updatePublishStatus(UUID id, boolean published) {
        Accommodation existing = getById(id);
        Accommodation updated = new Accommodation(
                existing.id(), existing.slug(), existing.name(), existing.region(), existing.category(),
                existing.accommodationType(), existing.priceTier(), existing.nightlyRateUsd(),
                existing.summary(), existing.description(), existing.imageUrl(), existing.destinationIds(),
                existing.priceRangeDisplay(), existing.minPriceEtb(), existing.maxPriceEtb(), existing.rating(),
                existing.amenities(), existing.gallery(), existing.rooms(), existing.featured(), published,
                existing.createdAt(), Instant.now()
        );
        return accommodationRepository.save(updated);
    }

    @Transactional
    public void delete(UUID id) {
        getById(id);
        accommodationRepository.deleteById(id);
    }

    private List<HotelRoom> normalizeRooms(List<HotelRoom> rooms) {
        if (rooms == null || rooms.isEmpty()) {
            return List.of();
        }
        return rooms.stream()
                .map(room -> new HotelRoom(
                        room.id() != null ? room.id() : UUID.randomUUID(),
                        normalizeRequired(room.name(), "Room name"),
                        Math.max(1, room.capacity()),
                        room.pricePerNightEtb() != null ? room.pricePerNightEtb() : BigDecimal.ZERO,
                        Math.max(0, room.availableCount())
                ))
                .toList();
    }

    private BigDecimal computeMinEtb(List<HotelRoom> rooms, BigDecimal explicitMin, BigDecimal fallbackUsd) {
        if (!rooms.isEmpty()) {
            return rooms.stream().map(HotelRoom::pricePerNightEtb).min(BigDecimal::compareTo).orElse(BigDecimal.ZERO);
        }
        if (explicitMin != null && explicitMin.compareTo(BigDecimal.ZERO) > 0) {
            return explicitMin;
        }
        return fallbackUsd != null
                ? fallbackUsd.multiply(PackagePricingCalculator.DEFAULT_USD_TO_ETB_RATE).setScale(2, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;
    }

    private BigDecimal computeMaxEtb(List<HotelRoom> rooms, BigDecimal explicitMax, BigDecimal minEtb) {
        if (!rooms.isEmpty()) {
            return rooms.stream().map(HotelRoom::pricePerNightEtb).max(BigDecimal::compareTo).orElse(minEtb);
        }
        return (explicitMax != null && explicitMax.compareTo(minEtb) >= 0) ? explicitMax : minEtb;
    }

    private String normalizeRequired(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, fieldName + " must not be blank");
        }
        return value.trim();
    }

    private String normalizeOptional(String value) {
        return (value == null || value.isBlank()) ? null : value.trim();
    }
}
