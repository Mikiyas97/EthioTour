package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.model.SiteContent;
import com.ethiotour.backend.dto.request.UpdateSiteContentRequest;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.SiteContentResponse;
import com.ethiotour.backend.service.SiteContentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Public read and administrator update endpoints for curated homepage site content.
 */
@RestController
@RequestMapping("/api/v1")
@Tag(name = "Site Content", description = "Homepage hero, featured selections, and promo banner endpoints")
public class SiteContentController {

    private final SiteContentService siteContentService;

    public SiteContentController(SiteContentService siteContentService) {
        this.siteContentService = siteContentService;
    }

    @GetMapping("/site-content")
    @Operation(summary = "Get current homepage site content")
    public ResponseEntity<ApiResponse<SiteContentResponse>> getSiteContent() {
        return ResponseEntity.ok(ApiResponse.ok(SiteContentResponse.fromDomain(siteContentService.getCurrent())));
    }

    @PutMapping("/admin/site-content")
    @PreAuthorize("hasRole('ADMIN')")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Update homepage site content (admin)")
    public ResponseEntity<ApiResponse<SiteContentResponse>> updateSiteContent(
            @Valid @RequestBody UpdateSiteContentRequest req
    ) {
        boolean promoEnabled = req.promoBanner() != null && req.promoBanner().enabled();
        String promoTitle = req.promoBanner() != null ? req.promoBanner().title() : null;
        String promoSubtitle = req.promoBanner() != null ? req.promoBanner().subtitle() : null;
        String promoTargetUrl = req.promoBanner() != null ? req.promoBanner().targetUrl() : null;

        SiteContent updated = siteContentService.update(
                req.heroTitle(),
                req.heroSubtitle(),
                req.heroImageUrl(),
                req.featuredDestinationIds(),
                req.featuredExperienceIds(),
                req.featuredTourIds(),
                req.featuredHotelIds(),
                promoEnabled,
                promoTitle,
                promoSubtitle,
                promoTargetUrl
        );
        return ResponseEntity.ok(ApiResponse.ok("Homepage content updated", SiteContentResponse.fromDomain(updated)));
    }
}
