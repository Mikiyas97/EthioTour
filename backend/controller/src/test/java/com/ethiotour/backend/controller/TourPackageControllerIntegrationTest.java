package com.ethiotour.backend.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class TourPackageControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void listPackagesIsPubliclyAccessiblePaginatedAndSortable() throws Exception {
        mockMvc.perform(get("/api/v1/packages")
                        .param("page", "0")
                        .param("size", "2")
                        .param("sort", "durationDays,asc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.content.length()").value(2))
                .andExpect(jsonPath("$.data.totalElements").value(4))
                .andExpect(jsonPath("$.data.totalPages").value(2))
                .andExpect(jsonPath("$.data.content[0].slug").value("danakil-expedition-4d"))
                .andExpect(jsonPath("$.data.content[1].slug").value("coffee-trail-kaffa-bale-5d"));
    }

    @Test
    void listPackagesFiltersByQueryDurationCategoryAndRegion() throws Exception {
        mockMvc.perform(get("/api/v1/packages")
                        .param("duration", "7"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(1))
                .andExpect(jsonPath("$.data.content[0].slug").value("northern-historic-circuit-7d"));

        mockMvc.perform(get("/api/v1/packages")
                        .param("durationDays", "4")
                        .param("region", "afar")
                        .param("category", "adventure"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(1))
                .andExpect(jsonPath("$.data.content[0].slug").value("danakil-expedition-4d"));

        mockMvc.perform(get("/api/v1/packages")
                        .param("q", "coffee"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(1))
                .andExpect(jsonPath("$.data.content[0].slug").value("coffee-trail-kaffa-bale-5d"));
    }

    @Test
    void getPackageByIdOrSlugReturnsDetailsAnd404WhenMissing() throws Exception {
        mockMvc.perform(get("/api/v1/packages/northern-historic-circuit-7d"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value("00000000-0000-0000-0003-000000000001"))
                .andExpect(jsonPath("$.data.durationDays").value(7))
                .andExpect(jsonPath("$.data.basePriceUsd").value(1450.00));

        mockMvc.perform(get("/api/v1/packages/00000000-0000-0000-0003-000000000002"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.slug").value("danakil-expedition-4d"));

        mockMvc.perform(get("/api/v1/packages/missing-package"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));
    }

    @Test
    void estimatePackageCalculatesUsdAndEtbAndValidatesInputs() throws Exception {
        mockMvc.perform(get("/api/v1/packages/danakil-expedition-4d/estimate")
                        .param("travelers", "3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.currency").value("USD"))
                .andExpect(jsonPath("$.data.travelers").value(3))
                .andExpect(jsonPath("$.data.basePrice").value(890.00))
                .andExpect(jsonPath("$.data.perTravelerSubtotal").value(2670.00))
                .andExpect(jsonPath("$.data.estimatedTotal").value(2670.00));

        mockMvc.perform(get("/api/v1/packages/00000000-0000-0000-0003-000000000002/estimate")
                        .param("travelers", "2")
                        .param("currency", "ETB"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.currency").value("ETB"))
                .andExpect(jsonPath("$.data.basePrice").value(111250.00))
                .andExpect(jsonPath("$.data.perTravelerSubtotal").value(222500.00))
                .andExpect(jsonPath("$.data.estimatedTotal").value(222500.00));

        mockMvc.perform(get("/api/v1/packages/danakil-expedition-4d/estimate")
                        .param("travelers", "0"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));

        mockMvc.perform(get("/api/v1/packages/danakil-expedition-4d/estimate")
                        .param("travelers", "2")
                        .param("currency", "EUR"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));

        mockMvc.perform(get("/api/v1/packages/non-existent-slug/estimate")
                        .param("travelers", "2"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));
    }
}
