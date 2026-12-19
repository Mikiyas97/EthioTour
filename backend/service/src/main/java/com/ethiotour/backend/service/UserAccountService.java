package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.enums.Role;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.Booking;
import com.ethiotour.backend.domain.model.User;
import com.ethiotour.backend.domain.model.VisitorProfile;
import com.ethiotour.backend.service.repository.BookingRepository;
import com.ethiotour.backend.service.repository.UserRepository;
import com.ethiotour.backend.service.repository.VisitorProfileRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Manages user accounts, admin user listing, activation/deactivation, and synchronized refresh-token revocation.
 */
@Service
public class UserAccountService {

    private static final Map<String, String> ALLOWED_SORT_FIELDS = Map.of(
            "fullName", "fullName",
            "email", "email",
            "role", "role",
            "status", "status",
            "createdAt", "createdAt"
    );

    private final UserRepository userRepository;
    private final VisitorProfileRepository visitorProfileRepository;
    private final BookingRepository bookingRepository;
    private final RefreshTokenService refreshTokenService;

    public UserAccountService(
            UserRepository userRepository,
            VisitorProfileRepository visitorProfileRepository,
            BookingRepository bookingRepository,
            RefreshTokenService refreshTokenService
    ) {
        this.userRepository = userRepository;
        this.visitorProfileRepository = visitorProfileRepository;
        this.bookingRepository = bookingRepository;
        this.refreshTokenService = refreshTokenService;
    }

    @Transactional(readOnly = true)
    public Page<AdminUserSummary> listUsers(int page, int size, String sort) {
        Pageable pageable = CatalogQuerySupport.buildPageable(page, size, sort, ALLOWED_SORT_FIELDS, "createdAt");
        Page<User> users = userRepository.findAll(pageable);
        List<UUID> ids = users.getContent().stream().map(User::getId).toList();
        Map<UUID, Long> bookingCounts = bookingRepository.countBookingsByUserIds(ids);

        return users.map(user -> {
            VisitorProfile profile = visitorProfileRepository.findByUserId(user.getId()).orElse(null);
            long count = bookingCounts.getOrDefault(user.getId(), 0L);
            return new AdminUserSummary(
                    user,
                    profile != null ? profile.getPhone() : null,
                    profile != null && profile.getCountry() != null ? profile.getCountry() : "Ethiopia",
                    count
            );
        });
    }

    @Transactional(readOnly = true)
    public List<Booking> getUserBookings(UUID userId) {
        if (userRepository.findById(userId).isEmpty()) {
            throw new DomainException(DomainErrorCode.NOT_FOUND, "User account not found");
        }
        return bookingRepository.findAllByUserId(userId);
    }

    @Transactional
    public User activateAccount(UUID targetUserId) {
        User user = userRepository.findById(targetUserId)
                .orElseThrow(() -> new DomainException(DomainErrorCode.NOT_FOUND, "User account not found"));
        user.activate();
        return userRepository.save(user);
    }

    @Transactional
    public User deactivateAccount(UUID targetUserId, UUID actingUserId) {
        User user = userRepository.findById(targetUserId)
                .orElseThrow(() -> new DomainException(DomainErrorCode.NOT_FOUND, "User account not found"));

        if (targetUserId.equals(actingUserId) && user.getRole() == Role.ADMIN && user.isActive()) {
            throw new DomainException(
                    DomainErrorCode.BUSINESS_RULE_VIOLATION,
                    "Administrators cannot deactivate their own active account"
            );
        }

        user.deactivate();
        User saved = userRepository.save(user);
        refreshTokenService.revokeAllForUser(targetUserId);
        return saved;
    }

    public record AdminUserSummary(User user, String phone, String country, long bookingsCount) {
    }
}
