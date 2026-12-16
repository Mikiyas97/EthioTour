package com.ethiotour.backend.domain.valueobject;

import com.ethiotour.backend.domain.enums.ContentType;

import java.util.UUID;

/**
 * Lightweight catalog metadata summary for favorited destinations and experiences.
 */
public record CatalogItemSummary(
        UUID id,
        ContentType contentType,
        String slug,
        String name,
        String region,
        String category,
        String summary,
        String imageUrl
) {

    public CatalogKey key() {
        return new CatalogKey(contentType, id);
    }

    public String toMetadataSnapshotJson() {
        return "{\"slug\":" + jsonString(slug)
                + ",\"name\":" + jsonString(name)
                + ",\"region\":" + jsonString(region)
                + ",\"category\":" + jsonString(category)
                + "}";
    }

    private static String jsonString(String value) {
        if (value == null) {
            return "null";
        }
        String escaped = value
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\r", "\\r")
                .replace("\n", "\\n")
                .replace("\t", "\\t");
        return "\"" + escaped + "\"";
    }

    public record CatalogKey(ContentType contentType, UUID contentId) {
    }
}
