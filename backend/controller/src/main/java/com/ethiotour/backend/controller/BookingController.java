package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.enums.BookingType;
import com.ethiotour.backend.domain.model.Booking;
import com.ethiotour.backend.dto.request.CreateHotelBookingRequest;
import com.ethiotour.backend.dto.request.CreateTourBookingRequest;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.BookingResponse;
import com.ethiotour.backend.dto.response.PagedResponse;
import com.ethiotour.backend.security.AuthenticatedUser;
import com.ethiotour.backend.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

/**
 * Authenticated visitor endpoints for creating, viewing, and cancelling simulated tour and hotel bookings.
 */
@RestController
@RequestMapping("/api/v1/bookings")
@Tag(name = "Bookings", description = "Visitor simulated tour and hotel booking endpoints")
@SecurityRequirement(name = "bearerAuth")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/tours")
    @Operation(summary = "Create simulated tour booking")
    public ResponseEntity<ApiResponse<BookingResponse>> createTourBooking(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @Valid @RequestBody CreateTourBookingRequest req
    ) {
        Booking created = bookingService.createTourBooking(
                principal.getId(),
                req.tourPackageId(),
                req.travelDate(),
                req.travelers(),
                req.contactName(),
                req.contactEmail(),
                req.contactPhone(),
                req.notes()
        );
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Tour booking request submitted", BookingResponse.fromDomain(created)));
    }

    @PostMapping("/hotels")
    @Operation(summary = "Create simulated hotel booking")
    public ResponseEntity<ApiResponse<BookingResponse>> createHotelBooking(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @Valid @RequestBody CreateHotelBookingRequest req
    ) {
        Booking created = bookingService.createHotelBooking(
                principal.getId(),
                req.accommodationId(),
                req.roomId(),
                req.checkIn(),
                req.checkOut(),
                req.guests(),
                req.contactName(),
                req.contactEmail(),
                req.contactPhone()
        );
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Hotel booking request submitted", BookingResponse.fromDomain(created)));
    }

    @GetMapping
    @Operation(summary = "List authenticated user's bookings")
    public ResponseEntity<ApiResponse<PagedResponse<BookingResponse>>> listMyBookings(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @RequestParam(required = false) BookingType type,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        Page<Booking> bookings = bookingService.listUserBookings(principal.getId(), type, page, size);
        return ResponseEntity.ok(ApiResponse.ok(PagedResponse.from(bookings, BookingResponse::fromDomain)));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get booking details")
    public ResponseEntity<ApiResponse<BookingResponse>> getBooking(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @PathVariable UUID id
    ) {
        return ResponseEntity.ok(ApiResponse.ok(BookingResponse.fromDomain(bookingService.getUserBooking(principal.getId(), id))));
    }

    @PatchMapping("/{id}/cancel")
    @Operation(summary = "Cancel own pending or confirmed booking")
    public ResponseEntity<ApiResponse<BookingResponse>> cancelBooking(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @PathVariable UUID id
    ) {
        Booking cancelled = bookingService.cancelUserBooking(principal.getId(), id);
        return ResponseEntity.ok(ApiResponse.ok("Booking cancelled", BookingResponse.fromDomain(cancelled)));
    }
}
