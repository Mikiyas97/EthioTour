-- Update seeded homepage hero title to concise headline
UPDATE site_content
SET hero_title = 'Discover Ethiopia.',
    updated_at = CURRENT_TIMESTAMP
WHERE id = '00000000-0000-0000-0009-000000000001';
