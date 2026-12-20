-- Extend existing catalog tables with frontend-required metadata and publishing flags
ALTER TABLE destinations ADD COLUMN categories TEXT;
ALTER TABLE destinations ADD COLUMN cultural_note TEXT;
ALTER TABLE destinations ADD COLUMN safety_guideline TEXT;
ALTER TABLE destinations ADD COLUMN ticket_price_raw VARCHAR(100);
ALTER TABLE destinations ADD COLUMN entry_fee_etb DECIMAL(12, 2);
ALTER TABLE destinations ADD COLUMN opening_hours_raw VARCHAR(120);
ALTER TABLE destinations ADD COLUMN opening_hours_display VARCHAR(200);
ALTER TABLE destinations ADD COLUMN gallery TEXT;
ALTER TABLE destinations ADD COLUMN unesco BOOLEAN NOT NULL DEFAULT FALSE;
ALTER TABLE destinations ADD COLUMN published BOOLEAN NOT NULL DEFAULT TRUE;

ALTER TABLE experiences ADD COLUMN location_label VARCHAR(180);
ALTER TABLE experiences ADD COLUMN duration_label VARCHAR(100);
ALTER TABLE experiences ADD COLUMN best_time VARCHAR(150);
ALTER TABLE experiences ADD COLUMN practical_info TEXT;
ALTER TABLE experiences ADD COLUMN featured BOOLEAN NOT NULL DEFAULT FALSE;
ALTER TABLE experiences ADD COLUMN published BOOLEAN NOT NULL DEFAULT TRUE;

ALTER TABLE tour_packages ADD COLUMN duration_label VARCHAR(100);
ALTER TABLE tour_packages ADD COLUMN price_per_person_etb DECIMAL(12, 2);
ALTER TABLE tour_packages ADD COLUMN difficulty VARCHAR(60);
ALTER TABLE tour_packages ADD COLUMN destination_ids TEXT;
ALTER TABLE tour_packages ADD COLUMN inclusions TEXT;
ALTER TABLE tour_packages ADD COLUMN exclusions TEXT;
ALTER TABLE tour_packages ADD COLUMN featured BOOLEAN NOT NULL DEFAULT FALSE;
ALTER TABLE tour_packages ADD COLUMN published BOOLEAN NOT NULL DEFAULT TRUE;

CREATE TABLE tour_itinerary_days (
    id              UUID     PRIMARY KEY,
    tour_package_id UUID     NOT NULL,
    day_number      INTEGER      NOT NULL,
    title           VARCHAR(200) NOT NULL,
    destination_id  UUID,
    description     TEXT,
    CONSTRAINT fk_tour_itinerary_package FOREIGN KEY (tour_package_id) REFERENCES tour_packages (id) ON DELETE CASCADE
);
CREATE INDEX idx_tour_itinerary_package ON tour_itinerary_days (tour_package_id, day_number);

ALTER TABLE accommodations ADD COLUMN destination_ids TEXT;
ALTER TABLE accommodations ADD COLUMN price_range_display VARCHAR(100);
ALTER TABLE accommodations ADD COLUMN min_price_etb DECIMAL(12, 2);
ALTER TABLE accommodations ADD COLUMN max_price_etb DECIMAL(12, 2);
ALTER TABLE accommodations ADD COLUMN rating DECIMAL(3, 2) NOT NULL DEFAULT 4.50;
ALTER TABLE accommodations ADD COLUMN amenities TEXT;
ALTER TABLE accommodations ADD COLUMN gallery TEXT;
ALTER TABLE accommodations ADD COLUMN featured BOOLEAN NOT NULL DEFAULT FALSE;
ALTER TABLE accommodations ADD COLUMN published BOOLEAN NOT NULL DEFAULT TRUE;

CREATE TABLE accommodation_rooms (
    id                  UUID       PRIMARY KEY,
    accommodation_id    UUID       NOT NULL,
    name                VARCHAR(150)   NOT NULL,
    capacity            INTEGER        NOT NULL,
    price_per_night_etb DECIMAL(12, 2) NOT NULL,
    available_count     INTEGER        NOT NULL,
    CONSTRAINT fk_accommodation_rooms_hotel FOREIGN KEY (accommodation_id) REFERENCES accommodations (id) ON DELETE CASCADE
);
CREATE INDEX idx_accommodation_rooms_hotel ON accommodation_rooms (accommodation_id);

