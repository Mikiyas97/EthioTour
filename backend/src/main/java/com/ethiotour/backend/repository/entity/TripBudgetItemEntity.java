package com.ethiotour.backend.repository.entity;

import com.ethiotour.backend.domain.enums.BudgetCategory;
import com.ethiotour.backend.domain.enums.PreferredCurrency;
import com.ethiotour.backend.domain.model.TripBudgetItem;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

/**
 * JPA entity mapping the {@code trip_budget_items} table.
 */
@Entity
@Table(name = "trip_budget_items")
public class TripBudgetItemEntity {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(name = "budget_id", nullable = false, updatable = false)
    private UUID budgetId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private BudgetCategory category;

    @Column(nullable = false, length = 250)
    private String description;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private PreferredCurrency currency;

    @Column(name = "incurred_date")
    private LocalDate incurredDate;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected TripBudgetItemEntity() {
    }

    public static TripBudgetItemEntity fromDomain(TripBudgetItem item) {
        TripBudgetItemEntity entity = new TripBudgetItemEntity();
        entity.id = item.getId();
        entity.budgetId = item.getBudgetId();
        entity.category = item.getCategory();
        entity.description = item.getDescription();
        entity.amount = item.getAmount();
        entity.currency = item.getCurrency();
        entity.incurredDate = item.getIncurredDate();
        entity.createdAt = item.getCreatedAt();
        entity.updatedAt = item.getUpdatedAt();
        return entity;
    }

    public TripBudgetItem toDomain() {
        return new TripBudgetItem(
                id,
                budgetId,
                category,
                description,
                amount,
                currency,
                incurredDate,
                createdAt,
                updatedAt
        );
    }
}
