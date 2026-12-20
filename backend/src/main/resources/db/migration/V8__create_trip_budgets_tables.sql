-- Reserved V6 for open teammate branch feature/ETD-51-favorites-schema (V6__create_favorites_table.sql)
CREATE TABLE trip_budgets (
    id           UUID PRIMARY KEY,
    itinerary_id UUID           NOT NULL,
    user_id      UUID           NOT NULL,
    currency     VARCHAR(10)    NOT NULL DEFAULT 'USD',
    total_budget NUMERIC(12, 2) NOT NULL,
    notes        VARCHAR(1000),
    created_at   TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at   TIMESTAMP WITH TIME ZONE NOT NULL,
    CONSTRAINT uk_trip_budgets_itinerary UNIQUE (itinerary_id),
    CONSTRAINT fk_trip_budgets_itinerary FOREIGN KEY (itinerary_id) REFERENCES itineraries (id) ON DELETE CASCADE,
    CONSTRAINT fk_trip_budgets_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE,
    CONSTRAINT chk_trip_budgets_total_non_negative CHECK (total_budget >= 0)
);
CREATE INDEX idx_trip_budgets_user_id ON trip_budgets (user_id);

CREATE TABLE trip_budget_items (
    id            UUID PRIMARY KEY,
    budget_id     UUID           NOT NULL,
    category      VARCHAR(50)    NOT NULL,
    description   VARCHAR(250)   NOT NULL,
    amount        NUMERIC(12, 2) NOT NULL,
    currency      VARCHAR(10)    NOT NULL DEFAULT 'USD',
    incurred_date DATE,
    created_at    TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at    TIMESTAMP WITH TIME ZONE NOT NULL,
    CONSTRAINT fk_trip_budget_items_budget FOREIGN KEY (budget_id) REFERENCES trip_budgets (id) ON DELETE CASCADE,
    CONSTRAINT chk_trip_budget_items_amount_non_negative CHECK (amount >= 0)
);
CREATE INDEX idx_trip_budget_items_budget_id ON trip_budget_items (budget_id);
