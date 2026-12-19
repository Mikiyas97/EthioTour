package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.enums.AccountStatus;
import com.ethiotour.backend.domain.enums.PreferredCurrency;
import com.ethiotour.backend.domain.enums.Role;
import com.ethiotour.backend.domain.enums.TravelStyle;
import com.ethiotour.backend.service.VisitorProfileService.ProfileView;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * Non-sensitive visitor profile view combined with user account summary.
 */
public record VisitorProfileResponse(
        UUID id,
        UUID userId,
        String email,
        String fullName,
        Role role,
        AccountStatus status,
        String displayName,
        String phone,
        String country,
        String bio,
        PreferredCurrency preferredCurrency,
        TravelStyle travelStyle,
        List<String> travelInterests,
        Instant updatedAt
) {

    public static VisitorProfileResponse fromView(ProfileView view) {
        var user = view.user();
        var profile = view.profile();
        return new VisitorProfileResponse(
                profile.getId(),
                user.getId(),
                user.getEmail(),
                user.getFullName(),
                user.getRole(),
                user.getStatus(),
                profile.getDisplayName(),
                profile.getPhone(),
                profile.getCountry(),
                profile.getBio(),
                profile.getPreferredCurrency(),
                profile.getTravelStyle(),
                profile.getTravelInterests(),
                profile.getUpdatedAt()
        );
    }
}
