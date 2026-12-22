# EthioTour Database Schema

All 19 tables from Flyway migrations `V1`–`V11` (MySQL; H2 MySQL-mode in tests).

## Relationship Diagram

```text
Legend:
  ───<  One-to-many (enforced DB foreign key)
  ────  One-to-one  (enforced DB foreign key + UNIQUE)
  ┄┄┄<  Logical ref (no DB foreign key)

users (1)
 ├──< refresh_tokens (*)           [user_id -> users.id, ON DELETE CASCADE]
 ├──── visitor_profiles (0..1)     [user_id -> users.id, UNIQUE, ON DELETE CASCADE]
 ├──< favorites (*)                [visitor_id -> users.id, ON DELETE CASCADE]
 ├──< bookings (*)                 [user_id -> users.id, ON DELETE CASCADE]
 ├──< trips (*)                    [user_id -> users.id, ON DELETE CASCADE]
 │     └──< trip_items (*)         [trip_id -> trips.id, ON DELETE CASCADE]
 └──< reviews (*)                  [user_id -> users.id, ON DELETE CASCADE]

destinations (0..1)
 ├──< experiences (*)              [destination_id -> destinations.id, ON DELETE SET NULL]
 └┄┄< tour_itinerary_days (*)      [destination_id (logical, no DB FK)]

tour_packages (1)
 └──< tour_itinerary_days (*)      [tour_package_id -> tour_packages.id, ON DELETE CASCADE]

accommodations (1)
 └──< accommodation_rooms (*)      [accommodation_id -> accommodations.id, ON DELETE CASCADE]
       └┄┄< bookings (*)           [room_id (logical, no DB FK)]

Polymorphic references (no DB foreign keys):
  favorites.(content_type, content_id) ┄┄> destinations | experiences | tour_packages | accommodations
                                           (CHECK: DESTINATION, EXPERIENCE, TOUR_PACKAGE, ACCOMMODATION)
  trip_items.(content_type, item_id)   ┄┄> catalog item
  reviews.(content_type, content_id)   ┄┄> catalog item
  bookings.(booking_type, item_id)     ┄┄> tour_packages | accommodations

Standalone tables (no foreign keys):
  events_festivals
  food_culture
  regions
  site_content
  travel_guide_sections
```

---

## Tables

### `users`
- `id` `CHAR(36)` **PK**
- `email` `VARCHAR(255)` NOT NULL **UK** (`uk_users_email`)
- `password_hash` `VARCHAR(255)` NOT NULL
- `full_name` `VARCHAR(150)` NOT NULL
- `role` `VARCHAR(32)` NOT NULL
- `status` `VARCHAR(32)` NOT NULL
- `created_at` `DATETIME(6)` NOT NULL
- `updated_at` `DATETIME(6)` NOT NULL

### `refresh_tokens`
- `id` `CHAR(36)` **PK**
- `user_id` `CHAR(36)` NOT NULL **FK** → `users(id)` ON DELETE CASCADE (idx: `idx_refresh_tokens_user_id`)
- `token_hash` `VARCHAR(64)` NOT NULL **UK** (`uk_refresh_tokens_hash`)
- `expires_at` `DATETIME(6)` NOT NULL
- `revoked` `BOOLEAN` NOT NULL DEFAULT `FALSE`
- `created_at` `DATETIME(6)` NOT NULL

### `visitor_profiles`
- `id` `CHAR(36)` **PK**
- `user_id` `CHAR(36)` NOT NULL **FK** → `users(id)` ON DELETE CASCADE, **UK** (`uk_visitor_profiles_user_id`)
- `display_name` `VARCHAR(150)` NOT NULL
- `phone` `VARCHAR(40)`
- `country` `VARCHAR(100)`
- `bio` `VARCHAR(500)`
- `preferred_currency` `VARCHAR(10)` NOT NULL DEFAULT `'USD'`
- `travel_style` `VARCHAR(32)`
- `travel_interests` `TEXT`
- `updated_at` `DATETIME(6)` NOT NULL

