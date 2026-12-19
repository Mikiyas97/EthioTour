package com.ethiotour.backend.dto.request;

import com.ethiotour.backend.domain.enums.ContentType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

/**
 * Request payload for saving a destination or experience to visitor favorites.
 */
public record CreateFavoriteRequest(
        @NotNull(message = "Content type is required")
        ContentType contentType,

        @NotNull(message = "Content ID is required")
        UUID contentId,

        @Size(max = 2000, message = "Metadata snapshot must not exceed 2000 characters")
        String metadataSnapshot,

        @Size(max = 1000, message = "Notes must not exceed 1000 characters")
        String notes
) {
}
