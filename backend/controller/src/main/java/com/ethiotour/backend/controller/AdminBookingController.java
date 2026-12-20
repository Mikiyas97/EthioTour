package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.enums.BookingStatus;
import com.ethiotour.backend.domain.enums.BookingType;
import com.ethiotour.backend.domain.model.Booking;
import com.ethiotour.backend.dto.request.UpdateBookingStatusRequest;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.BookingResponse;
import com.ethiotour.backend.dto.response.PagedResponse;
import com.ethiotour.backend.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

/**
 * Administrator endpoints for inspecting and updating simulated customer bookings.
 */
@RestController
@RequestMapping("/api/v1/admin/bookings")
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Admin Bookings", description = "Administrator booking review and status workflow endpoints")
@SecurityRequirement(name = "bearerAuth")
public class AdminBookingController {

    private final BookingService bookingService;

    public AdminBookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping
    @Operation(summary = "List all bookings with filters")
    public ResponseEntity<ApiResponse<PagedResponse<BookingResponse>>> listBookings(
            @RequestParam(required = false) BookingType type,
            @RequestParam(required = false) BookingStatus status,
            @RequestParam(required = false) String q,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        Page<Booking> bookings = bookingService.listAllBookings(type, status, q, page, size);
        return ResponseEntity.ok(ApiResponse.ok(PagedResponse.from(bookings, BookingResponse::fromDomain)));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get booking by ID")
    public ResponseEntity<ApiResponse<BookingResponse>> getBooking(@PathVariable UUID id) {
        return ResponseEntity.ok(ApiResponse.ok(BookingResponse.fromDomain(bookingService.getBookingById(id))));
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Update booking status")
    public ResponseEntity<ApiResponse<BookingResponse>> updateStatus(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateBookingStatusRequest req
    ) {
        Booking updated = bookingService.updateBookingStatus(id, req.status());
        return ResponseEntity.ok(ApiResponse.ok("Booking status updated", BookingResponse.fromDomain(updated)));
    }
}
