package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.enums.PreferredCurrency;
import com.ethiotour.backend.domain.enums.TravelStyle;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.User;
import com.ethiotour.backend.domain.model.VisitorProfile;
import com.ethiotour.backend.service.repository.UserRepository;
import com.ethiotour.backend.service.repository.VisitorProfileRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * Coordinates visitor profile retrieval, updates, preferences, and self-deactivation.
 */
@Service
public class VisitorProfileService {

    private final UserRepository userRepository;
    private final VisitorProfileRepository profileRepository;

    public VisitorProfileService(UserRepository userRepository, VisitorProfileRepository profileRepository) {
        this.userRepository = userRepository;
        this.profileRepository = profileRepository;
    }

    @Transactional
    public ProfileView getProfile(UUID userId) {
        User user = loadUser(userId);
        VisitorProfile profile = getOrInitialize(user);
        return new ProfileView(user, profile);
    }

    @Transactional
    public ProfileView updateProfile(UUID userId, String displayName, String phone, String country, String bio) {
        User user = loadUser(userId);
        VisitorProfile profile = getOrInitialize(user);
        profile.updateDetails(displayName, phone, country, bio);
        VisitorProfile saved = profileRepository.save(profile);
        return new ProfileView(user, saved);
    }

    @Transactional
    public ProfileView updatePreferences(
            UUID userId,
            PreferredCurrency preferredCurrency,
            TravelStyle travelStyle,
            List<String> travelInterests
    ) {
        User user = loadUser(userId);
        VisitorProfile profile = getOrInitialize(user);
        profile.updatePreferences(preferredCurrency, travelStyle, travelInterests);
        VisitorProfile saved = profileRepository.save(profile);
        return new ProfileView(user, saved);
    }

    private User loadUser(UUID userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new DomainException(DomainErrorCode.NOT_FOUND, "User account not found"));
    }

    private VisitorProfile getOrInitialize(User user) {
        return profileRepository.findByUserId(user.getId())
                .orElseGet(() -> profileRepository.save(VisitorProfile.createDefault(user)));
    }

    public record ProfileView(User user, VisitorProfile profile) {
    }
}
