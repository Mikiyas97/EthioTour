-- Reserved V6 for origin/main & origin/feature/ETD-51-favorites-schema (V6__create_favorites_table.sql)
-- Reserved V7-V8 for origin/feature/ETD-43-44-45-49-itinerary-budget (itineraries and trip budgets)
CREATE TABLE reviews (
    id                UUID PRIMARY KEY,
    visitor_id        UUID        NOT NULL,
    content_type      VARCHAR(40) NOT NULL,
    content_id        UUID        NOT NULL,
    rating            INTEGER     NOT NULL,
    title             VARCHAR(150),
    comment           TEXT,
    moderation_status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    moderated_by      UUID,
    moderated_at      TIMESTAMP WITH TIME ZONE,
    created_at        TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at        TIMESTAMP WITH TIME ZONE NOT NULL,
    CONSTRAINT fk_reviews_visitor FOREIGN KEY (visitor_id) REFERENCES users (id) ON DELETE CASCADE,
    CONSTRAINT fk_reviews_moderator FOREIGN KEY (moderated_by) REFERENCES users (id) ON DELETE SET NULL,
    CONSTRAINT uk_reviews_visitor_content UNIQUE (visitor_id, content_type, content_id),
    CONSTRAINT chk_reviews_rating_range CHECK (rating >= 1 AND rating <= 5),
    CONSTRAINT chk_reviews_moderation_status CHECK (moderation_status IN ('PENDING', 'APPROVED', 'REJECTED'))
);
CREATE INDEX idx_reviews_content_status ON reviews (content_type, content_id, moderation_status);
CREATE INDEX idx_reviews_moderation_status ON reviews (moderation_status);
CREATE INDEX idx_reviews_visitor_id ON reviews (visitor_id);
