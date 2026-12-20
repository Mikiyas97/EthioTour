package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.BudgetCategory;
import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.enums.PreferredCurrency;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.Itinerary;
import com.ethiotour.backend.domain.model.TripBudget;
import com.ethiotour.backend.domain.model.TripBudgetItem;
import com.ethiotour.backend.repository.TripBudgetItemRepository;
import com.ethiotour.backend.repository.TripBudgetRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Coordinates transactional trip budget and expense item management with strict ownership enforcement.
 */
@Service
public class TripBudgetService {

    private final ItineraryService itineraryService;
    private final TripBudgetRepository tripBudgetRepository;
    private final TripBudgetItemRepository tripBudgetItemRepository;

    public TripBudgetService(
            ItineraryService itineraryService,
            TripBudgetRepository tripBudgetRepository,
            TripBudgetItemRepository tripBudgetItemRepository
    ) {
        this.itineraryService = itineraryService;
        this.tripBudgetRepository = tripBudgetRepository;
        this.tripBudgetItemRepository = tripBudgetItemRepository;
    }

    @Transactional
    public BudgetSummaryView upsertBudget(
            UUID ownerUserId,
            UUID itineraryId,
            PreferredCurrency currency,
            BigDecimal totalBudget,
            String notes
    ) {
        Itinerary itinerary = itineraryService.getOwnedItinerary(ownerUserId, itineraryId);
        PreferredCurrency resolvedCurrency = currency != null ? currency : itinerary.getPreferredCurrency();

        TripBudget existing = tripBudgetRepository.findByItineraryId(itineraryId).orElse(null);
        TripBudget saved;
        if (existing == null) {
            saved = tripBudgetRepository.save(TripBudget.create(
                    itinerary.getId(),
                    ownerUserId,
                    resolvedCurrency,
                    totalBudget,
                    notes
            ));
        } else {
            if (existing.getCurrency() != resolvedCurrency) {
                List<TripBudgetItem> existingItems = tripBudgetItemRepository.findByBudgetId(existing.getId());
                if (!existingItems.isEmpty()) {
                    throw new DomainException(
                            DomainErrorCode.BUSINESS_RULE_VIOLATION,
                            "Cannot change budget currency while budget items exist (currency conversion is not configured)"
                    );
                }
            }
            existing.update(resolvedCurrency, totalBudget, notes);
            saved = tripBudgetRepository.save(existing);
        }

        return buildSummary(saved);
    }

    @Transactional(readOnly = true)
    public BudgetSummaryView getBudget(UUID ownerUserId, UUID itineraryId) {
        itineraryService.getOwnedItinerary(ownerUserId, itineraryId);
        TripBudget budget = loadBudget(itineraryId);
        return buildSummary(budget);
    }

    @Transactional
    public void deleteBudget(UUID ownerUserId, UUID itineraryId) {
        itineraryService.getOwnedItinerary(ownerUserId, itineraryId);
        TripBudget budget = loadBudget(itineraryId);
        tripBudgetRepository.deleteById(budget.getId());
    }

    @Transactional
    public BudgetSummaryView addItem(
            UUID ownerUserId,
            UUID itineraryId,
            BudgetCategory category,
            String description,
            BigDecimal amount,
            PreferredCurrency currency,
            LocalDate incurredDate
    ) {
        itineraryService.getOwnedItinerary(ownerUserId, itineraryId);
        TripBudget budget = loadBudget(itineraryId);

        TripBudgetItem item = TripBudgetItem.create(budget, category, description, amount, currency, incurredDate);
        tripBudgetItemRepository.save(item);
        return buildSummary(budget);
    }

    @Transactional
    public BudgetSummaryView updateItem(
            UUID ownerUserId,
            UUID itineraryId,
            UUID itemId,
            BudgetCategory category,
            String description,
            BigDecimal amount,
            PreferredCurrency currency,
            LocalDate incurredDate
    ) {
        itineraryService.getOwnedItinerary(ownerUserId, itineraryId);
        TripBudget budget = loadBudget(itineraryId);
        TripBudgetItem item = loadItem(budget.getId(), itemId);

        item.update(budget, category, description, amount, currency, incurredDate);
        tripBudgetItemRepository.save(item);
        return buildSummary(budget);
    }

    @Transactional
    public BudgetSummaryView deleteItem(UUID ownerUserId, UUID itineraryId, UUID itemId) {
        itineraryService.getOwnedItinerary(ownerUserId, itineraryId);
        TripBudget budget = loadBudget(itineraryId);
        TripBudgetItem item = loadItem(budget.getId(), itemId);

        tripBudgetItemRepository.deleteById(item.getId());
        return buildSummary(budget);
    }

    private TripBudget loadBudget(UUID itineraryId) {
        return tripBudgetRepository.findByItineraryId(itineraryId)
                .orElseThrow(() -> new DomainException(
                        DomainErrorCode.NOT_FOUND,
                        "Trip budget not found for itinerary: " + itineraryId
                ));
    }

    private TripBudgetItem loadItem(UUID budgetId, UUID itemId) {
        return tripBudgetItemRepository.findByIdAndBudgetId(itemId, budgetId)
                .orElseThrow(() -> new DomainException(
                        DomainErrorCode.NOT_FOUND,
                        "Trip budget item not found: " + itemId
                ));
    }

    private BudgetSummaryView buildSummary(TripBudget budget) {
        List<TripBudgetItem> items = tripBudgetItemRepository.findByBudgetId(budget.getId());
        BigDecimal allocated = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        Map<BudgetCategory, BigDecimal> totalsByCategory = new EnumMap<>(BudgetCategory.class);

        for (TripBudgetItem item : items) {
            allocated = allocated.add(item.getAmount());
            totalsByCategory.merge(item.getCategory(), item.getAmount(), BigDecimal::add);
        }

        allocated = allocated.setScale(2, RoundingMode.HALF_UP);
        BigDecimal remaining = budget.getTotalBudget().subtract(allocated).setScale(2, RoundingMode.HALF_UP);
        boolean overBudget = remaining.compareTo(BigDecimal.ZERO) < 0;

        return new BudgetSummaryView(budget, items, allocated, remaining, overBudget, Map.copyOf(totalsByCategory));
    }

    public record BudgetSummaryView(
            TripBudget budget,
            List<TripBudgetItem> items,
            BigDecimal allocatedAmount,
            BigDecimal remainingAmount,
            boolean overBudget,
            Map<BudgetCategory, BigDecimal> totalsByCategory
    ) {
    }
}
