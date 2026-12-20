-- Seed Ethiopian regions
INSERT INTO regions (id, slug, name, description)
VALUES (
        '00000000-0000-0000-0007-000000000001',
        'amhara',
        'Amhara',
        'Highland plateaus, ancient rock-hewn churches, imperial castles, and Lake Tana.'
    ),
    (
        '00000000-0000-0000-0007-000000000002',
        'tigray',
        'Tigray',
        'Ancient Aksumite monuments, pre-Aksumite temples, and cliffside monasteries.'
    ),
    (
        '00000000-0000-0000-0007-000000000003',
        'oromia',
        'Oromia',
        'Rift Valley lakes, volcanic craters, Bale highlands, and rich cultural heritage.'
    ),
    (
        '00000000-0000-0000-0007-000000000004',
        'afar',
        'Afar',
        'The Danakil Depression, Erta Ale volcano, and Awash savannahs.'
    ),
    (
        '00000000-0000-0000-0007-000000000005',
        'south-ethiopia',
        'South Ethiopia',
        'Omo Valley cultures, Konso terraces, Rift lakes, and diverse national parks.'
    ),
    (
        '00000000-0000-0000-0007-000000000006',
        'sidama',
        'Sidama',
        'Lush coffee forests, Lake Hawassa, and vibrant lakeside markets.'
    ),
    (
        '00000000-0000-0000-0007-000000000007',
        'harari',
        'Harari',
        'The UNESCO-listed walled city of Harar Jugol and ancient trading heritage.'
    ),
    (
        '00000000-0000-0000-0007-000000000008',
        'dire-dawa',
        'Dire Dawa',
        'Historic railway crossroads blending diverse eastern Ethiopian cultures.'
    ),
    (
        '00000000-0000-0000-0007-000000000009',
        'somali',
        'Somali',
        'Pastoralist heritage, camel caravans, and eastern wildlife sanctuaries.'
    ),
    (
        '00000000-0000-0000-0007-000000000010',
        'gambela',
        'Gambela',
        'Western riverine floodplains and seasonal wildlife migrations.'
    ),
    (
        '00000000-0000-0000-0007-000000000011',
        'addis-ababa',
        'Addis Ababa',
        'Highland capital overlooking Mount Entoto and historic Menelik II sites.'
    );
-- Enrich seeded tour packages with ETB pricing, difficulty, and destination links
UPDATE tour_packages
SET duration_label = '7 Days / 6 Nights',
    price_per_person_etb = 48500.00,
    difficulty = 'Moderate',
    destination_ids = '00000000-0000-0000-0001-000000000013,00000000-0000-0000-0001-000000000012,00000000-0000-0000-0001-000000000011,00000000-0000-0000-0001-000000000010',
    inclusions = '6 nights hotel & eco-lodge accommodation||Daily breakfast and traditional welcome dinner||Licensed English-speaking cultural guide||All ground 4x4 transport & Lake Tana boat charter',
    exclusions = 'Domestic flights||International airfare & visa fees||Personal travel insurance & tips',
    featured = TRUE
WHERE id = '00000000-0000-0000-0003-000000000001';
UPDATE tour_packages
SET duration_label = '4 Days / 3 Nights',
    price_per_person_etb = 34000.00,
    difficulty = 'Challenging',
    destination_ids = '00000000-0000-0000-0001-000000000008,00000000-0000-0000-0001-000000000006,00000000-0000-0000-0001-000000000007',
    inclusions = '4x4 expedition convoy||Local Afar scouts & park permits||Base-camp bedding & meals||Bottled drinking water',
    exclusions = 'Flights to Semera or Mekelle||Personal trekking headlamps||Alcoholic beverages',
    featured = TRUE
WHERE id = '00000000-0000-0000-0003-000000000002';
INSERT INTO tour_itinerary_days (
        id,
        tour_package_id,
        day_number,
        title,
        destination_id,
        description
    )
