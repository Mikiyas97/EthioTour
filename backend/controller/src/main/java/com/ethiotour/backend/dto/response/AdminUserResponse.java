package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.enums.AccountStatus;
import com.ethiotour.backend.domain.enums.Role;
import com.ethiotour.backend.service.UserAccountService.AdminUserSummary;

import java.time.Instant;
import java.util.UUID;

public record AdminUserResponse(
        UUID id,
        String fullName,
        String email,
        Role role,
        AccountStatus status,
        String phone,
        String country,
        long bookingsCount,
        Instant joinedAt
) {
    public static AdminUserResponse fromSummary(AdminUserSummary summary) {
        var u = summary.user();
        return new AdminUserResponse(
                u.getId(),
                u.getFullName(),
                u.getEmail(),
                u.getRole(),
                u.getStatus(),
                summary.phone(),
                summary.country(),
                summary.bookingsCount(),
                u.getCreatedAt()
        );
    }
}