### `destinations`
- `id` `CHAR(36)` **PK**
- `code` `VARCHAR(32)` NOT NULL **UK** (`uk_destinations_code`)
- `slug` `VARCHAR(150)` NOT NULL **UK** (`uk_destinations_slug`)
- `name` `VARCHAR(180)` NOT NULL
- `region` `VARCHAR(100)` NOT NULL (idx: `idx_destinations_region`)
- `category` `VARCHAR(80)` NOT NULL (idx: `idx_destinations_category`)
- `summary` `VARCHAR(500)` NOT NULL
- `description` `TEXT` NOT NULL
- `highlights` `TEXT`
- `best_time_to_visit` `VARCHAR(150)`
- `image_url` `VARCHAR(500)`
- `featured` `BOOLEAN` NOT NULL DEFAULT `FALSE`
- `created_at` `DATETIME(6)` NOT NULL
- `updated_at` `DATETIME(6)` NOT NULL
- `categories` `TEXT`
- `cultural_note` `TEXT`
- `safety_guideline` `TEXT`
- `ticket_price_raw` `VARCHAR(100)`
- `entry_fee_etb` `DECIMAL(12, 2)`
- `opening_hours_raw` `VARCHAR(120)`
- `opening_hours_display` `VARCHAR(200)`
- `gallery` `TEXT`
- `unesco` `BOOLEAN` NOT NULL DEFAULT `FALSE`
- `published` `BOOLEAN` NOT NULL DEFAULT `TRUE`

### `experiences`
- `id` `CHAR(36)` **PK**
- `slug` `VARCHAR(150)` NOT NULL **UK** (`uk_experiences_slug`)
- `name` `VARCHAR(180)` NOT NULL
- `region` `VARCHAR(100)` NOT NULL (idx: `idx_experiences_region`)
- `category` `VARCHAR(80)` NOT NULL (idx: `idx_experiences_category`)
- `destination_id` `CHAR(36)` **FK** → `destinations(id)` ON DELETE SET NULL
- `duration_hours` `INTEGER` NOT NULL
- `price_usd` `DECIMAL(12, 2)` NOT NULL
- `summary` `VARCHAR(500)` NOT NULL
- `description` `TEXT` NOT NULL
- `image_url` `VARCHAR(500)`
- `created_at` `DATETIME(6)` NOT NULL
- `updated_at` `DATETIME(6)` NOT NULL
- `location_label` `VARCHAR(180)`
- `duration_label` `VARCHAR(100)`
- `best_time` `VARCHAR(150)`
- `practical_info` `TEXT`
- `featured` `BOOLEAN` NOT NULL DEFAULT `FALSE`
- `published` `BOOLEAN` NOT NULL DEFAULT `TRUE`

### `tour_packages`
- `id` `CHAR(36)` **PK**
- `slug` `VARCHAR(150)` NOT NULL **UK** (`uk_tour_packages_slug`)
- `name` `VARCHAR(180)` NOT NULL
- `region` `VARCHAR(100)` NOT NULL (idx: `idx_tour_packages_region`)
- `category` `VARCHAR(80)` NOT NULL (idx: `idx_tour_packages_category`)
- `duration_days` `INTEGER` NOT NULL
- `base_price_usd` `DECIMAL(12, 2)` NOT NULL
- `summary` `VARCHAR(500)` NOT NULL
- `description` `TEXT` NOT NULL
- `highlights` `TEXT`
- `image_url` `VARCHAR(500)`
- `created_at` `DATETIME(6)` NOT NULL
- `updated_at` `DATETIME(6)` NOT NULL
- `duration_label` `VARCHAR(100)`
- `price_per_person_etb` `DECIMAL(12, 2)`
- `difficulty` `VARCHAR(60)`
- `destination_ids` `TEXT`
- `inclusions` `TEXT`
- `exclusions` `TEXT`
- `featured` `BOOLEAN` NOT NULL DEFAULT `FALSE`
- `published` `BOOLEAN` NOT NULL DEFAULT `TRUE`

### `tour_itinerary_days`
- `id` `CHAR(36)` **PK**
- `tour_package_id` `CHAR(36)` NOT NULL **FK** → `tour_packages(id)` ON DELETE CASCADE
- `day_number` `INTEGER` NOT NULL (idx: `idx_tour_itinerary_package (tour_package_id, day_number)`)
- `title` `VARCHAR(200)` NOT NULL
- `destination_id` `CHAR(36)` (logical ref, no DB FK)
- `description` `TEXT`

