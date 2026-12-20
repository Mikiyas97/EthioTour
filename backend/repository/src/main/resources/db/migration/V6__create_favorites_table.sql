CREATE TABLE favorites (
    id                UUID                        PRIMARY KEY,
    visitor_id        UUID                        NOT NULL,
    content_type      VARCHAR(32)                 NOT NULL,
    content_id        UUID                        NOT NULL,
    metadata_snapshot TEXT,
    notes             TEXT,
    created_at        TIMESTAMP(6) WITH TIME ZONE NOT NULL,
    CONSTRAINT fk_favorites_visitor FOREIGN KEY (visitor_id) REFERENCES users (id) ON DELETE CASCADE,
    CONSTRAINT uk_favorites_visitor_content UNIQUE (visitor_id, content_type, content_id),
    CONSTRAINT chk_favorites_content_type CHECK (content_type IN ('DESTINATION', 'EXPERIENCE', 'TOUR_PACKAGE', 'ACCOMMODATION'))
);

CREATE INDEX idx_favorites_visitor_id ON favorites (visitor_id);
