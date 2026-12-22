-- Add indexes on foreign key columns lacking a leading index
CREATE INDEX idx_experiences_destination_id ON experiences (destination_id);
CREATE INDEX idx_reviews_user_id ON reviews (user_id);
