package com.ethiotour.backend.dto.response;

import org.junit.jupiter.api.Test;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ApiResponseTest {

    @Test
    void okResponseSetsSuccessPayloadWithoutErrorFields() {
        ApiResponse<String> response = ApiResponse.ok("Loaded", "value");

        assertThat(response.success()).isTrue();
        assertThat(response.message()).isEqualTo("Loaded");
        assertThat(response.errorCode()).isNull();
        assertThat(response.data()).isEqualTo("value");
        assertThat(response.errors()).isNull();
        assertThat(response.timestamp()).isNotNull();
    }

    @Test
    void errorResponseIncludesErrorCodeAndFieldErrors() {
        var errors = List.of(new ApiResponse.FieldErrorDetail("email", "must not be blank"));
        ApiResponse<Void> response = ApiResponse.error("VALIDATION_ERROR", "Validation failed", errors);

        assertThat(response.success()).isFalse();
        assertThat(response.errorCode()).isEqualTo("VALIDATION_ERROR");
        assertThat(response.errors()).hasSize(1);
        assertThat(response.data()).isNull();
    }

    @Test
    void pagedResponseMapsSpringPageMetadata() {
        var page = new PageImpl<>(List.of("a", "b"), PageRequest.of(0, 2), 5);
        PagedResponse<String> paged = PagedResponse.from(page, String::toUpperCase);

        assertThat(paged.content()).containsExactly("A", "B");
        assertThat(paged.page()).isZero();
        assertThat(paged.size()).isEqualTo(2);
        assertThat(paged.totalElements()).isEqualTo(5);
        assertThat(paged.totalPages()).isEqualTo(3);
        assertThat(paged.last()).isFalse();
    }
}
