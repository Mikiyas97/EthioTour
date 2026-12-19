package com.ethiotour.backend.dto.request;

import com.ethiotour.backend.domain.enums.ContentType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record AddTripItemRequest(
        @NotNull(message = "Content type is required")
        ContentType contentType,

        @NotNull(message = "Item ID is required")
        UUID itemId,

        @Min(1)
        Integer dayNumber
) {
}
