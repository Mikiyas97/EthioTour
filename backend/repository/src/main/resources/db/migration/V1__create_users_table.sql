CREATE TABLE users (
    id            UUID                     PRIMARY KEY,
    email         VARCHAR(255)             NOT NULL,
    password_hash VARCHAR(255)             NOT NULL,
    full_name     VARCHAR(150)             NOT NULL,
    role          VARCHAR(32)              NOT NULL,
    status        VARCHAR(32)              NOT NULL,
    created_at    TIMESTAMP(6) WITH TIME ZONE NOT NULL,
    updated_at    TIMESTAMP(6) WITH TIME ZONE NOT NULL,
    CONSTRAINT uk_users_email UNIQUE (email)
);
