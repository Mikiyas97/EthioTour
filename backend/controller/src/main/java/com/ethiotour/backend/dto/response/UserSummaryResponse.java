package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.enums.AccountStatus;
import com.ethiotour.backend.domain.enums.Role;
import com.ethiotour.backend.domain.model.User;

import java.time.Instant;
import java.util.UUID;

/**
 * Non-sensitive user account summary returned in auth and profile responses.
 */
public record UserSummaryResponse(
        UUID id,
        String email,
        String fullName,
        Role role,
        AccountStatus status,
        Instant createdAt
) {

    public static UserSummaryResponse fromDomain(User user) {
        return new UserSummaryResponse(
                user.getId(),
                user.getEmail(),
                user.getFullName(),
                user.getRole(),
                user.getStatus(),
                user.getCreatedAt()
        );
    }
}
