package com.ethiotour.backend.dto.request;

import com.ethiotour.backend.domain.enums.PreferredCurrency;
import com.ethiotour.backend.domain.enums.TravelStyle;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

/**
 * Request payload for updating visitor currency, travel style, and interest tags.
 */
public record UpdatePreferencesRequest(
        @NotNull(message = "Preferred currency is required")
        PreferredCurrency preferredCurrency,

        TravelStyle travelStyle,

        @Size(max = 15, message = "At most 15 travel interests are allowed")
        List<@NotBlank(message = "Interest tag must not be blank") @Size(max = 40, message = "Interest tag must not exceed 40 characters") String> travelInterests
) {
}
