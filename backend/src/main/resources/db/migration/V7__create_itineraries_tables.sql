-- Reserved V6 for open teammate branch feature/ETD-51-favorites-schema (V6__create_favorites_table.sql)
CREATE TABLE itineraries (
    id                 UUID PRIMARY KEY,
    user_id            UUID         NOT NULL,
    title              VARCHAR(180) NOT NULL,
    description        VARCHAR(1000),
    start_date         DATE         NOT NULL,
    end_date           DATE         NOT NULL,
    preferred_currency VARCHAR(10)  NOT NULL DEFAULT 'USD',
    status             VARCHAR(32)  NOT NULL DEFAULT 'DRAFT',
    created_at         TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at         TIMESTAMP WITH TIME ZONE NOT NULL,
    CONSTRAINT fk_itineraries_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE,
    CONSTRAINT chk_itineraries_date_range CHECK (end_date >= start_date)
);
CREATE INDEX idx_itineraries_user_id ON itineraries (user_id);

CREATE TABLE itinerary_days (
    id             UUID PRIMARY KEY,
    itinerary_id   UUID         NOT NULL,
    day_number     INTEGER      NOT NULL,
    day_date       DATE         NOT NULL,
    title          VARCHAR(180) NOT NULL,
    location       VARCHAR(180),
    notes          VARCHAR(2000),
    destination_id UUID,
    created_at     TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at     TIMESTAMP WITH TIME ZONE NOT NULL,
    CONSTRAINT fk_itinerary_days_itinerary FOREIGN KEY (itinerary_id) REFERENCES itineraries (id) ON DELETE CASCADE,
    CONSTRAINT fk_itinerary_days_destination FOREIGN KEY (destination_id) REFERENCES destinations (id) ON DELETE SET NULL,
    CONSTRAINT uk_itinerary_days_number UNIQUE (itinerary_id, day_number),
    CONSTRAINT uk_itinerary_days_date UNIQUE (itinerary_id, day_date),
    CONSTRAINT chk_itinerary_days_number CHECK (day_number >= 1)
);
CREATE INDEX idx_itinerary_days_itinerary_id ON itinerary_days (itinerary_id);