VALUES (
        '00000000-0000-0000-0010-000000000001',
        '00000000-0000-0000-0003-000000000001',
        1,
        'Lake Tana Monasteries & Blue Nile Falls',
        '00000000-0000-0000-0001-000000000013',
        'Morning boat excursion to Zege Peninsula monasteries followed by an afternoon hike to Tis Abay.'
    ),
    (
        '00000000-0000-0000-0010-000000000002',
        '00000000-0000-0000-0003-000000000001',
        2,
        'Imperial Castles of Gondar',
        '00000000-0000-0000-0001-000000000012',
        'Explore Fasil Ghebbi fortress, Fasilides Bath, and Debre Berhan Selassie murals.'
    ),
    (
        '00000000-0000-0000-0010-000000000003',
        '00000000-0000-0000-0003-000000000001',
        3,
        'Simien Mountains Escarpment Trek',
        '00000000-0000-0000-0001-000000000011',
        'Walk the highland ridge from Sankaber to spot endemic Gelada baboons.'
    ),
    (
        '00000000-0000-0000-0010-000000000004',
        '00000000-0000-0000-0003-000000000001',
        4,
        'Lalibela Rock-Hewn Churches',
        '00000000-0000-0000-0001-000000000010',
        'Descend into the subterranean rock trenches and Biete Ghiorgis.'
    );
-- Enrich seeded accommodations and add sample rooms
UPDATE accommodations
SET price_range_display = '14000 birr',
    min_price_etb = 14000.00,
    max_price_etb = 24000.00,
    rating = 4.70,
    amenities = 'Breakfast Included||Airport / Tour Pickup||Wi-Fi||24h Reception',
    featured = TRUE
WHERE id = '00000000-0000-0000-0006-000000000001';
UPDATE accommodations
SET destination_ids = '00000000-0000-0000-0001-000000000010',
    price_range_display = '7250 birr',
    min_price_etb = 7250.00,
    max_price_etb = 12687.00,
    rating = 4.60,
    amenities = 'Breakfast Included||Mountain Terrace||Wi-Fi||Guide Desk',
    featured = TRUE
WHERE id = '00000000-0000-0000-0006-000000000002';
INSERT INTO accommodation_rooms (
        id,
        accommodation_id,
        name,
        capacity,
        price_per_night_etb,
        available_count
    )
VALUES (
        '00000000-0000-0000-0011-000000000001',
        '00000000-0000-0000-0006-000000000001',
        'Standard Room',
        2,
        14000.00,
        10
    ),
    (
        '00000000-0000-0000-0011-000000000002',
        '00000000-0000-0000-0006-000000000001',
        'Executive Suite',
        3,
        24000.00,
        4
    ),
    (
        '00000000-0000-0000-0011-000000000003',
        '00000000-0000-0000-0006-000000000002',
        'Standard Room',
        2,
        7250.00,
        6
    ),
    (
        '00000000-0000-0000-0011-000000000004',
        '00000000-0000-0000-0006-000000000002',
        'Deluxe View Room',
        2,
        9787.00,
        3
    ),
    (
        '00000000-0000-0000-0011-000000000005',
        '00000000-0000-0000-0006-000000000003',
        'Forest Cabin',
        2,
        15000.00,
        4
    ),
    (
        '00000000-0000-0000-0011-000000000006',
        '00000000-0000-0000-0006-000000000004',
        'Courtyard Room',
        2,
        4200.00,
        5
    );
-- Seed homepage site content
INSERT INTO site_content (
        id,
        hero_title,
        hero_subtitle,
        hero_image_url,
        featured_destination_ids,
        featured_experience_ids,
        featured_tour_ids,
        featured_hotel_ids,
        promo_enabled,
        promo_title,
        promo_subtitle,
        promo_target_url,
        updated_at
    )
VALUES (
        '00000000-0000-0000-0009-000000000001',
        'Discover Ethiopia, From Ancient Stone to Living Highlands',
        'Explore 53 historic destinations, local cultural experiences, curated tour circuits, and highland lodges across Ethiopia.',
        '/images/simien-mountains.jpg',
        '00000000-0000-0000-0001-000000000010,00000000-0000-0000-0001-000000000011,00000000-0000-0000-0001-000000000027,00000000-0000-0000-0001-000000000050,00000000-0000-0000-0001-000000000030,00000000-0000-0000-0001-000000000006',
        '00000000-0000-0000-0002-000000000001,00000000-0000-0000-0002-000000000002,00000000-0000-0000-0002-000000000004',
        '00000000-0000-0000-0003-000000000001,00000000-0000-0000-0003-000000000002,00000000-0000-0000-0003-000000000003',
        '00000000-0000-0000-0006-000000000001,00000000-0000-0000-0006-000000000002,00000000-0000-0000-0006-000000000003,00000000-0000-0000-0006-000000000004',
        TRUE,
        'Timket & Dry Season Planning',
        'Explore northern circuits and Bale highlands during peak dry-season visibility (October – May).',
        '/tours',
        CURRENT_TIMESTAMP
    );
