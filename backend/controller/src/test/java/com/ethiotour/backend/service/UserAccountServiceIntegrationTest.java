package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.AccountStatus;
import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.enums.Role;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.User;
import com.ethiotour.backend.service.repository.UserRepository;
import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.time.Instant;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class UserAccountServiceIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserAccountService userAccountService;

    @Test
    void deactivationRevokesTokensAndBlocksAccessUntilReactivated() throws Exception {
        User visitor = userRepository.save(User.registerVisitor(
                "status.visitor@example.com",
                passwordEncoder.encode("Password123"),
                "Status Visitor"
        ));

        Instant now = Instant.now();
        User admin = userRepository.save(new User(
                UUID.randomUUID(),
                "status.admin@example.com",
                passwordEncoder.encode("AdminPass123"),
                "Status Admin",
                Role.ADMIN,
                AccountStatus.ACTIVE,
                now,
                now
        ));

        // Admin cannot self-deactivate
        assertThatThrownBy(() -> userAccountService.deactivateAccount(admin.getId(), admin.getId()))
                .isInstanceOf(DomainException.class)
                .extracting("errorCode")
                .isEqualTo(DomainErrorCode.BUSINESS_RULE_VIOLATION);

        // Login visitor to obtain active access + refresh tokens
        MvcResult login = mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"status.visitor@example.com\",\"password\":\"Password123\"}"))
                .andExpect(status().isOk())
                .andReturn();
        String accessToken = JsonPath.read(login.getResponse().getContentAsString(), "$.data.accessToken");
        String refreshToken = JsonPath.read(login.getResponse().getContentAsString(), "$.data.refreshToken");

        // Deactivate visitor -> revokes refresh tokens and blocks JWT, refresh, and login
        User deactivated = userAccountService.deactivateAccount(visitor.getId(), admin.getId());
        assertThat(deactivated.getStatus()).isEqualTo(AccountStatus.DEACTIVATED);

        mockMvc.perform(get("/api/v1/auth/me")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken))
                .andExpect(status().isUnauthorized());

        mockMvc.perform(post("/api/v1/auth/refresh")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"refreshToken\":\"" + refreshToken + "\"}"))
                .andExpect(status().isUnauthorized());

        mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"status.visitor@example.com\",\"password\":\"Password123\"}"))
                .andExpect(status().isForbidden());

        // Reactivate -> login succeeds again
        User reactivated = userAccountService.activateAccount(visitor.getId());
        assertThat(reactivated.getStatus()).isEqualTo(AccountStatus.ACTIVE);

        mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"status.visitor@example.com\",\"password\":\"Password123\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.accessToken").isNotEmpty());
    }
}
