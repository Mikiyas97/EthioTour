CREATE TABLE destinations (
    id                 UUID     PRIMARY KEY,
    code               VARCHAR(32)  NOT NULL,
    slug               VARCHAR(150) NOT NULL,
    name               VARCHAR(180) NOT NULL,
    region             VARCHAR(100) NOT NULL,
    category           VARCHAR(80)  NOT NULL,
    summary            VARCHAR(500) NOT NULL,
    description        TEXT         NOT NULL,
    highlights         TEXT,
    best_time_to_visit VARCHAR(150),
    image_url          VARCHAR(500),
    featured           BOOLEAN      NOT NULL DEFAULT FALSE,
    created_at         TIMESTAMP(6) WITH TIME ZONE  NOT NULL,
    updated_at         TIMESTAMP(6) WITH TIME ZONE  NOT NULL,
    CONSTRAINT uk_destinations_code UNIQUE (code),
    CONSTRAINT uk_destinations_slug UNIQUE (slug)
);
CREATE INDEX idx_destinations_region ON destinations (region);
CREATE INDEX idx_destinations_category ON destinations (category);

CREATE TABLE experiences (
    id             UUID       PRIMARY KEY,
    slug           VARCHAR(150)   NOT NULL,
    name           VARCHAR(180)   NOT NULL,
    region         VARCHAR(100)   NOT NULL,
    category       VARCHAR(80)    NOT NULL,
    destination_id UUID,
    duration_hours INTEGER        NOT NULL,
    price_usd      DECIMAL(12, 2) NOT NULL,
    summary        VARCHAR(500)   NOT NULL,
    description    TEXT           NOT NULL,
    image_url      VARCHAR(500),
    created_at     TIMESTAMP(6) WITH TIME ZONE    NOT NULL,
    updated_at     TIMESTAMP(6) WITH TIME ZONE    NOT NULL,
    CONSTRAINT uk_experiences_slug UNIQUE (slug),
    CONSTRAINT fk_experiences_destination FOREIGN KEY (destination_id) REFERENCES destinations (id) ON DELETE SET NULL
);
CREATE INDEX idx_experiences_region ON experiences (region);
CREATE INDEX idx_experiences_category ON experiences (category);

CREATE TABLE tour_packages (
    id             UUID       PRIMARY KEY,
    slug           VARCHAR(150)   NOT NULL,
    name           VARCHAR(180)   NOT NULL,
    region         VARCHAR(100)   NOT NULL,
    category       VARCHAR(80)    NOT NULL,
    duration_days  INTEGER        NOT NULL,
    base_price_usd DECIMAL(12, 2) NOT NULL,
    summary        VARCHAR(500)   NOT NULL,
    description    TEXT           NOT NULL,
    highlights     TEXT,
    image_url      VARCHAR(500),
    created_at     TIMESTAMP(6) WITH TIME ZONE    NOT NULL,
    updated_at     TIMESTAMP(6) WITH TIME ZONE    NOT NULL,
    CONSTRAINT uk_tour_packages_slug UNIQUE (slug)
);
CREATE INDEX idx_tour_packages_region ON tour_packages (region);
CREATE INDEX idx_tour_packages_category ON tour_packages (category);

CREATE TABLE events_festivals (
    id          UUID     PRIMARY KEY,
    slug        VARCHAR(150) NOT NULL,
    name        VARCHAR(180) NOT NULL,
    region      VARCHAR(100) NOT NULL,
    category    VARCHAR(80)  NOT NULL,
    event_month VARCHAR(40)  NOT NULL,
    event_date  DATE,
    location    VARCHAR(180) NOT NULL,
    summary     VARCHAR(500) NOT NULL,
    description TEXT         NOT NULL,
    image_url   VARCHAR(500),
    created_at  TIMESTAMP(6) WITH TIME ZONE  NOT NULL,
    updated_at  TIMESTAMP(6) WITH TIME ZONE  NOT NULL,
    CONSTRAINT uk_events_festivals_slug UNIQUE (slug)
);
CREATE INDEX idx_events_festivals_region ON events_festivals (region);
CREATE INDEX idx_events_festivals_month ON events_festivals (event_month);

CREATE TABLE food_culture (
    id          UUID     PRIMARY KEY,
    slug        VARCHAR(150) NOT NULL,
    name        VARCHAR(180) NOT NULL,
    region      VARCHAR(100) NOT NULL,
    category    VARCHAR(80)  NOT NULL,
    item_type   VARCHAR(60)  NOT NULL,
    summary     VARCHAR(500) NOT NULL,
    description TEXT         NOT NULL,
    image_url   VARCHAR(500),
    created_at  TIMESTAMP(6) WITH TIME ZONE  NOT NULL,
    updated_at  TIMESTAMP(6) WITH TIME ZONE  NOT NULL,
    CONSTRAINT uk_food_culture_slug UNIQUE (slug)
);
CREATE INDEX idx_food_culture_region ON food_culture (region);
CREATE INDEX idx_food_culture_category ON food_culture (category);

CREATE TABLE accommodations (
    id                 UUID       PRIMARY KEY,
    slug               VARCHAR(150)   NOT NULL,
    name               VARCHAR(180)   NOT NULL,
    region             VARCHAR(100)   NOT NULL,
    category           VARCHAR(80)    NOT NULL,
    accommodation_type VARCHAR(60)    NOT NULL,
    price_tier         VARCHAR(40)    NOT NULL,
    nightly_rate_usd   DECIMAL(12, 2) NOT NULL,
    summary            VARCHAR(500)   NOT NULL,
    description        TEXT           NOT NULL,
    image_url          VARCHAR(500),
    created_at         TIMESTAMP(6) WITH TIME ZONE    NOT NULL,
    updated_at         TIMESTAMP(6) WITH TIME ZONE    NOT NULL,
    CONSTRAINT uk_accommodations_slug UNIQUE (slug)
);
CREATE INDEX idx_accommodations_region ON accommodations (region);
CREATE INDEX idx_accommodations_type ON accommodations (accommodation_type);
