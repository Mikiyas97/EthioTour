package com.ethiotour.backend.repository.entity;

import com.ethiotour.backend.domain.model.TourPackage;
import com.ethiotour.backend.domain.valueobject.PackagePricingCalculator;
import com.ethiotour.backend.domain.valueobject.TourItineraryDay;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "tour_packages")
public class TourPackageEntity extends BaseCatalogEntity {

    @Column(name = "duration_days", nullable = false)
    private int durationDays;

    @Column(name = "base_price_usd", nullable = false, precision = 12, scale = 2)
    private BigDecimal basePriceUsd;

    @Column(columnDefinition = "TEXT")
    private String highlights;

    @Column(name = "duration_label", length = 100)
    private String durationLabel;

    @Column(name = "price_per_person_etb", precision = 12, scale = 2)
    private BigDecimal pricePerPersonEtb;

    @Column(length = 60)
    private String difficulty;

    @Column(name = "destination_ids", columnDefinition = "TEXT")
    private String destinationIds;

    @Column(columnDefinition = "TEXT")
    private String inclusions;

    @Column(columnDefinition = "TEXT")
    private String exclusions;

    @Column(nullable = false)
    private boolean featured;

    @Column(nullable = false)
    private boolean published = true;

    @OneToMany(mappedBy = "tourPackage", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @OrderBy("dayNumber ASC")
    private List<TourItineraryDayEntity> itineraryDays = new ArrayList<>();

    protected TourPackageEntity() {
    }

    public static TourPackageEntity fromDomain(TourPackage pkg) {
        TourPackageEntity entity = new TourPackageEntity();
        entity.id = pkg.id();
        entity.slug = pkg.slug();
        entity.name = pkg.name();
        entity.region = pkg.region();
        entity.category = pkg.category();
        entity.durationDays = pkg.durationDays();
        entity.basePriceUsd = pkg.basePriceUsd();
        entity.summary = pkg.summary();
        entity.description = pkg.description();
        entity.highlights = pkg.highlights();
        entity.imageUrl = pkg.imageUrl();
        entity.durationLabel = pkg.durationLabel();
        entity.pricePerPersonEtb = pkg.pricePerPersonEtb();
        entity.difficulty = pkg.difficulty();
        entity.destinationIds = EntityCodec.joinUuids(pkg.destinationIds());
        entity.inclusions = EntityCodec.joinPipe(pkg.inclusions());
        entity.exclusions = EntityCodec.joinPipe(pkg.exclusions());
        entity.featured = pkg.featured();
        entity.published = pkg.published();
        entity.createdAt = pkg.createdAt();
        entity.updatedAt = pkg.updatedAt();
        entity.itineraryDays.clear();
        for (TourItineraryDay day : pkg.itinerary()) {
            entity.itineraryDays.add(new TourItineraryDayEntity(
                    UUID.randomUUID(),
                    entity,
                    day.day(),
                    day.title(),
                    day.destinationId(),
                    day.description()
            ));
        }
        return entity;
    }

    public TourPackage toDomain() {
        BigDecimal effectiveEtb = (pricePerPersonEtb != null && pricePerPersonEtb.compareTo(BigDecimal.ZERO) > 0)
                ? pricePerPersonEtb
                : (basePriceUsd != null
                        ? basePriceUsd.multiply(PackagePricingCalculator.DEFAULT_USD_TO_ETB_RATE)
                        : BigDecimal.ZERO);
        List<TourItineraryDay> days = itineraryDays.stream()
                .map(d -> new TourItineraryDay(d.getDayNumber(), d.getTitle(), d.getDestinationId(), d.getDescription()))
                .toList();
        return new TourPackage(
                id,
                slug,
                name,
                region,
                category,
                durationDays,
                basePriceUsd,
                summary,
                description,
                highlights,
                imageUrl,
                durationLabel != null ? durationLabel : durationDays + " Days",
                effectiveEtb,
                difficulty != null ? difficulty : "Moderate",
                EntityCodec.splitUuids(destinationIds),
                EntityCodec.splitPipe(inclusions),
                EntityCodec.splitPipe(exclusions),
                days,
                featured,
                published,
                createdAt,
                updatedAt
        );
    }
}
