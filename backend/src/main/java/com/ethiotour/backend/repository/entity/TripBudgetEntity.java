package com.ethiotour.backend.repository.entity;

import com.ethiotour.backend.domain.enums.PreferredCurrency;
import com.ethiotour.backend.domain.model.TripBudget;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

/**
 * JPA entity mapping the {@code trip_budgets} table.
 */
@Entity
@Table(name = "trip_budgets")
public class TripBudgetEntity {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(name = "itinerary_id", nullable = false, unique = true, updatable = false)
    private UUID itineraryId;

    @Column(name = "user_id", nullable = false, updatable = false)
    private UUID userId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private PreferredCurrency currency;

    @Column(name = "total_budget", nullable = false, precision = 12, scale = 2)
    private BigDecimal totalBudget;

    @Column(length = 1000)
    private String notes;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected TripBudgetEntity() {
    }

    public static TripBudgetEntity fromDomain(TripBudget budget) {
        TripBudgetEntity entity = new TripBudgetEntity();
        entity.id = budget.getId();
        entity.itineraryId = budget.getItineraryId();
        entity.userId = budget.getUserId();
        entity.currency = budget.getCurrency();
        entity.totalBudget = budget.getTotalBudget();
        entity.notes = budget.getNotes();
        entity.createdAt = budget.getCreatedAt();
        entity.updatedAt = budget.getUpdatedAt();
        return entity;
    }

    public TripBudget toDomain() {
        return new TripBudget(id, itineraryId, userId, currency, totalBudget, notes, createdAt, updatedAt);
    }
}