-- Seed travel guide sections
INSERT INTO travel_guide_sections (id, slug, title, summary, points, sort_order)
VALUES (
        '00000000-0000-0000-0008-000000000001',
        'seasons',
        'Best Seasons to Visit',
        'Ethiopia enjoys pleasant highland weather for most of the year thanks to its elevation.',
        'Peak Dry Season (October – May): Ideal for Simien Mountains, Bale trekking, Lalibela, and southern circuits.||Danakil & Afar (November – February): Cooler winter months make desert travel far more comfortable.||Green Season (June – September): Lush landscapes and dramatic Blue Nile Falls, though mountain trails can be muddy.',
        1
    ),
    (
        '00000000-0000-0000-0008-000000000002',
        'time-calendar',
        'Ethiopian Local Time (LT) & Calendar',
        'Many opening hours in Ethiopia follow the 12-hour Ethiopian clock starting at dawn (6:00 AM).',
        '1:00 LT / LC equals 7:00 AM international time; 6:00 LT equals 12:00 PM noon; 12:00 LT equals 6:00 PM.||Destination pages display raw dataset hours alongside an Ethiopian Local Time note—confirm morning entry locally.||Ethiopia follows a 13-month calendar roughly 7–8 years behind the Gregorian calendar.',
        2
    ),
    (
        '00000000-0000-0000-0008-000000000003',
        'transport',
        'Getting Around Ethiopia',
        'Combine domestic flights on long corridors with 4x4 vehicles for highland and desert circuits.',
        'Domestic Flights: Ethiopian Airlines connects Addis Ababa daily with Bahir Dar, Gondar, Lalibela, Aksum, Hawassa, Arba Minch, Dire Dawa, and Semera.||4x4 & Guided Circuits: Recommended for Danakil Depression, Omo Valley, Bale Mountains, and steep village roads.||Railway: The Addis Ababa–Dire Dawa electric railway offers a scenic eastern corridor link.',
        3
    ),
    (
        '00000000-0000-0000-0008-000000000004',
        'culture-etiquette',
        'Cultural Etiquette & Practical Tips',
        'Respect local religious customs, ask before photographing, and prepare for altitude.',
        'Sacred Sites: Remove shoes before entering Orthodox churches and mosques; dress modestly covering shoulders and knees.||Site Rules: Some monasteries (such as Debre Damo and specific Lake Tana islands) restrict entry by gender—check ahead.||Highland Altitude: Addis Ababa (2,355m), Simien, and Bale exceed 2,300m–4,000m; pace hikes and stay hydrated.',
        4
    );
-- Seed demo traveler and admin accounts (matching frontend Quick Demo Sign-In)
INSERT INTO users (
        id,
        email,
        password_hash,
        full_name,
        role,
        status,
        created_at,
        updated_at
    )
VALUES (
        '00000000-0000-0000-0099-000000000001',
        'traveler@ethiotour.demo',
        '$2a$10$RTRGb4D0p2onP8D5TRkFOeDE7LRT0b/sfqjRpwuyx4/iz1Zcmxdwi',
        'Abebe Bikila Jr.',
        'VISITOR',
        'ACTIVE',
        CURRENT_TIMESTAMP,
        CURRENT_TIMESTAMP
    ),
    (
        '00000000-0000-0000-0099-000000000002',
        'elena@ethiotour.demo',
        '$2a$10$RTRGb4D0p2onP8D5TRkFOeDE7LRT0b/sfqjRpwuyx4/iz1Zcmxdwi',
        'Elena Vance',
        'VISITOR',
        'ACTIVE',
        CURRENT_TIMESTAMP,
        CURRENT_TIMESTAMP
    ),
    (
        '00000000-0000-0000-0099-000000000003',
        'admin@ethiotour.demo',
        '$2a$10$X709MacYH5gNn19/TkQCx.w4tdhJvNKjr8pK3OaNQomNGyGr2oF12',
        'Selamawit Tadesse',
        'ADMIN',
        'ACTIVE',
        CURRENT_TIMESTAMP,
        CURRENT_TIMESTAMP
    );
INSERT INTO visitor_profiles (
        id,
        user_id,
        display_name,
        phone,
        country,
        bio,
        preferred_currency,
        travel_style,
        travel_interests,
        updated_at
    )
