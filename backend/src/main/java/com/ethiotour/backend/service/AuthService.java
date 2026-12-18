package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.User;
import com.ethiotour.backend.repository.UserRepository;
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

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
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
}
