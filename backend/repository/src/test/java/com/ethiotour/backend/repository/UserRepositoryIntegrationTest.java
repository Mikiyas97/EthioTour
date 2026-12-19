package com.ethiotour.backend.repository;

import com.ethiotour.backend.service.repository.UserRepository;
import com.ethiotour.backend.domain.enums.AccountStatus;
import com.ethiotour.backend.domain.enums.Role;
import com.ethiotour.backend.domain.model.User;
import com.ethiotour.backend.repository.entity.UserEntity;
import com.ethiotour.backend.repository.jpa.UserJpaRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@ActiveProfiles("test")
class UserRepositoryIntegrationTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserJpaRepository userJpaRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Test
    void persistsNormalizedVisitorAndVerifiesBcryptPassword() {
        String rawPassword = "Str0ng!Password";
        String hash = passwordEncoder.encode(rawPassword);

        User saved = userRepository.save(User.registerVisitor("  Visitor.Test@Example.COM  ", hash, "  Abebe Bikila  "));

        assertThat(saved.getEmail()).isEqualTo("visitor.test@example.com");
        assertThat(saved.getFullName()).isEqualTo("Abebe Bikila");
        assertThat(saved.getRole()).isEqualTo(Role.VISITOR);
        assertThat(saved.getStatus()).isEqualTo(AccountStatus.ACTIVE);
        assertThat(passwordEncoder.matches(rawPassword, saved.getPasswordHash())).isTrue();
        assertThat(userRepository.findByEmail("VISITOR.TEST@example.com")).isPresent();
    }

    @Test
    void databaseRejectsDuplicateEmailInsert() {
        String hash = passwordEncoder.encode("Str0ng!Password");
        userRepository.save(User.registerVisitor("dup.user@example.com", hash, "First User"));

        UserEntity duplicate = UserEntity.fromDomain(User.registerVisitor("dup.user@example.com", hash, "Second User"));

        assertThatThrownBy(() -> userJpaRepository.saveAndFlush(duplicate))
                .isInstanceOf(DataIntegrityViolationException.class);
    }
}
