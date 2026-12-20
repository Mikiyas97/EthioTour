package com.ethiotour.backend.controller;

import com.ethiotour.backend.config.StorageProperties;
import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.dto.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.UUID;

/**
 * Administrator endpoint for uploading tourism images into the backend uploads directory.
 */
@RestController
@RequestMapping("/api/v1/admin/uploads")
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Admin Uploads", description = "Administrator image upload endpoint")
@SecurityRequirement(name = "bearerAuth")
public class AdminUploadController {

    private static final long MAX_BYTES = 5L * 1024 * 1024;

    private static final Map<String, String> ALLOWED_EXTENSIONS = Map.of(
            "image/jpeg", ".jpg",
            "image/png", ".png",
            "image/webp", ".webp",
            "image/gif", ".gif"
    );

    private final StorageProperties storageProperties;

    public AdminUploadController(StorageProperties storageProperties) {
        this.storageProperties = storageProperties;
    }

    @PostMapping(value = "/images", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(summary = "Upload image", description = "Stores a validated JPEG, PNG, WEBP, or GIF image (max 5 MB) in the backend uploads folder.")
    public ResponseEntity<ApiResponse<UploadImageResponse>> uploadImage(@RequestParam("file") MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Image file is required");
        }
        if (file.getSize() > MAX_BYTES) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Image file must not exceed 5 MB");
        }

        String contentType = file.getContentType() != null ? file.getContentType().toLowerCase() : "";
        String ext = ALLOWED_EXTENSIONS.get(contentType);
        if (ext == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Only JPEG, PNG, WEBP, and GIF images are supported");
        }

        byte[] bytes;
        try {
            bytes = file.getBytes();
        } catch (IOException ex) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Failed to read uploaded image");
        }

        if (!matchesImageMagic(bytes, contentType)) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Uploaded file content does not match a valid image format");
        }

        Path uploadDir = storageProperties.resolveUploadPath();
        String fileName = UUID.randomUUID() + ext;
        Path target = uploadDir.resolve(fileName).normalize();
        if (!target.startsWith(uploadDir)) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Invalid target upload path");
        }

        try {
            Files.createDirectories(uploadDir);
            Files.write(target, bytes);
        } catch (IOException ex) {
            throw new IllegalStateException("Failed to store uploaded image", ex);
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Image uploaded", new UploadImageResponse("/uploads/images/" + fileName, fileName)));
    }

    private boolean matchesImageMagic(byte[] b, String contentType) {
        if (b.length < 12) {
            return false;
        }
        return switch (contentType) {
            case "image/jpeg" -> (b[0] & 0xFF) == 0xFF && (b[1] & 0xFF) == 0xD8 && (b[2] & 0xFF) == 0xFF;
            case "image/png" -> (b[0] & 0xFF) == 0x89 && b[1] == 'P' && b[2] == 'N' && b[3] == 'G';
            case "image/gif" -> b[0] == 'G' && b[1] == 'I' && b[2] == 'F' && b[3] == '8';
            case "image/webp" -> b[0] == 'R' && b[1] == 'I' && b[2] == 'F' && b[3] == 'F'
                    && b[8] == 'W' && b[9] == 'E' && b[10] == 'B' && b[11] == 'P';
            default -> false;
        };
    }

    public record UploadImageResponse(String url, String fileName) {
    }
}
