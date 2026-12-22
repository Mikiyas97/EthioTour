-- Rewrite seeded local /images/ paths to Supabase Storage public URLs
UPDATE destinations
SET image_url = 'https://qyypbqgiuzhteofjmebv.supabase.co/storage/v1/object/public/ethiotour-images/' || SUBSTRING(image_url FROM 9)
WHERE image_url LIKE '/images/%';

UPDATE experiences
SET image_url = 'https://qyypbqgiuzhteofjmebv.supabase.co/storage/v1/object/public/ethiotour-images/' || SUBSTRING(image_url FROM 9)
WHERE image_url LIKE '/images/%';

UPDATE tour_packages
SET image_url = 'https://qyypbqgiuzhteofjmebv.supabase.co/storage/v1/object/public/ethiotour-images/' || SUBSTRING(image_url FROM 9)
WHERE image_url LIKE '/images/%';

UPDATE events_festivals
SET image_url = 'https://qyypbqgiuzhteofjmebv.supabase.co/storage/v1/object/public/ethiotour-images/' || SUBSTRING(image_url FROM 9)
WHERE image_url LIKE '/images/%';

UPDATE food_culture
SET image_url = 'https://qyypbqgiuzhteofjmebv.supabase.co/storage/v1/object/public/ethiotour-images/' || SUBSTRING(image_url FROM 9)
WHERE image_url LIKE '/images/%';

UPDATE accommodations
SET image_url = 'https://qyypbqgiuzhteofjmebv.supabase.co/storage/v1/object/public/ethiotour-images/' || SUBSTRING(image_url FROM 9)
WHERE image_url LIKE '/images/%';

UPDATE site_content
SET hero_image_url = 'https://qyypbqgiuzhteofjmebv.supabase.co/storage/v1/object/public/ethiotour-images/' || SUBSTRING(hero_image_url FROM 9)
WHERE hero_image_url LIKE '/images/%';