VALUES (
        '00000000-0000-0000-0098-000000000001',
        '00000000-0000-0000-0099-000000000001',
        'Abebe Bikila Jr.',
        '+251 911 450 210',
        'Ethiopia',
        'Exploring highland heritage and Rift Valley parks.',
        'ETB',
        'CULTURAL',
        'Heritage,Highlands,Coffee',
        CURRENT_TIMESTAMP
    ),
    (
        '00000000-0000-0000-0098-000000000002',
        '00000000-0000-0000-0099-000000000002',
        'Elena Vance',
        '+44 7700 900123',
        'United Kingdom',
        'Adventure & photography traveler.',
        'USD',
        'ADVENTURE',
        'Volcanoes,Wildlife',
        CURRENT_TIMESTAMP
    ),
    (
        '00000000-0000-0000-0098-000000000003',
        '00000000-0000-0000-0099-000000000003',
        'Selamawit Tadesse',
        '+251 911 000 100',
        'Ethiopia',
        'EthioTour platform administrator.',
        'ETB',
        'CULTURAL',
        'Administration',
        CURRENT_TIMESTAMP
    );
-- Seed sample demo bookings and trip itinerary
INSERT INTO bookings (
        id,
        reference_code,
        booking_type,
        user_id,
        item_id,
        item_title,
        status,
        total_price_etb,
        contact_name,
        contact_email,
        contact_phone,
        travel_date,
        travelers,
        notes,
        check_in,
        check_out,
        nights,
        guests,
        room_id,
        room_name,
        created_at,
        updated_at
    )
VALUES (
        '00000000-0000-0000-0097-000000000001',
        'ET-TR-4821',
        'TOUR',
        '00000000-0000-0000-0099-000000000001',
        '00000000-0000-0000-0003-000000000001',
        'Northern Historic Circuit (7 Days)',
        'CONFIRMED',
        97000.00,
        'Abebe Bikila Jr.',
        'traveler@ethiotour.demo',
        '+251 911 450 210',
        '2027-01-15',
        2,
        'Interested in Timket timing in Gondar.',
        NULL,
        NULL,
        NULL,
        NULL,
        NULL,
        NULL,
        CURRENT_TIMESTAMP,
        CURRENT_TIMESTAMP
    ),
    (
        '00000000-0000-0000-0097-000000000002',
        'ET-HT-9034',
        'HOTEL',
        '00000000-0000-0000-0099-000000000001',
        '00000000-0000-0000-0006-000000000002',
        'Lalibela Ridge Eco-Lodge',
        'PENDING',
        14500.00,
        'Abebe Bikila Jr.',
        'traveler@ethiotour.demo',
        '+251 911 450 210',
        NULL,
        NULL,
        NULL,
        '2027-01-18',
        '2027-01-20',
        2,
        2,
        '00000000-0000-0000-0011-000000000003',
        'Standard Room',
        CURRENT_TIMESTAMP,
        CURRENT_TIMESTAMP
    );
INSERT INTO trips (
        id,
        user_id,
        title,
        start_date,
        end_date,
        notes,
        created_at,
        updated_at
    )
VALUES (
        '00000000-0000-0000-0096-000000000001',
        '00000000-0000-0000-0099-000000000001',
        'January Northern & Timket Route',
        '2027-01-14',
        '2027-01-22',
        'Combining Gondar Timket celebration with Simien highlands and Lalibela.',
        CURRENT_TIMESTAMP,
        CURRENT_TIMESTAMP
    );
INSERT INTO trip_items (id, trip_id, content_type, item_id, day_number)
VALUES (
        '00000000-0000-0000-0095-000000000001',
        '00000000-0000-0000-0096-000000000001',
        'DESTINATION',
        '00000000-0000-0000-0001-000000000012',
        1
    ),
    (
        '00000000-0000-0000-0095-000000000002',
        '00000000-0000-0000-0096-000000000001',
        'DESTINATION',
        '00000000-0000-0000-0001-000000000011',
        3
    ),
    (
        '00000000-0000-0000-0095-000000000003',
        '00000000-0000-0000-0096-000000000001',
        'ACCOMMODATION',
        '00000000-0000-0000-0006-000000000002',
        3
    ),
    (
        '00000000-0000-0000-0095-000000000004',
        '00000000-0000-0000-0096-000000000001',
        'DESTINATION',
        '00000000-0000-0000-0001-000000000010',
        5
    );