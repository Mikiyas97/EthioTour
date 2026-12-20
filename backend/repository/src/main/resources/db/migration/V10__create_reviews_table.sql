-- Traveler reviews and ratings for destinations, tours, experiences, and accommodations
CREATE TABLE reviews (
    id           CHAR(36)     PRIMARY KEY,
    user_id      CHAR(36)     NOT NULL,
    author_name  VARCHAR(150) NOT NULL,
    content_type VARCHAR(32)  NOT NULL,
    content_id   CHAR(36)     NOT NULL,
    rating       INTEGER      NOT NULL,
    comment      TEXT         NOT NULL,
    published    BOOLEAN      NOT NULL DEFAULT TRUE,
    created_at   DATETIME(6)  NOT NULL,
    updated_at   DATETIME(6)  NOT NULL,
    CONSTRAINT fk_reviews_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE,
    CONSTRAINT uk_reviews_user_item UNIQUE (user_id, content_type, content_id)
);

CREATE INDEX idx_reviews_item ON reviews (content_type, content_id, published);