CREATE TABLE regions (
    id          UUID     PRIMARY KEY,
    slug        VARCHAR(100) NOT NULL,
    name        VARCHAR(120) NOT NULL,
    description VARCHAR(500) NOT NULL,
    CONSTRAINT uk_regions_slug UNIQUE (slug)
);

CREATE TABLE bookings (
    id              UUID       PRIMARY KEY,
    reference_code  VARCHAR(32)    NOT NULL,
    booking_type    VARCHAR(20)    NOT NULL,
    user_id         UUID       NOT NULL,
    item_id         UUID       NOT NULL,
    item_title      VARCHAR(200)   NOT NULL,
    status          VARCHAR(20)    NOT NULL,
    total_price_etb DECIMAL(12, 2) NOT NULL,
    contact_name    VARCHAR(150)   NOT NULL,
    contact_email   VARCHAR(255)   NOT NULL,
    contact_phone   VARCHAR(40),
    travel_date     DATE,
    travelers       INTEGER,
    notes           TEXT,
    check_in        DATE,
    check_out       DATE,
    nights          INTEGER,
    guests          INTEGER,
    room_id         UUID,
    room_name       VARCHAR(150),
    created_at      TIMESTAMP(6) WITH TIME ZONE    NOT NULL,
    updated_at      TIMESTAMP(6) WITH TIME ZONE    NOT NULL,
    CONSTRAINT uk_bookings_reference UNIQUE (reference_code),
    CONSTRAINT fk_bookings_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
);
CREATE INDEX idx_bookings_user_id ON bookings (user_id);
CREATE INDEX idx_bookings_status ON bookings (status);

CREATE TABLE trips (
    id         UUID     PRIMARY KEY,
    user_id    UUID     NOT NULL,
    title      VARCHAR(200) NOT NULL,
    start_date DATE,
    end_date   DATE,
    notes      TEXT,
    created_at TIMESTAMP(6) WITH TIME ZONE  NOT NULL,
    updated_at TIMESTAMP(6) WITH TIME ZONE  NOT NULL,
    CONSTRAINT fk_trips_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
);
CREATE INDEX idx_trips_user_id ON trips (user_id);

CREATE TABLE trip_items (
    id           UUID    PRIMARY KEY,
    trip_id      UUID    NOT NULL,
    content_type VARCHAR(32) NOT NULL,
    item_id      UUID    NOT NULL,
    day_number   INTEGER     NOT NULL DEFAULT 1,
    CONSTRAINT fk_trip_items_trip FOREIGN KEY (trip_id) REFERENCES trips (id) ON DELETE CASCADE,
    CONSTRAINT uk_trip_items_unique UNIQUE (trip_id, content_type, item_id)
);

CREATE TABLE site_content (
    id                       UUID     PRIMARY KEY,
    hero_title               VARCHAR(255) NOT NULL,
    hero_subtitle            VARCHAR(500) NOT NULL,
    hero_image_url           VARCHAR(500),
    featured_destination_ids TEXT,
    featured_experience_ids  TEXT,
    featured_tour_ids        TEXT,
    featured_hotel_ids       TEXT,
    promo_enabled            BOOLEAN      NOT NULL DEFAULT TRUE,
    promo_title              VARCHAR(200),
    promo_subtitle           VARCHAR(500),
    promo_target_url         VARCHAR(255),
    updated_at               TIMESTAMP(6) WITH TIME ZONE  NOT NULL
);

CREATE TABLE travel_guide_sections (
    id         UUID     PRIMARY KEY,
    slug       VARCHAR(100) NOT NULL,
    title      VARCHAR(200) NOT NULL,
    summary    VARCHAR(500) NOT NULL,
    points     TEXT         NOT NULL,
    sort_order INTEGER      NOT NULL,
    CONSTRAINT uk_travel_guide_slug UNIQUE (slug)
);
