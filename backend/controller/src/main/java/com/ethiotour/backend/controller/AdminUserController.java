package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.enums.AccountStatus;
import com.ethiotour.backend.domain.model.User;
import com.ethiotour.backend.dto.request.UpdateAccountStatusRequest;
import com.ethiotour.backend.dto.response.AdminUserResponse;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.BookingResponse;
import com.ethiotour.backend.dto.response.PagedResponse;
import com.ethiotour.backend.dto.response.UserSummaryResponse;
import com.ethiotour.backend.security.AuthenticatedUser;
import com.ethiotour.backend.service.UserAccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

/**
 * Administrator endpoints for inspecting registered accounts, booking histories, and account status.
 */
@RestController
@RequestMapping("/api/v1/admin/users")
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Admin Users", description = "Administrator user management endpoints")
@SecurityRequirement(name = "bearerAuth")
public class AdminUserController {

    private final UserAccountService userAccountService;

    public AdminUserController(UserAccountService userAccountService) {
        this.userAccountService = userAccountService;
    }

    @GetMapping
    @Operation(summary = "List registered users with booking counts")
    public ResponseEntity<ApiResponse<PagedResponse<AdminUserResponse>>> listUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) String sort
    ) {
        var users = userAccountService.listUsers(page, size, sort);
        return ResponseEntity.ok(ApiResponse.ok(PagedResponse.from(users, AdminUserResponse::fromSummary)));
    }

    @GetMapping("/{id}/bookings")
    @Operation(summary = "Get booking history for a user")
    public ResponseEntity<ApiResponse<List<BookingResponse>>> getUserBookings(@PathVariable UUID id) {
        List<BookingResponse> bookings = userAccountService.getUserBookings(id).stream()
                .map(BookingResponse::fromDomain)
                .toList();
        return ResponseEntity.ok(ApiResponse.ok(bookings));
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Activate or deactivate a user account")
    public ResponseEntity<ApiResponse<UserSummaryResponse>> updateStatus(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @PathVariable UUID id,
            @Valid @RequestBody UpdateAccountStatusRequest req
    ) {
        User updated = req.status() == AccountStatus.ACTIVE
                ? userAccountService.activateAccount(id)
                : userAccountService.deactivateAccount(id, principal.getId());
        return ResponseEntity.ok(ApiResponse.ok("Account status updated", UserSummaryResponse.fromDomain(updated)));
    }
}
