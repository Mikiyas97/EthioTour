CREATE TABLE favorites (
    id                CHAR(36)    PRIMARY KEY,
    visitor_id        CHAR(36)    NOT NULL,
    content_type      VARCHAR(32) NOT NULL,
    content_id        CHAR(36)    NOT NULL,
    metadata_snapshot TEXT,
    notes             TEXT,
    created_at        DATETIME(6) NOT NULL,
    CONSTRAINT fk_favorites_visitor FOREIGN KEY (visitor_id) REFERENCES users (id) ON DELETE CASCADE,
    CONSTRAINT uk_favorites_visitor_content UNIQUE (visitor_id, content_type, content_id),
    CONSTRAINT chk_favorites_content_type CHECK (content_type IN ('DESTINATION', 'EXPERIENCE', 'TOUR_PACKAGE', 'ACCOMMODATION'))
);

CREATE INDEX idx_favorites_visitor_id ON favorites (visitor_id);
