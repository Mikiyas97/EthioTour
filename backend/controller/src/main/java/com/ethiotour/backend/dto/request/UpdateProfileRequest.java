package com.ethiotour.backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Request payload for updating visitor personal profile details.
 */
public record UpdateProfileRequest(
        @NotBlank(message = "Display name is required")
        @Size(min = 2, max = 150, message = "Display name must be between 2 and 150 characters")
        String displayName,

        @Size(max = 40, message = "Phone must not exceed 40 characters")
        String phone,

        @Size(max = 100, message = "Country must not exceed 100 characters")
        String country,

        @Size(max = 500, message = "Bio must not exceed 500 characters")
        String bio
) {
}
