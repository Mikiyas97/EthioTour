package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.enums.Role;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.User;
import com.ethiotour.backend.service.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * Manages account activation/deactivation and synchronized refresh-token revocation.
 */
@Service
public class UserAccountService {

    private final UserRepository userRepository;
    private final RefreshTokenService refreshTokenService;

    public UserAccountService(UserRepository userRepository, RefreshTokenService refreshTokenService) {
        this.userRepository = userRepository;
        this.refreshTokenService = refreshTokenService;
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
}
