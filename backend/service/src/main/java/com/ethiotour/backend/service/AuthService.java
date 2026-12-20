package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.RefreshToken;
import com.ethiotour.backend.domain.model.User;
import com.ethiotour.backend.domain.model.VisitorProfile;
import com.ethiotour.backend.service.repository.UserRepository;
import com.ethiotour.backend.service.repository.VisitorProfileRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * Coordinates authentication registration and credential workflows.
 */
@Service
public class AuthService {

    private final UserRepository userRepository;
    private final VisitorProfileRepository visitorProfileRepository;
    private final PasswordEncoder passwordEncoder;
    private final AccessTokenService accessTokenService;
    private final RefreshTokenService refreshTokenService;

    public AuthService(
            UserRepository userRepository,
            VisitorProfileRepository visitorProfileRepository,
            PasswordEncoder passwordEncoder,
            AccessTokenService accessTokenService,
            RefreshTokenService refreshTokenService
    ) {
        this.userRepository = userRepository;
        this.visitorProfileRepository = visitorProfileRepository;
        this.passwordEncoder = passwordEncoder;
        this.accessTokenService = accessTokenService;
        this.refreshTokenService = refreshTokenService;
    }

    @Transactional
    public User registerVisitor(String fullName, String email, String rawPassword) {
        return registerVisitor(fullName, email, rawPassword, null, null);
    }

    @Transactional
    public User registerVisitor(String fullName, String email, String rawPassword, String phone, String country) {
        String normalizedEmail = User.normalizeEmail(email);
        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new DomainException(DomainErrorCode.CONFLICT, "An account with this email already exists");
        }
        String passwordHash = passwordEncoder.encode(rawPassword);
        User newVisitor = User.registerVisitor(normalizedEmail, passwordHash, fullName);
        User saved = userRepository.save(newVisitor);

        VisitorProfile profile = VisitorProfile.createDefault(saved);
        String effectiveCountry = (country == null || country.isBlank()) ? "Ethiopia" : country.trim();
        profile.updateDetails(saved.getFullName(), phone, effectiveCountry, null);
        visitorProfileRepository.save(profile);
        return saved;
    }

    @Transactional
    public AuthSession login(String email, String rawPassword) {
        String normalizedEmail = User.normalizeEmail(email);
        User user = userRepository.findByEmail(normalizedEmail)
                .filter(candidate -> passwordEncoder.matches(rawPassword, candidate.getPasswordHash()))
                .orElseThrow(() -> new DomainException(DomainErrorCode.UNAUTHORIZED, "Invalid email or password"));

        if (!user.isActive()) {
            throw new DomainException(DomainErrorCode.FORBIDDEN, "Account is deactivated");
        }

        return issueSession(user);
    }

    @Transactional
    public AuthSession refreshSession(String rawRefreshToken) {
        RefreshToken consumed = refreshTokenService.consumeValidToken(rawRefreshToken);
        User user = userRepository.findById(consumed.getUserId())
                .orElseThrow(() -> new DomainException(DomainErrorCode.UNAUTHORIZED, "Invalid or expired refresh token"));

        if (!user.isActive()) {
            throw new DomainException(DomainErrorCode.FORBIDDEN, "Account is deactivated");
        }

        return issueSession(user);
    }

    @Transactional(readOnly = true)
    public User getCurrentUser(UUID userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new DomainException(DomainErrorCode.UNAUTHORIZED, "Authenticated user not found"));
    }

    @Transactional
    public void logout(String rawRefreshToken) {
        refreshTokenService.revokeToken(rawRefreshToken);
    }

    @Transactional
    public void changePassword(UUID userId, String currentPassword, String newPassword) {
        User user = getCurrentUser(userId);
        if (!user.isActive()) {
            throw new DomainException(DomainErrorCode.FORBIDDEN, "Account is deactivated");
        }
        if (!passwordEncoder.matches(currentPassword, user.getPasswordHash())) {
            throw new DomainException(DomainErrorCode.UNAUTHORIZED, "Current password is incorrect");
        }
        user.updatePasswordHash(passwordEncoder.encode(newPassword));
        userRepository.save(user);
        refreshTokenService.revokeAllForUser(userId);
    }

    public AuthSession createSessionFor(User user) {
        return issueSession(user);
    }

    private AuthSession issueSession(User user) {
        String accessToken = accessTokenService.generateAccessToken(user);
        String refreshToken = refreshTokenService.issueRefreshToken(user.getId());
        return new AuthSession(user, accessToken, refreshToken, accessTokenService.getAccessTokenExpirationSeconds());
    }

    public record AuthSession(User user, String accessToken, String refreshToken, long expiresInSeconds) {
    }
}
