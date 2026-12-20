package com.ethiotour.backend.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.UUID;

public record CreateTourBookingRequest(
        @NotNull(message = "Tour package ID is required")
        UUID tourPackageId,

        @NotNull(message = "Travel date is required")
        LocalDate travelDate,

        @Min(value = 1, message = "Travelers must be at least 1")
        @Max(value = 50, message = "Travelers must not exceed 50")
        int travelers,

        String contactName,
        String contactEmail,
        String contactPhone,
        String notes
) {
}
