CREATE TABLE visitor_profiles (
    id                 UUID                        PRIMARY KEY,
    user_id            UUID                        NOT NULL,
    display_name       VARCHAR(150)                NOT NULL,
    phone              VARCHAR(40),
    country            VARCHAR(100),
    bio                VARCHAR(500),
    preferred_currency VARCHAR(10)                 NOT NULL DEFAULT 'USD',
    travel_style       VARCHAR(32),
    travel_interests   TEXT,
    updated_at         TIMESTAMP(6) WITH TIME ZONE NOT NULL,
    CONSTRAINT fk_visitor_profiles_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE,
    CONSTRAINT uk_visitor_profiles_user_id UNIQUE (user_id)
);