### `events_festivals`
- `id` `CHAR(36)` **PK**
- `slug` `VARCHAR(150)` NOT NULL **UK** (`uk_events_festivals_slug`)
- `name` `VARCHAR(180)` NOT NULL
- `region` `VARCHAR(100)` NOT NULL (idx: `idx_events_festivals_region`)
- `category` `VARCHAR(80)` NOT NULL
- `event_month` `VARCHAR(40)` NOT NULL (idx: `idx_events_festivals_month`)
- `event_date` `DATE`
- `location` `VARCHAR(180)` NOT NULL
- `summary` `VARCHAR(500)` NOT NULL
- `description` `TEXT` NOT NULL
- `image_url` `VARCHAR(500)`
- `created_at` `DATETIME(6)` NOT NULL
- `updated_at` `DATETIME(6)` NOT NULL

### `food_culture`
- `id` `CHAR(36)` **PK**
- `slug` `VARCHAR(150)` NOT NULL **UK** (`uk_food_culture_slug`)
- `name` `VARCHAR(180)` NOT NULL
- `region` `VARCHAR(100)` NOT NULL (idx: `idx_food_culture_region`)
- `category` `VARCHAR(80)` NOT NULL (idx: `idx_food_culture_category`)
- `item_type` `VARCHAR(60)` NOT NULL
- `summary` `VARCHAR(500)` NOT NULL
- `description` `TEXT` NOT NULL
- `image_url` `VARCHAR(500)`
- `created_at` `DATETIME(6)` NOT NULL
- `updated_at` `DATETIME(6)` NOT NULL

### `accommodations`
- `id` `CHAR(36)` **PK**
- `slug` `VARCHAR(150)` NOT NULL **UK** (`uk_accommodations_slug`)
- `name` `VARCHAR(180)` NOT NULL
- `region` `VARCHAR(100)` NOT NULL (idx: `idx_accommodations_region`)
- `category` `VARCHAR(80)` NOT NULL
- `accommodation_type` `VARCHAR(60)` NOT NULL (idx: `idx_accommodations_type`)
- `price_tier` `VARCHAR(40)` NOT NULL
- `nightly_rate_usd` `DECIMAL(12, 2)` NOT NULL
- `summary` `VARCHAR(500)` NOT NULL
- `description` `TEXT` NOT NULL
- `image_url` `VARCHAR(500)`
- `created_at` `DATETIME(6)` NOT NULL
- `updated_at` `DATETIME(6)` NOT NULL
- `destination_ids` `TEXT`
- `price_range_display` `VARCHAR(100)`
- `min_price_etb` `DECIMAL(12, 2)`
- `max_price_etb` `DECIMAL(12, 2)`
- `rating` `DECIMAL(3, 2)` NOT NULL DEFAULT `4.50`
- `amenities` `TEXT`
- `gallery` `TEXT`
- `featured` `BOOLEAN` NOT NULL DEFAULT `FALSE`
- `published` `BOOLEAN` NOT NULL DEFAULT `TRUE`

### `accommodation_rooms`
- `id` `CHAR(36)` **PK**
- `accommodation_id` `CHAR(36)` NOT NULL **FK** → `accommodations(id)` ON DELETE CASCADE (idx: `idx_accommodation_rooms_hotel`)
- `name` `VARCHAR(150)` NOT NULL
- `capacity` `INTEGER` NOT NULL
- `price_per_night_etb` `DECIMAL(12, 2)` NOT NULL
- `available_count` `INTEGER` NOT NULL

### `regions`
- `id` `CHAR(36)` **PK**
- `slug` `VARCHAR(100)` NOT NULL **UK** (`uk_regions_slug`)
- `name` `VARCHAR(120)` NOT NULL
- `description` `VARCHAR(500)` NOT NULL

### `favorites`
- `id` `CHAR(36)` **PK**
- `visitor_id` `CHAR(36)` NOT NULL **FK** → `users(id)` ON DELETE CASCADE (idx: `idx_favorites_visitor_id`)
- `content_type` `VARCHAR(32)` NOT NULL CHECK IN (`DESTINATION`, `EXPERIENCE`, `TOUR_PACKAGE`, `ACCOMMODATION`)
- `content_id` `CHAR(36)` NOT NULL (polymorphic, no DB FK)
- `metadata_snapshot` `TEXT`
- `notes` `TEXT`
- `created_at` `DATETIME(6)` NOT NULL
- **UK**: `uk_favorites_visitor_content (visitor_id, content_type, content_id)`

