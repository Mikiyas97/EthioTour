package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.model.EventFestival;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.EventFestivalDetailDto;
import com.ethiotour.backend.dto.response.EventFestivalSummaryDto;
import com.ethiotour.backend.dto.response.PagedResponse;
import com.ethiotour.backend.service.EventFestivalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Public read endpoints for discovering Ethiopian events and cultural festivals.
 */
@RestController
@RequestMapping("/api/v1/events")
@Tag(name = "Events & Festivals", description = "Public Ethiopian events and festivals catalog endpoints")
public class EventFestivalController {

    private final EventFestivalService eventFestivalService;

    public EventFestivalController(EventFestivalService eventFestivalService) {
        this.eventFestivalService = eventFestivalService;
    }

    @GetMapping
    @Operation(
            summary = "List events and festivals",
            description = "Returns paginated events and festivals with optional search, region/month filtering, and allowlisted sorting."
    )
    public ResponseEntity<ApiResponse<PagedResponse<EventFestivalSummaryDto>>> listEvents(
            @Parameter(description = "Case-insensitive search across event name, summary, region, and location")
            @RequestParam(required = false) String q,
            @Parameter(description = "Filter by exact region name (case-insensitive)")
            @RequestParam(required = false) String region,
            @Parameter(description = "Filter by exact month name (case-insensitive, alias for eventMonth)")
            @RequestParam(required = false) String month,
            @Parameter(description = "Filter by exact event month name (case-insensitive)")
            @RequestParam(required = false) String eventMonth,
            @Parameter(description = "Zero-based page index")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size (1-50)")
            @RequestParam(defaultValue = "20") int size,
            @Parameter(description = "Sort expression 'field,asc|desc'. Allowed fields: name, region, category, eventMonth, eventDate, location, createdAt")
            @RequestParam(defaultValue = "eventDate,asc") String sort
    ) {
        Page<EventFestival> results = eventFestivalService.listEvents(q, region, month, eventMonth, page, size, sort);
        return ResponseEntity.ok(ApiResponse.ok(PagedResponse.from(results, EventFestivalSummaryDto::fromDomain)));
    }

    @GetMapping("/{idOrSlug}")
    @Operation(
            summary = "Get event details",
            description = "Resolves a single event or festival by UUID identifier or URL slug and returns its full detail payload."
    )
    public ResponseEntity<ApiResponse<EventFestivalDetailDto>> getEvent(
            @Parameter(description = "Event UUID id or slug")
            @PathVariable String idOrSlug
    ) {
        EventFestival event = eventFestivalService.getByIdOrSlug(idOrSlug);
        return ResponseEntity.ok(ApiResponse.ok(EventFestivalDetailDto.fromDomain(event)));
    }
}
