package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.RefreshToken;
import com.ethiotour.backend.domain.model.User;
import com.ethiotour.backend.service.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Coordinates authentication registration and credential workflows.
 */
@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AccessTokenService accessTokenService;
    private final RefreshTokenService refreshTokenService;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            AccessTokenService accessTokenService,
            RefreshTokenService refreshTokenService
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.accessTokenService = accessTokenService;
        this.refreshTokenService = refreshTokenService;
    }

    @Transactional
    public User registerVisitor(String fullName, String email, String rawPassword) {
        String normalizedEmail = User.normalizeEmail(email);
        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new DomainException(DomainErrorCode.CONFLICT, "An account with this email already exists");
        }
        String passwordHash = passwordEncoder.encode(rawPassword);
        User newVisitor = User.registerVisitor(normalizedEmail, passwordHash, fullName);
        return userRepository.save(newVisitor);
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
    public User getCurrentUser(java.util.UUID userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new DomainException(DomainErrorCode.UNAUTHORIZED, "Authenticated user not found"));
    }

    @Transactional
    public void logout(String rawRefreshToken) {
        refreshTokenService.revokeToken(rawRefreshToken);
    }

    private AuthSession issueSession(User user) {
        String accessToken = accessTokenService.generateAccessToken(user);
        String refreshToken = refreshTokenService.issueRefreshToken(user.getId());
        return new AuthSession(user, accessToken, refreshToken, accessTokenService.getAccessTokenExpirationSeconds());
    }

    public record AuthSession(User user, String accessToken, String refreshToken, long expiresInSeconds) {
    }
}