### `bookings`
- `id` `CHAR(36)` **PK**
- `reference_code` `VARCHAR(32)` NOT NULL **UK** (`uk_bookings_reference`)
- `booking_type` `VARCHAR(20)` NOT NULL
- `user_id` `CHAR(36)` NOT NULL **FK** → `users(id)` ON DELETE CASCADE (idx: `idx_bookings_user_id`)
- `item_id` `CHAR(36)` NOT NULL (polymorphic, no DB FK)
- `item_title` `VARCHAR(200)` NOT NULL
- `status` `VARCHAR(20)` NOT NULL (idx: `idx_bookings_status`)
- `total_price_etb` `DECIMAL(12, 2)` NOT NULL
- `contact_name` `VARCHAR(150)` NOT NULL
- `contact_email` `VARCHAR(255)` NOT NULL
- `contact_phone` `VARCHAR(40)`
- `travel_date` `DATE`
- `travelers` `INTEGER`
- `notes` `TEXT`
- `check_in` `DATE`
- `check_out` `DATE`
- `nights` `INTEGER`
- `guests` `INTEGER`
- `room_id` `CHAR(36)` (logical ref, no DB FK)
- `room_name` `VARCHAR(150)`
- `created_at` `DATETIME(6)` NOT NULL
- `updated_at` `DATETIME(6)` NOT NULL

### `trips`
- `id` `CHAR(36)` **PK**
- `user_id` `CHAR(36)` NOT NULL **FK** → `users(id)` ON DELETE CASCADE (idx: `idx_trips_user_id`)
- `title` `VARCHAR(200)` NOT NULL
- `start_date` `DATE`
- `end_date` `DATE`
- `notes` `TEXT`
- `created_at` `DATETIME(6)` NOT NULL
- `updated_at` `DATETIME(6)` NOT NULL

### `trip_items`
- `id` `CHAR(36)` **PK**
- `trip_id` `CHAR(36)` NOT NULL **FK** → `trips(id)` ON DELETE CASCADE
- `content_type` `VARCHAR(32)` NOT NULL
- `item_id` `CHAR(36)` NOT NULL (polymorphic, no DB FK)
- `day_number` `INTEGER` NOT NULL DEFAULT `1`
- **UK**: `uk_trip_items_unique (trip_id, content_type, item_id)`

### `reviews`
- `id` `CHAR(36)` **PK**
- `user_id` `CHAR(36)` NOT NULL **FK** → `users(id)` ON DELETE CASCADE
- `author_name` `VARCHAR(150)` NOT NULL
- `content_type` `VARCHAR(32)` NOT NULL
- `content_id` `CHAR(36)` NOT NULL (polymorphic, no DB FK)
- `rating` `INTEGER` NOT NULL
- `comment` `TEXT` NOT NULL
- `published` `BOOLEAN` NOT NULL DEFAULT `TRUE`
- `created_at` `DATETIME(6)` NOT NULL
- `updated_at` `DATETIME(6)` NOT NULL
- **UK**: `uk_reviews_user_item (user_id, content_type, content_id)`
- Index: `idx_reviews_item (content_type, content_id, published)`

### `site_content`
- `id` `CHAR(36)` **PK**
- `hero_title` `VARCHAR(255)` NOT NULL
- `hero_subtitle` `VARCHAR(500)` NOT NULL
- `hero_image_url` `VARCHAR(500)`
- `featured_destination_ids` `TEXT`
- `featured_experience_ids` `TEXT`
- `featured_tour_ids` `TEXT`
- `featured_hotel_ids` `TEXT`
- `promo_enabled` `BOOLEAN` NOT NULL DEFAULT `TRUE`
- `promo_title` `VARCHAR(200)`
- `promo_subtitle` `VARCHAR(500)`
- `promo_target_url` `VARCHAR(255)`
- `updated_at` `DATETIME(6)` NOT NULL

### `travel_guide_sections`
- `id` `CHAR(36)` **PK**
- `slug` `VARCHAR(100)` NOT NULL **UK** (`uk_travel_guide_slug`)
- `title` `VARCHAR(200)` NOT NULL
- `summary` `VARCHAR(500)` NOT NULL
- `points` `TEXT` NOT NULL
- `sort_order` `INTEGER` NOT NULL
