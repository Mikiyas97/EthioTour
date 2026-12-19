package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.enums.PreferredCurrency;
import com.ethiotour.backend.service.TourPackageService.PackageEstimateView;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Deterministic price estimate breakdown for a tour package.
 */
public record PackageEstimateResponse(
        UUID packageId,
        String packageSlug,
        String packageName,
        int durationDays,
        int travelers,
        PreferredCurrency currency,
        BigDecimal exchangeRate,
        BigDecimal basePriceUsd,
        BigDecimal basePrice,
        BigDecimal perTravelerSubtotal,
        BigDecimal estimatedTotal
) {

    public static PackageEstimateResponse fromView(PackageEstimateView view) {
        var tourPackage = view.tourPackage();
        var estimate = view.estimate();
        return new PackageEstimateResponse(
                tourPackage.id(),
                tourPackage.slug(),
                tourPackage.name(),
                tourPackage.durationDays(),
                estimate.travelers(),
                estimate.currency(),
                estimate.exchangeRate(),
                estimate.basePriceUsd(),
                estimate.basePrice(),
                estimate.perTravelerSubtotal(),
                estimate.estimatedTotal()
        );
    }
}
