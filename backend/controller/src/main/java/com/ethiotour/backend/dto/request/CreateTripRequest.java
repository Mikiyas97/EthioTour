package com.ethiotour.backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record CreateTripRequest(
        @NotBlank(message = "Trip title is required")
        @Size(max = 200)
        String title,
        LocalDate startDate,
        LocalDate endDate,
        String notes
) {
}
