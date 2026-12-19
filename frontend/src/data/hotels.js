// Deduplicated from data.py nearby_hotels + sample room tiers
export const initialHotels = [
  {
    "id": "simien-lodge",
    "name": "Simien Lodge",
    "regionId": "amhara",
    "destinationIds": [
      "simienmountains",
      "rasdashen"
    ],
    "description": "Comfortable accommodation near Simien Mountains, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "7250 birr",
    "minPriceEtb": 7250,
    "maxPriceEtb": 7250,
    "rating": 4.6,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/simien-mountains.jpg"
    ],
    "rooms": [
      {
        "id": "simien-lodge-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 7250,
        "availableCount": 6
      },
      {
        "id": "simien-lodge-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 9787,
        "availableCount": 3
      },
      {
        "id": "simien-lodge-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 12687,
        "availableCount": 2
      }
    ],
    "isFeatured": true,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "limalimo-lodge",
    "name": "Limalimo Lodge",
    "regionId": "amhara",
    "destinationIds": [
      "simienmountains",
      "rasdashen"
    ],
    "description": "Comfortable accommodation near Simien Mountains, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "5200 birr",
    "minPriceEtb": 5200,
    "maxPriceEtb": 5200,
    "rating": 4.6,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/simien-mountains.jpg"
    ],
    "rooms": [
      {
        "id": "limalimo-lodge-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 5200,
        "availableCount": 6
      },
      {
        "id": "limalimo-lodge-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 7020,
        "availableCount": 3
      },
      {
        "id": "limalimo-lodge-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 9100,
        "availableCount": 2
      }
    ],
    "isFeatured": true,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "walia-ibex-eco-lodge",
    "name": "Walia Ibex Eco Lodge",
    "regionId": "amhara",
    "destinationIds": [
      "simienmountains"
    ],
    "description": "Comfortable accommodation near Simien Mountains, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1800 birr",
    "minPriceEtb": 1800,
    "maxPriceEtb": 1800,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/simien-mountains.jpg"
    ],
    "rooms": [
      {
        "id": "walia-ibex-eco-lodge-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1800,
        "availableCount": 6
      },
      {
        "id": "walia-ibex-eco-lodge-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2430,
        "availableCount": 3
      },
      {
        "id": "walia-ibex-eco-lodge-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 3150,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "sabean-hotel",
    "name": "Sabean Hotel",
    "regionId": "tigray",
    "destinationIds": [
      "aksum"
    ],
    "description": "Comfortable accommodation near Aksum, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "6500 birr",
    "minPriceEtb": 6500,
    "maxPriceEtb": 6500,
    "rating": 4.6,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/aksum-obelisks.jpg"
    ],
    "rooms": [
      {
        "id": "sabean-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 6500,
        "availableCount": 6
      },
      {
        "id": "sabean-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 8775,
        "availableCount": 3
      },
      {
        "id": "sabean-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 11375,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "obelisk-hotel",
    "name": "Obelisk Hotel",
    "regionId": "tigray",
    "destinationIds": [
      "aksum"
    ],
    "description": "Comfortable accommodation near Aksum, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "4900 birr",
    "minPriceEtb": 4900,
    "maxPriceEtb": 4900,
    "rating": 4.6,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/aksum-obelisks.jpg"
    ],
    "rooms": [
      {
        "id": "obelisk-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 4900,
        "availableCount": 6
      },
      {
        "id": "obelisk-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 6615,
        "availableCount": 3
      },
      {
        "id": "obelisk-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 8575,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "yeha-hotel",
    "name": "Yeha Hotel",
    "regionId": "tigray",
    "destinationIds": [
      "aksum"
    ],
    "description": "Comfortable accommodation near Aksum, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "3000 birr",
    "minPriceEtb": 3000,
    "maxPriceEtb": 3000,
    "rating": 4.3,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/aksum-obelisks.jpg"
    ],
    "rooms": [
      {
        "id": "yeha-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 3000,
        "availableCount": 6
      },
      {
        "id": "yeha-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 4050,
        "availableCount": 3
      },
      {
        "id": "yeha-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 5250,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "goha-hotel",
    "name": "Goha Hotel",
    "regionId": "amhara",
    "destinationIds": [
      "gondar"
    ],
    "description": "Comfortable accommodation near Gondar, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "5400 birr",
    "minPriceEtb": 5400,
    "maxPriceEtb": 5400,
    "rating": 4.6,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/gondar-castle.jpg"
    ],
    "rooms": [
      {
        "id": "goha-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 5400,
        "availableCount": 6
      },
      {
        "id": "goha-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 7290,
        "availableCount": 3
      },
      {
        "id": "goha-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 9450,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "florida-international-hotel",
    "name": "Florida International Hotel",
    "regionId": "amhara",
    "destinationIds": [
      "gondar"
    ],
    "description": "Comfortable accommodation near Gondar, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "6900 birr",
    "minPriceEtb": 6900,
    "maxPriceEtb": 6900,
    "rating": 4.6,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/gondar-castle.jpg"
    ],
    "rooms": [
      {
        "id": "florida-international-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 6900,
        "availableCount": 6
      },
      {
        "id": "florida-international-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 9315,
        "availableCount": 3
      },
      {
        "id": "florida-international-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 12075,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "landmark-hotel",
    "name": "Landmark Hotel",
    "regionId": "amhara",
    "destinationIds": [
      "gondar"
    ],
    "description": "Comfortable accommodation near Gondar, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "3100 birr",
    "minPriceEtb": 3100,
    "maxPriceEtb": 3100,
    "rating": 4.3,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/gondar-castle.jpg"
    ],
    "rooms": [
      {
        "id": "landmark-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 3100,
        "availableCount": 6
      },
      {
        "id": "landmark-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 4185,
        "availableCount": 3
      },
      {
        "id": "landmark-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 5425,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "bale-mountain-lodge",
    "name": "Bale Mountain Lodge",
    "regionId": "oromia",
    "destinationIds": [
      "balemountains",
      "sheikhhussein",
      "harenna"
    ],
    "description": "Comfortable accommodation near Bale Mountains, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "5200 birr",
    "minPriceEtb": 5200,
    "maxPriceEtb": 5200,
    "rating": 4.6,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/simien-mountains.jpg"
    ],
    "rooms": [
      {
        "id": "bale-mountain-lodge-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 5200,
        "availableCount": 6
      },
      {
        "id": "bale-mountain-lodge-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 7020,
        "availableCount": 3
      },
      {
        "id": "bale-mountain-lodge-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 9100,
        "availableCount": 2
      }
    ],
    "isFeatured": true,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "wabe-shebelle-hotel",
    "name": "Wabe Shebelle Hotel",
    "regionId": "oromia",
    "destinationIds": [
      "balemountains"
    ],
    "description": "Comfortable accommodation near Bale Mountains, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2500 birr",
    "minPriceEtb": 2500,
    "maxPriceEtb": 2500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/simien-mountains.jpg"
    ],
    "rooms": [
      {
        "id": "wabe-shebelle-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2500,
        "availableCount": 6
      },
      {
        "id": "wabe-shebelle-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 3375,
        "availableCount": 3
      },
      {
        "id": "wabe-shebelle-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 4375,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "dinsho-guesthouse",
    "name": "Dinsho Guesthouse",
    "regionId": "oromia",
    "destinationIds": [
      "balemountains",
      "harenna"
    ],
    "description": "Comfortable accommodation near Bale Mountains, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1900 birr",
    "minPriceEtb": 1900,
    "maxPriceEtb": 1900,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/simien-mountains.jpg"
    ],
    "rooms": [
      {
        "id": "dinsho-guesthouse-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1900,
        "availableCount": 6
      },
      {
        "id": "dinsho-guesthouse-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2565,
        "availableCount": 3
      },
      {
        "id": "dinsho-guesthouse-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 3325,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "ras-hotel",
    "name": "Ras Hotel",
    "regionId": "harari",
    "destinationIds": [
      "hararjugol"
    ],
    "description": "Comfortable accommodation near Harar Jugol, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "5200 birr",
    "minPriceEtb": 5200,
    "maxPriceEtb": 5200,
    "rating": 4.6,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/harar-jugol.jpg"
    ],
    "rooms": [
      {
        "id": "ras-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 5200,
        "availableCount": 6
      },
      {
        "id": "ras-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 7020,
        "availableCount": 3
      },
      {
        "id": "ras-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 9100,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "wonderland-hotel",
    "name": "Wonderland Hotel",
    "regionId": "harari",
    "destinationIds": [
      "hararjugol"
    ],
    "description": "Comfortable accommodation near Harar Jugol, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2400 birr",
    "minPriceEtb": 2400,
    "maxPriceEtb": 2400,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/harar-jugol.jpg"
    ],
    "rooms": [
      {
        "id": "wonderland-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2400,
        "availableCount": 6
      },
      {
        "id": "wonderland-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 3240,
        "availableCount": 3
      },
      {
        "id": "wonderland-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 4200,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "harar-cultural-guesthouse",
    "name": "Harar Cultural Guesthouse",
    "regionId": "harari",
    "destinationIds": [
      "hararjugol"
    ],
    "description": "Comfortable accommodation near Harar Jugol, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1900 birr",
    "minPriceEtb": 1900,
    "maxPriceEtb": 1900,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/harar-jugol.jpg"
    ],
    "rooms": [
      {
        "id": "harar-cultural-guesthouse-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1900,
        "availableCount": 6
      },
      {
        "id": "harar-cultural-guesthouse-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2565,
        "availableCount": 3
      },
      {
        "id": "harar-cultural-guesthouse-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 3325,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "roben-hotel",
    "name": "Roben Hotel",
    "regionId": "oromia",
    "destinationIds": [
      "sofomar"
    ],
    "description": "Comfortable accommodation near Sof Omar Cave, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "5800 birr",
    "minPriceEtb": 5800,
    "maxPriceEtb": 5800,
    "rating": 4.6,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/blue-nile-falls.jpg"
    ],
    "rooms": [
      {
        "id": "roben-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 5800,
        "availableCount": 6
      },
      {
        "id": "roben-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 7830,
        "availableCount": 3
      },
      {
        "id": "roben-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 10150,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "oromia-guesthouse",
    "name": "Oromia Guesthouse",
    "regionId": "oromia",
    "destinationIds": [
      "sofomar"
    ],
    "description": "Comfortable accommodation near Sof Omar Cave, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "3600 birr",
    "minPriceEtb": 3600,
    "maxPriceEtb": 3600,
    "rating": 4.3,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/blue-nile-falls.jpg"
    ],
    "rooms": [
      {
        "id": "oromia-guesthouse-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 3600,
        "availableCount": 6
      },
      {
        "id": "oromia-guesthouse-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 4860,
        "availableCount": 3
      },
      {
        "id": "oromia-guesthouse-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 6300,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "blue-nile-resort",
    "name": "Blue Nile Resort",
    "regionId": "amhara",
    "destinationIds": [
      "bluenile"
    ],
    "description": "Comfortable accommodation near Blue Nile Falls, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "6570 birr",
    "minPriceEtb": 6570,
    "maxPriceEtb": 6570,
    "rating": 4.6,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/blue-nile-falls.jpg"
    ],
    "rooms": [
      {
        "id": "blue-nile-resort-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 6570,
        "availableCount": 6
      },
      {
        "id": "blue-nile-resort-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 8869,
        "availableCount": 3
      },
      {
        "id": "blue-nile-resort-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 11497,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "tis-abay-lodge",
    "name": "Tis Abay Lodge",
    "regionId": "amhara",
    "destinationIds": [
      "bluenile"
    ],
    "description": "Comfortable accommodation near Blue Nile Falls, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "4180 birr",
    "minPriceEtb": 4180,
    "maxPriceEtb": 4180,
    "rating": 4.6,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/blue-nile-falls.jpg"
    ],
    "rooms": [
      {
        "id": "tis-abay-lodge-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 4180,
        "availableCount": 6
      },
      {
        "id": "tis-abay-lodge-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 5643,
        "availableCount": 3
      },
      {
        "id": "tis-abay-lodge-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 7315,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "blue-nile-resort-hotel",
    "name": "Blue Nile Resort Hotel",
    "regionId": "amhara",
    "destinationIds": [
      "laketana"
    ],
    "description": "Comfortable accommodation near Lake Tana, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "7800 birr",
    "minPriceEtb": 7800,
    "maxPriceEtb": 7800,
    "rating": 4.6,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/blue-nile-falls.jpg"
    ],
    "rooms": [
      {
        "id": "blue-nile-resort-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 7800,
        "availableCount": 6
      },
      {
        "id": "blue-nile-resort-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 10530,
        "availableCount": 3
      },
      {
        "id": "blue-nile-resort-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 13650,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "jacaranda-hotel-bahir-dar",
    "name": "Jacaranda Hotel Bahir Dar",
    "regionId": "amhara",
    "destinationIds": [
      "laketana"
    ],
    "description": "Comfortable accommodation near Lake Tana, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "5320 birr",
    "minPriceEtb": 5320,
    "maxPriceEtb": 5320,
    "rating": 4.6,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/blue-nile-falls.jpg"
    ],
    "rooms": [
      {
        "id": "jacaranda-hotel-bahir-dar-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 5320,
        "availableCount": 6
      },
      {
        "id": "jacaranda-hotel-bahir-dar-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 7182,
        "availableCount": 3
      },
      {
        "id": "jacaranda-hotel-bahir-dar-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 9310,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "grand-hotel-bahir-dar",
    "name": "Grand Hotel Bahir Dar",
    "regionId": "amhara",
    "destinationIds": [
      "laketana"
    ],
    "description": "Comfortable accommodation near Lake Tana, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "3900 birr",
    "minPriceEtb": 3900,
    "maxPriceEtb": 3900,
    "rating": 4.3,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/blue-nile-falls.jpg"
    ],
    "rooms": [
      {
        "id": "grand-hotel-bahir-dar-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 3900,
        "availableCount": 6
      },
      {
        "id": "grand-hotel-bahir-dar-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 5265,
        "availableCount": 3
      },
      {
        "id": "grand-hotel-bahir-dar-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 6825,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "welwel-hotel-semera",
    "name": "Welwel Hotel, Semera",
    "regionId": "afar",
    "destinationIds": [
      "danakildepression"
    ],
    "description": "Comfortable accommodation near Danakil Depression, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "4100 birr",
    "minPriceEtb": 4100,
    "maxPriceEtb": 4100,
    "rating": 4.6,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/danakil-depression.jpg"
    ],
    "rooms": [
      {
        "id": "welwel-hotel-semera-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 4100,
        "availableCount": 6
      },
      {
        "id": "welwel-hotel-semera-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 5535,
        "availableCount": 3
      },
      {
        "id": "welwel-hotel-semera-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 7175,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "afar-plaza-hotel",
    "name": "Afar Plaza Hotel",
    "regionId": "afar",
    "destinationIds": [
      "danakildepression",
      "ertaalevolcano"
    ],
    "description": "Comfortable accommodation near Danakil Depression, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2600 birr",
    "minPriceEtb": 2600,
    "maxPriceEtb": 2600,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/danakil-depression.jpg"
    ],
    "rooms": [
      {
        "id": "afar-plaza-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2600,
        "availableCount": 6
      },
      {
        "id": "afar-plaza-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 3510,
        "availableCount": 3
      },
      {
        "id": "afar-plaza-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 4550,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "red-sea-hotel-semera",
    "name": "Red Sea Hotel, Semera",
    "regionId": "afar",
    "destinationIds": [
      "danakildepression"
    ],
    "description": "Comfortable accommodation near Danakil Depression, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "3900 birr",
    "minPriceEtb": 3900,
    "maxPriceEtb": 3900,
    "rating": 4.3,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/danakil-depression.jpg"
    ],
    "rooms": [
      {
        "id": "red-sea-hotel-semera-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 3900,
        "availableCount": 6
      },
      {
        "id": "red-sea-hotel-semera-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 5265,
        "availableCount": 3
      },
      {
        "id": "red-sea-hotel-semera-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 6825,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "camp-huts-near-the-base",
    "name": "Camp Huts (near the base)",
    "regionId": "afar",
    "destinationIds": [
      "ertaalevolcano"
    ],
    "description": "Comfortable accommodation near Erta Ale Volcano, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "Tour-included",
    "minPriceEtb": 0,
    "maxPriceEtb": 0,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/danakil-depression.jpg"
    ],
    "rooms": [
      {
        "id": "camp-huts-near-the-base-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2500,
        "availableCount": 6
      },
      {
        "id": "camp-huts-near-the-base-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 3375,
        "availableCount": 3
      },
      {
        "id": "camp-huts-near-the-base-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 4375,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "semera-tourist-hotel",
    "name": "Semera Tourist Hotel",
    "regionId": "afar",
    "destinationIds": [
      "ertaalevolcano"
    ],
    "description": "Comfortable accommodation near Erta Ale Volcano, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2700 birr",
    "minPriceEtb": 2700,
    "maxPriceEtb": 2700,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/danakil-depression.jpg"
    ],
    "rooms": [
      {
        "id": "semera-tourist-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2700,
        "availableCount": 6
      },
      {
        "id": "semera-tourist-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 3645,
        "availableCount": 3
      },
      {
        "id": "semera-tourist-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 4725,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "awash-falls-lodge",
    "name": "Awash Falls Lodge",
    "regionId": "afar",
    "destinationIds": [
      "awashnationalpark",
      "fentale"
    ],
    "description": "Comfortable accommodation near Awash National Park, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "3500 birr",
    "minPriceEtb": 3500,
    "maxPriceEtb": 3500,
    "rating": 4.3,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/danakil-depression.jpg"
    ],
    "rooms": [
      {
        "id": "awash-falls-lodge-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 3500,
        "availableCount": 6
      },
      {
        "id": "awash-falls-lodge-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 4725,
        "availableCount": 3
      },
      {
        "id": "awash-falls-lodge-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 6125,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "genet-hotel-awash",
    "name": "Genet Hotel Awash",
    "regionId": "afar",
    "destinationIds": [
      "awashnationalpark"
    ],
    "description": "Comfortable accommodation near Awash National Park, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1800 birr",
    "minPriceEtb": 1800,
    "maxPriceEtb": 1800,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/danakil-depression.jpg"
    ],
    "rooms": [
      {
        "id": "genet-hotel-awash-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1800,
        "availableCount": 6
      },
      {
        "id": "genet-hotel-awash-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2430,
        "availableCount": 3
      },
      {
        "id": "genet-hotel-awash-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 3150,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "doho-lodge-hot-springs",
    "name": "Doho Lodge & Hot Springs",
    "regionId": "afar",
    "destinationIds": [
      "awashnationalpark"
    ],
    "description": "Comfortable accommodation near Awash National Park, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "3000 birr",
    "minPriceEtb": 3000,
    "maxPriceEtb": 3000,
    "rating": 4.3,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/danakil-depression.jpg"
    ],
    "rooms": [
      {
        "id": "doho-lodge-hot-springs-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 3000,
        "availableCount": 6
      },
      {
        "id": "doho-lodge-hot-springs-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 4050,
        "availableCount": 3
      },
      {
        "id": "doho-lodge-hot-springs-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 5250,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "haile-resort-arba-minch",
    "name": "Haile Resort Arba Minch",
    "regionId": "southern",
    "destinationIds": [
      "arbaminch",
      "lakechamo"
    ],
    "description": "Comfortable accommodation near Arba Minch, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "5200 birr",
    "minPriceEtb": 5200,
    "maxPriceEtb": 5200,
    "rating": 4.6,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/blue-nile-falls.jpg"
    ],
    "rooms": [
      {
        "id": "haile-resort-arba-minch-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 5200,
        "availableCount": 6
      },
      {
        "id": "haile-resort-arba-minch-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 7020,
        "availableCount": 3
      },
      {
        "id": "haile-resort-arba-minch-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 9100,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "paradise-lodge",
    "name": "Paradise Lodge",
    "regionId": "southern",
    "destinationIds": [
      "arbaminch",
      "lakechamo"
    ],
    "description": "Comfortable accommodation near Arba Minch, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "3800 birr",
    "minPriceEtb": 3800,
    "maxPriceEtb": 3800,
    "rating": 4.3,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/blue-nile-falls.jpg"
    ],
    "rooms": [
      {
        "id": "paradise-lodge-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 3800,
        "availableCount": 6
      },
      {
        "id": "paradise-lodge-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 5130,
        "availableCount": 3
      },
      {
        "id": "paradise-lodge-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 6650,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "emerald-resort",
    "name": "Emerald Resort",
    "regionId": "southern",
    "destinationIds": [
      "arbaminch",
      "lakechamo"
    ],
    "description": "Comfortable accommodation near Arba Minch, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "3500 birr",
    "minPriceEtb": 3500,
    "maxPriceEtb": 3500,
    "rating": 4.3,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/blue-nile-falls.jpg"
    ],
    "rooms": [
      {
        "id": "emerald-resort-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 3500,
        "availableCount": 6
      },
      {
        "id": "emerald-resort-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 4725,
        "availableCount": 3
      },
      {
        "id": "emerald-resort-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 6125,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "lalibela-hotel",
    "name": "Lalibela Hotel",
    "regionId": "amhara",
    "destinationIds": [
      "lalibela"
    ],
    "description": "Comfortable accommodation near Lalibela, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2322 birr",
    "minPriceEtb": 2322,
    "maxPriceEtb": 2322,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/lalibela-churches.jpg"
    ],
    "rooms": [
      {
        "id": "lalibela-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2322,
        "availableCount": 6
      },
      {
        "id": "lalibela-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 3134,
        "availableCount": 3
      },
      {
        "id": "lalibela-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 4063,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "ancient-lalibela-hotel",
    "name": "Ancient Lalibela Hotel",
    "regionId": "amhara",
    "destinationIds": [
      "lalibela"
    ],
    "description": "Comfortable accommodation near Lalibela, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2308birr",
    "minPriceEtb": 2308,
    "maxPriceEtb": 2308,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/lalibela-churches.jpg"
    ],
    "rooms": [
      {
        "id": "ancient-lalibela-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2308,
        "availableCount": 6
      },
      {
        "id": "ancient-lalibela-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 3115,
        "availableCount": 3
      },
      {
        "id": "ancient-lalibela-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 4039,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "panoramic-view-hotel",
    "name": "Panoramic View Hotel",
    "regionId": "amhara",
    "destinationIds": [
      "lalibela"
    ],
    "description": "Comfortable accommodation near Lalibela, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "5434 birr",
    "minPriceEtb": 5434,
    "maxPriceEtb": 5434,
    "rating": 4.6,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/lalibela-churches.jpg"
    ],
    "rooms": [
      {
        "id": "panoramic-view-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 5434,
        "availableCount": 6
      },
      {
        "id": "panoramic-view-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 7335,
        "availableCount": 3
      },
      {
        "id": "panoramic-view-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 9509,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "wanchi-lja-eco-lodge",
    "name": "Wanchi lja Eco Lodge",
    "regionId": "oromia",
    "destinationIds": [
      "wenchi"
    ],
    "description": "Comfortable accommodation near Wenchi Crater Lake, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2500 birr",
    "minPriceEtb": 2500,
    "maxPriceEtb": 2500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/blue-nile-falls.jpg"
    ],
    "rooms": [
      {
        "id": "wanchi-lja-eco-lodge-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2500,
        "availableCount": 6
      },
      {
        "id": "wanchi-lja-eco-lodge-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 3375,
        "availableCount": 3
      },
      {
        "id": "wanchi-lja-eco-lodge-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 4375,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "negash-resort",
    "name": "Negash Resort",
    "regionId": "oromia",
    "destinationIds": [
      "wenchi"
    ],
    "description": "Comfortable accommodation near Wenchi Crater Lake, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2000 birr",
    "minPriceEtb": 2000,
    "maxPriceEtb": 2000,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/blue-nile-falls.jpg"
    ],
    "rooms": [
      {
        "id": "negash-resort-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2000,
        "availableCount": 6
      },
      {
        "id": "negash-resort-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2700,
        "availableCount": 3
      },
      {
        "id": "negash-resort-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 3500,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "woliso-belay-hotel",
    "name": "Woliso Belay Hotel",
    "regionId": "oromia",
    "destinationIds": [
      "wenchi"
    ],
    "description": "Comfortable accommodation near Wenchi Crater Lake, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1200 birr",
    "minPriceEtb": 1200,
    "maxPriceEtb": 1200,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/blue-nile-falls.jpg"
    ],
    "rooms": [
      {
        "id": "woliso-belay-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1200,
        "availableCount": 6
      },
      {
        "id": "woliso-belay-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 1620,
        "availableCount": 3
      },
      {
        "id": "woliso-belay-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 2100,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "kanta-lodge",
    "name": "Kanta Lodge",
    "regionId": "southern",
    "destinationIds": [
      "konso"
    ],
    "description": "Comfortable accommodation near Konso Cultural Landscape, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1500–2500 birr",
    "minPriceEtb": 1500,
    "maxPriceEtb": 2500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/aksum-obelisks.jpg"
    ],
    "rooms": [
      {
        "id": "kanta-lodge-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1500,
        "availableCount": 6
      },
      {
        "id": "kanta-lodge-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2025,
        "availableCount": 3
      },
      {
        "id": "kanta-lodge-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 2625,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "konso-korebta-lodge",
    "name": "Konso Korebta Lodge",
    "regionId": "southern",
    "destinationIds": [
      "konso"
    ],
    "description": "Comfortable accommodation near Konso Cultural Landscape, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1200–2000 birr",
    "minPriceEtb": 1200,
    "maxPriceEtb": 2000,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/aksum-obelisks.jpg"
    ],
    "rooms": [
      {
        "id": "konso-korebta-lodge-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1200,
        "availableCount": 6
      },
      {
        "id": "konso-korebta-lodge-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 1620,
        "availableCount": 3
      },
      {
        "id": "konso-korebta-lodge-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 2100,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "st-mary-hotel",
    "name": "St. Mary Hotel",
    "regionId": "southern",
    "destinationIds": [
      "konso"
    ],
    "description": "Comfortable accommodation near Konso Cultural Landscape, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "500–1000 birr",
    "minPriceEtb": 500,
    "maxPriceEtb": 1000,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/aksum-obelisks.jpg"
    ],
    "rooms": [
      {
        "id": "st-mary-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 500,
        "availableCount": 6
      },
      {
        "id": "st-mary-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 675,
        "availableCount": 3
      },
      {
        "id": "st-mary-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 875,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "aksum-yeha-hotel",
    "name": "Aksum Yeha Hotel",
    "regionId": "tigray",
    "destinationIds": [
      "debredamo"
    ],
    "description": "Comfortable accommodation near Debre Damo Monastery, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1500–2500 birr",
    "minPriceEtb": 1500,
    "maxPriceEtb": 2500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/lalibela-churches.jpg"
    ],
    "rooms": [
      {
        "id": "aksum-yeha-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1500,
        "availableCount": 6
      },
      {
        "id": "aksum-yeha-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2025,
        "availableCount": 3
      },
      {
        "id": "aksum-yeha-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 2625,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "sabean-international-hotel",
    "name": "Sabean International Hotel",
    "regionId": "tigray",
    "destinationIds": [
      "debredamo"
    ],
    "description": "Comfortable accommodation near Debre Damo Monastery, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2000–3000 birr",
    "minPriceEtb": 2000,
    "maxPriceEtb": 3000,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/lalibela-churches.jpg"
    ],
    "rooms": [
      {
        "id": "sabean-international-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2000,
        "availableCount": 6
      },
      {
        "id": "sabean-international-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2700,
        "availableCount": 3
      },
      {
        "id": "sabean-international-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 3500,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "agamos-hotel",
    "name": "Agamos Hotel",
    "regionId": "tigray",
    "destinationIds": [
      "debredamo"
    ],
    "description": "Comfortable accommodation near Debre Damo Monastery, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1200-1700 birr",
    "minPriceEtb": 1200,
    "maxPriceEtb": 1700,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/lalibela-churches.jpg"
    ],
    "rooms": [
      {
        "id": "agamos-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1200,
        "availableCount": 6
      },
      {
        "id": "agamos-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 1620,
        "availableCount": 3
      },
      {
        "id": "agamos-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 2100,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "sabean-international-hotel-aksum",
    "name": "Sabean International Hotel (Aksum)",
    "regionId": "tigray",
    "destinationIds": [
      "yeha"
    ],
    "description": "Comfortable accommodation near Yeha Temple, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2000–3000 birr",
    "minPriceEtb": 2000,
    "maxPriceEtb": 3000,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/aksum-obelisks.jpg"
    ],
    "rooms": [
      {
        "id": "sabean-international-hotel-aksum-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2000,
        "availableCount": 6
      },
      {
        "id": "sabean-international-hotel-aksum-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2700,
        "availableCount": 3
      },
      {
        "id": "sabean-international-hotel-aksum-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 3500,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "yeha-hotel-axum",
    "name": "Yeha Hotel Axum",
    "regionId": "tigray",
    "destinationIds": [
      "yeha"
    ],
    "description": "Comfortable accommodation near Yeha Temple, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1500–2500 birr",
    "minPriceEtb": 1500,
    "maxPriceEtb": 2500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/aksum-obelisks.jpg"
    ],
    "rooms": [
      {
        "id": "yeha-hotel-axum-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1500,
        "availableCount": 6
      },
      {
        "id": "yeha-hotel-axum-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2025,
        "availableCount": 3
      },
      {
        "id": "yeha-hotel-axum-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 2625,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "yared-zema-hotel",
    "name": "Yared Zema Hotel",
    "regionId": "tigray",
    "destinationIds": [
      "yeha"
    ],
    "description": "Comfortable accommodation near Yeha Temple, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1000–1200 birr",
    "minPriceEtb": 1000,
    "maxPriceEtb": 1200,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/aksum-obelisks.jpg"
    ],
    "rooms": [
      {
        "id": "yared-zema-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1000,
        "availableCount": 6
      },
      {
        "id": "yared-zema-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 1350,
        "availableCount": 3
      },
      {
        "id": "yared-zema-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 1750,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "gheralta-lodge",
    "name": "Gheralta Lodge",
    "regionId": "tigray",
    "destinationIds": [
      "abunayemata",
      "kartarockchurches",
      "gheraltamountains"
    ],
    "description": "Comfortable accommodation near Abuna Yemata Guh, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2500–5000 birr",
    "minPriceEtb": 2500,
    "maxPriceEtb": 5000,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/lalibela-churches.jpg"
    ],
    "rooms": [
      {
        "id": "gheralta-lodge-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2500,
        "availableCount": 6
      },
      {
        "id": "gheralta-lodge-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 3375,
        "availableCount": 3
      },
      {
        "id": "gheralta-lodge-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 4375,
        "availableCount": 2
      }
    ],
    "isFeatured": true,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "vision-hotel",
    "name": "Vision Hotel",
    "regionId": "tigray",
    "destinationIds": [
      "abunayemata"
    ],
    "description": "Comfortable accommodation near Abuna Yemata Guh, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1200–2500 birr",
    "minPriceEtb": 1200,
    "maxPriceEtb": 2500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/lalibela-churches.jpg"
    ],
    "rooms": [
      {
        "id": "vision-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1200,
        "availableCount": 6
      },
      {
        "id": "vision-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 1620,
        "availableCount": 3
      },
      {
        "id": "vision-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 2100,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "local-guest-houses-in-hawzen",
    "name": "Local guest houses in Hawzen",
    "regionId": "tigray",
    "destinationIds": [
      "abunayemata"
    ],
    "description": "Comfortable accommodation near Abuna Yemata Guh, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "800–1500 birr",
    "minPriceEtb": 800,
    "maxPriceEtb": 1500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/lalibela-churches.jpg"
    ],
    "rooms": [
      {
        "id": "local-guest-houses-in-hawzen-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 800,
        "availableCount": 6
      },
      {
        "id": "local-guest-houses-in-hawzen-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 1080,
        "availableCount": 3
      },
      {
        "id": "local-guest-houses-in-hawzen-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 1400,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "guassa-community-lodge",
    "name": "Guassa Community Lodge",
    "regionId": "amhara",
    "destinationIds": [
      "guassa"
    ],
    "description": "Comfortable accommodation near Guassa Community Conservation Area, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "800–1500 birr",
    "minPriceEtb": 800,
    "maxPriceEtb": 1500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/simien-mountains.jpg"
    ],
    "rooms": [
      {
        "id": "guassa-community-lodge-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 800,
        "availableCount": 6
      },
      {
        "id": "guassa-community-lodge-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 1080,
        "availableCount": 3
      },
      {
        "id": "guassa-community-lodge-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 1400,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "mehal-meda-guest-house",
    "name": "Mehal Meda Guest House",
    "regionId": "amhara",
    "destinationIds": [
      "guassa"
    ],
    "description": "Comfortable accommodation near Guassa Community Conservation Area, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "500–1200 birr",
    "minPriceEtb": 500,
    "maxPriceEtb": 1200,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/simien-mountains.jpg"
    ],
    "rooms": [
      {
        "id": "mehal-meda-guest-house-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 500,
        "availableCount": 6
      },
      {
        "id": "mehal-meda-guest-house-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 675,
        "availableCount": 3
      },
      {
        "id": "mehal-meda-guest-house-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 875,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "local-homestays-guassa-community-conservation-area",
    "name": "Local homestays (Guassa Community Conservation Area)",
    "regionId": "amhara",
    "destinationIds": [
      "guassa"
    ],
    "description": "Comfortable accommodation near Guassa Community Conservation Area, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "300–800 birr",
    "minPriceEtb": 300,
    "maxPriceEtb": 800,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/simien-mountains.jpg"
    ],
    "rooms": [
      {
        "id": "local-homestays-guassa-community-conservation-area-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 300,
        "availableCount": 6
      },
      {
        "id": "local-homestays-guassa-community-conservation-area-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 405,
        "availableCount": 3
      },
      {
        "id": "local-homestays-guassa-community-conservation-area-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 525,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "chebera-lodge",
    "name": "Chebera Lodge",
    "regionId": "southern",
    "destinationIds": [
      "cheberachurchura"
    ],
    "description": "Comfortable accommodation near Chebera Churchura National Park, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1500–2500 birr",
    "minPriceEtb": 1500,
    "maxPriceEtb": 2500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/simien-mountains.jpg"
    ],
    "rooms": [
      {
        "id": "chebera-lodge-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1500,
        "availableCount": 6
      },
      {
        "id": "chebera-lodge-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2025,
        "availableCount": 3
      },
      {
        "id": "chebera-lodge-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 2625,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "arba-minch-eco-lodge",
    "name": "Arba Minch Eco-Lodge",
    "regionId": "southern",
    "destinationIds": [
      "cheberachurchura"
    ],
    "description": "Comfortable accommodation near Chebera Churchura National Park, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2000–3000 birr",
    "minPriceEtb": 2000,
    "maxPriceEtb": 3000,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/simien-mountains.jpg"
    ],
    "rooms": [
      {
        "id": "arba-minch-eco-lodge-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2000,
        "availableCount": 6
      },
      {
        "id": "arba-minch-eco-lodge-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2700,
        "availableCount": 3
      },
      {
        "id": "arba-minch-eco-lodge-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 3500,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "local-guest-houses-in-arba-minch",
    "name": "Local guest houses in Arba Minch",
    "regionId": "southern",
    "destinationIds": [
      "cheberachurchura"
    ],
    "description": "Comfortable accommodation near Chebera Churchura National Park, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "500–1200 birr",
    "minPriceEtb": 500,
    "maxPriceEtb": 1200,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/simien-mountains.jpg"
    ],
    "rooms": [
      {
        "id": "local-guest-houses-in-arba-minch-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 500,
        "availableCount": 6
      },
      {
        "id": "local-guest-houses-in-arba-minch-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 675,
        "availableCount": 3
      },
      {
        "id": "local-guest-houses-in-arba-minch-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 875,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "bishoftu-lodge",
    "name": "Bishoftu Lodge",
    "regionId": "oromia",
    "destinationIds": [
      "zuqualla"
    ],
    "description": "Comfortable accommodation near Mount Zuqualla, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1500–2500 birr",
    "minPriceEtb": 1500,
    "maxPriceEtb": 2500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/blue-nile-falls.jpg"
    ],
    "rooms": [
      {
        "id": "bishoftu-lodge-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1500,
        "availableCount": 6
      },
      {
        "id": "bishoftu-lodge-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2025,
        "availableCount": 3
      },
      {
        "id": "bishoftu-lodge-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 2625,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "melka-hotel-bishoftu",
    "name": "Melka Hotel (Bishoftu)",
    "regionId": "oromia",
    "destinationIds": [
      "zuqualla"
    ],
    "description": "Comfortable accommodation near Mount Zuqualla, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1000–2000 birr",
    "minPriceEtb": 1000,
    "maxPriceEtb": 2000,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/blue-nile-falls.jpg"
    ],
    "rooms": [
      {
        "id": "melka-hotel-bishoftu-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1000,
        "availableCount": 6
      },
      {
        "id": "melka-hotel-bishoftu-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 1350,
        "availableCount": 3
      },
      {
        "id": "melka-hotel-bishoftu-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 1750,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "local-guest-houses-in-bishoftu",
    "name": "Local guest houses in Bishoftu",
    "regionId": "oromia",
    "destinationIds": [
      "zuqualla"
    ],
    "description": "Comfortable accommodation near Mount Zuqualla, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "500–1200 birr",
    "minPriceEtb": 500,
    "maxPriceEtb": 1200,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/blue-nile-falls.jpg"
    ],
    "rooms": [
      {
        "id": "local-guest-houses-in-bishoftu-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 500,
        "availableCount": 6
      },
      {
        "id": "local-guest-houses-in-bishoftu-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 675,
        "availableCount": 3
      },
      {
        "id": "local-guest-houses-in-bishoftu-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 875,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "jinka-lodge",
    "name": "Jinka Lodge",
    "regionId": "southern",
    "destinationIds": [
      "mago"
    ],
    "description": "Comfortable accommodation near Mago National Park, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2000–3500 birr",
    "minPriceEtb": 2000,
    "maxPriceEtb": 3500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/harar-jugol.jpg"
    ],
    "rooms": [
      {
        "id": "jinka-lodge-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2000,
        "availableCount": 6
      },
      {
        "id": "jinka-lodge-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2700,
        "availableCount": 3
      },
      {
        "id": "jinka-lodge-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 3500,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "local-guest-houses-in-jinka",
    "name": "Local guest houses in Jinka",
    "regionId": "southern",
    "destinationIds": [
      "mago"
    ],
    "description": "Comfortable accommodation near Mago National Park, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "800–1200 birr",
    "minPriceEtb": 800,
    "maxPriceEtb": 1200,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/harar-jugol.jpg"
    ],
    "rooms": [
      {
        "id": "local-guest-houses-in-jinka-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 800,
        "availableCount": 6
      },
      {
        "id": "local-guest-houses-in-jinka-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 1080,
        "availableCount": 3
      },
      {
        "id": "local-guest-houses-in-jinka-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 1400,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "eco-lodges-around-mago-park",
    "name": "Eco-lodges around Mago Park",
    "regionId": "southern",
    "destinationIds": [
      "mago"
    ],
    "description": "Comfortable accommodation near Mago National Park, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1500–3000 birr",
    "minPriceEtb": 1500,
    "maxPriceEtb": 3000,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/harar-jugol.jpg"
    ],
    "rooms": [
      {
        "id": "eco-lodges-around-mago-park-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1500,
        "availableCount": 6
      },
      {
        "id": "eco-lodges-around-mago-park-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2025,
        "availableCount": 3
      },
      {
        "id": "eco-lodges-around-mago-park-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 2625,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "omo-safari-lodge",
    "name": "Omo Safari Lodge",
    "regionId": "southern",
    "destinationIds": [
      "omo"
    ],
    "description": "Comfortable accommodation near Omo National Park, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2500–4000 birr",
    "minPriceEtb": 2500,
    "maxPriceEtb": 4000,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/harar-jugol.jpg"
    ],
    "rooms": [
      {
        "id": "omo-safari-lodge-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2500,
        "availableCount": 6
      },
      {
        "id": "omo-safari-lodge-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 3375,
        "availableCount": 3
      },
      {
        "id": "omo-safari-lodge-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 4375,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "turmi-eco-lodge",
    "name": "Turmi Eco-Lodge",
    "regionId": "southern",
    "destinationIds": [
      "omo"
    ],
    "description": "Comfortable accommodation near Omo National Park, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1800–3000 birr",
    "minPriceEtb": 1800,
    "maxPriceEtb": 3000,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/harar-jugol.jpg"
    ],
    "rooms": [
      {
        "id": "turmi-eco-lodge-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1800,
        "availableCount": 6
      },
      {
        "id": "turmi-eco-lodge-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2430,
        "availableCount": 3
      },
      {
        "id": "turmi-eco-lodge-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 3150,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "local-guest-houses-in-turmi",
    "name": "Local guest houses in Turmi",
    "regionId": "southern",
    "destinationIds": [
      "omo"
    ],
    "description": "Comfortable accommodation near Omo National Park, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "800–1500 birr",
    "minPriceEtb": 800,
    "maxPriceEtb": 1500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/harar-jugol.jpg"
    ],
    "rooms": [
      {
        "id": "local-guest-houses-in-turmi-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 800,
        "availableCount": 6
      },
      {
        "id": "local-guest-houses-in-turmi-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 1080,
        "availableCount": 3
      },
      {
        "id": "local-guest-houses-in-turmi-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 1400,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "babile-guest-house",
    "name": "Babile Guest House",
    "regionId": "somali",
    "destinationIds": [
      "babile"
    ],
    "description": "Comfortable accommodation near Babile Elephant Sanctuary, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1200–2000 birr",
    "minPriceEtb": 1200,
    "maxPriceEtb": 2000,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/danakil-depression.jpg"
    ],
    "rooms": [
      {
        "id": "babile-guest-house-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1200,
        "availableCount": 6
      },
      {
        "id": "babile-guest-house-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 1620,
        "availableCount": 3
      },
      {
        "id": "babile-guest-house-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 2100,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "dire-dawa-hotel",
    "name": "Dire Dawa Hotel",
    "regionId": "somali",
    "destinationIds": [
      "babile"
    ],
    "description": "Comfortable accommodation near Babile Elephant Sanctuary, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1500–2500 birr",
    "minPriceEtb": 1500,
    "maxPriceEtb": 2500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/danakil-depression.jpg"
    ],
    "rooms": [
      {
        "id": "dire-dawa-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1500,
        "availableCount": 6
      },
      {
        "id": "dire-dawa-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2025,
        "availableCount": 3
      },
      {
        "id": "dire-dawa-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 2625,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "local-eco-lodges-near-babile",
    "name": "Local eco-lodges near Babile",
    "regionId": "somali",
    "destinationIds": [
      "babile"
    ],
    "description": "Comfortable accommodation near Babile Elephant Sanctuary, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "800–1500 birr",
    "minPriceEtb": 800,
    "maxPriceEtb": 1500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/danakil-depression.jpg"
    ],
    "rooms": [
      {
        "id": "local-eco-lodges-near-babile-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 800,
        "availableCount": 6
      },
      {
        "id": "local-eco-lodges-near-babile-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 1080,
        "availableCount": 3
      },
      {
        "id": "local-eco-lodges-near-babile-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 1400,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "wolkite-guest-house",
    "name": "Wolkite Guest House",
    "regionId": "southern",
    "destinationIds": [
      "tiya"
    ],
    "description": "Comfortable accommodation near Tiya Stelae Field, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "700–1200 birr",
    "minPriceEtb": 700,
    "maxPriceEtb": 1200,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/aksum-obelisks.jpg"
    ],
    "rooms": [
      {
        "id": "wolkite-guest-house-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 700,
        "availableCount": 6
      },
      {
        "id": "wolkite-guest-house-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 945,
        "availableCount": 3
      },
      {
        "id": "wolkite-guest-house-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 1225,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "butajira-hotel",
    "name": "Butajira Hotel",
    "regionId": "southern",
    "destinationIds": [
      "tiya"
    ],
    "description": "Comfortable accommodation near Tiya Stelae Field, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1200–2000 birr",
    "minPriceEtb": 1200,
    "maxPriceEtb": 2000,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/aksum-obelisks.jpg"
    ],
    "rooms": [
      {
        "id": "butajira-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1200,
        "availableCount": 6
      },
      {
        "id": "butajira-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 1620,
        "availableCount": 3
      },
      {
        "id": "butajira-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 2100,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "local-homestays-near-tiya",
    "name": "Local homestays near Tiya",
    "regionId": "southern",
    "destinationIds": [
      "tiya"
    ],
    "description": "Comfortable accommodation near Tiya Stelae Field, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "500–1000 birr",
    "minPriceEtb": 500,
    "maxPriceEtb": 1000,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/aksum-obelisks.jpg"
    ],
    "rooms": [
      {
        "id": "local-homestays-near-tiya-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 500,
        "availableCount": 6
      },
      {
        "id": "local-homestays-near-tiya-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 675,
        "availableCount": 3
      },
      {
        "id": "local-homestays-near-tiya-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 875,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "sabana-beach-resort",
    "name": "Sabana Beach Resort",
    "regionId": "oromia",
    "destinationIds": [
      "lakelangano"
    ],
    "description": "Comfortable accommodation near Lake Langano, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "3000-6000 birr",
    "minPriceEtb": 3000,
    "maxPriceEtb": 6000,
    "rating": 4.3,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/blue-nile-falls.jpg"
    ],
    "rooms": [
      {
        "id": "sabana-beach-resort-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 3000,
        "availableCount": 6
      },
      {
        "id": "sabana-beach-resort-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 4050,
        "availableCount": 3
      },
      {
        "id": "sabana-beach-resort-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 5250,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "langano-bekele-mola-hotel",
    "name": "Langano Bekele Mola Hotel",
    "regionId": "oromia",
    "destinationIds": [
      "lakelangano"
    ],
    "description": "Comfortable accommodation near Lake Langano, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1500–3000 birr",
    "minPriceEtb": 1500,
    "maxPriceEtb": 3000,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/blue-nile-falls.jpg"
    ],
    "rooms": [
      {
        "id": "langano-bekele-mola-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1500,
        "availableCount": 6
      },
      {
        "id": "langano-bekele-mola-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2025,
        "availableCount": 3
      },
      {
        "id": "langano-bekele-mola-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 2625,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "haile-resort-shashamane",
    "name": "Haile Resort (Shashamane)",
    "regionId": "oromia",
    "destinationIds": [
      "lakelangano"
    ],
    "description": "Comfortable accommodation near Lake Langano, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2500–4500 birr",
    "minPriceEtb": 2500,
    "maxPriceEtb": 4500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/blue-nile-falls.jpg"
    ],
    "rooms": [
      {
        "id": "haile-resort-shashamane-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2500,
        "availableCount": 6
      },
      {
        "id": "haile-resort-shashamane-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 3375,
        "availableCount": 3
      },
      {
        "id": "haile-resort-shashamane-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 4375,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "debark-guest-houses",
    "name": "Debark Guest Houses",
    "regionId": "amhara",
    "destinationIds": [
      "rasdashen"
    ],
    "description": "Comfortable accommodation near Mount Ras Dashen, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "500–1500 birr",
    "minPriceEtb": 500,
    "maxPriceEtb": 1500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/simien-mountains.jpg"
    ],
    "rooms": [
      {
        "id": "debark-guest-houses-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 500,
        "availableCount": 6
      },
      {
        "id": "debark-guest-houses-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 675,
        "availableCount": 3
      },
      {
        "id": "debark-guest-houses-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 875,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "wukro-chirkos-hotel",
    "name": "Wukro Chirkos Hotel",
    "regionId": "tigray",
    "destinationIds": [
      "alnejashi"
    ],
    "description": "Comfortable accommodation near Al-Nejashi Mosque, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "800–1500 birr",
    "minPriceEtb": 800,
    "maxPriceEtb": 1500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/gondar-castle.jpg"
    ],
    "rooms": [
      {
        "id": "wukro-chirkos-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 800,
        "availableCount": 6
      },
      {
        "id": "wukro-chirkos-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 1080,
        "availableCount": 3
      },
      {
        "id": "wukro-chirkos-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 1400,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "axum-sabean-hotel",
    "name": "Axum Sabean Hotel",
    "regionId": "tigray",
    "destinationIds": [
      "alnejashi"
    ],
    "description": "Comfortable accommodation near Al-Nejashi Mosque, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2000–3000 birr",
    "minPriceEtb": 2000,
    "maxPriceEtb": 3000,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/gondar-castle.jpg"
    ],
    "rooms": [
      {
        "id": "axum-sabean-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2000,
        "availableCount": 6
      },
      {
        "id": "axum-sabean-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2700,
        "availableCount": 3
      },
      {
        "id": "axum-sabean-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 3500,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "local-wukro-guest-houses",
    "name": "Local Wukro Guest Houses",
    "regionId": "tigray",
    "destinationIds": [
      "alnejashi"
    ],
    "description": "Comfortable accommodation near Al-Nejashi Mosque, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "400–900 birr",
    "minPriceEtb": 400,
    "maxPriceEtb": 900,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/gondar-castle.jpg"
    ],
    "rooms": [
      {
        "id": "local-wukro-guest-houses-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 400,
        "availableCount": 6
      },
      {
        "id": "local-wukro-guest-houses-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 540,
        "availableCount": 3
      },
      {
        "id": "local-wukro-guest-houses-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 700,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "haile-resort-hawassa",
    "name": "Haile Resort Hawassa",
    "regionId": "sidama",
    "destinationIds": [
      "awasafishmarket",
      "yirgalem",
      "hawassa"
    ],
    "description": "Comfortable accommodation near Awasa Fish Market, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "3000–7000 birr",
    "minPriceEtb": 3000,
    "maxPriceEtb": 7000,
    "rating": 4.3,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/harar-jugol.jpg"
    ],
    "rooms": [
      {
        "id": "haile-resort-hawassa-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 3000,
        "availableCount": 6
      },
      {
        "id": "haile-resort-hawassa-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 4050,
        "availableCount": 3
      },
      {
        "id": "haile-resort-hawassa-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 5250,
        "availableCount": 2
      }
    ],
    "isFeatured": true,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "lewi-resort",
    "name": "Lewi Resort",
    "regionId": "sidama",
    "destinationIds": [
      "awasafishmarket"
    ],
    "description": "Comfortable accommodation near Awasa Fish Market, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2500–5000 birr",
    "minPriceEtb": 2500,
    "maxPriceEtb": 5000,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/harar-jugol.jpg"
    ],
    "rooms": [
      {
        "id": "lewi-resort-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2500,
        "availableCount": 6
      },
      {
        "id": "lewi-resort-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 3375,
        "availableCount": 3
      },
      {
        "id": "lewi-resort-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 4375,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "ker-awassa-hotel",
    "name": "Ker Awassa Hotel",
    "regionId": "sidama",
    "destinationIds": [
      "awasafishmarket"
    ],
    "description": "Comfortable accommodation near Awasa Fish Market, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1500–3000 birr",
    "minPriceEtb": 1500,
    "maxPriceEtb": 3000,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/harar-jugol.jpg"
    ],
    "rooms": [
      {
        "id": "ker-awassa-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1500,
        "availableCount": 6
      },
      {
        "id": "ker-awassa-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2025,
        "availableCount": 3
      },
      {
        "id": "ker-awassa-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 2625,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "vision-hotel-hawzen",
    "name": "Vision Hotel (Hawzen)",
    "regionId": "tigray",
    "destinationIds": [
      "kartarockchurches",
      "gheraltamountains"
    ],
    "description": "Comfortable accommodation near Karta Rock-Hewn Churches, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1200–2500 birr",
    "minPriceEtb": 1200,
    "maxPriceEtb": 2500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/lalibela-churches.jpg"
    ],
    "rooms": [
      {
        "id": "vision-hotel-hawzen-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1200,
        "availableCount": 6
      },
      {
        "id": "vision-hotel-hawzen-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 1620,
        "availableCount": 3
      },
      {
        "id": "vision-hotel-hawzen-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 2100,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "local-homestays-karta-rock-hewn-churches",
    "name": "Local Homestays (Karta Rock-Hewn Churches)",
    "regionId": "tigray",
    "destinationIds": [
      "kartarockchurches"
    ],
    "description": "Comfortable accommodation near Karta Rock-Hewn Churches, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "600–1200 birr",
    "minPriceEtb": 600,
    "maxPriceEtb": 1200,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/lalibela-churches.jpg"
    ],
    "rooms": [
      {
        "id": "local-homestays-karta-rock-hewn-churches-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 600,
        "availableCount": 6
      },
      {
        "id": "local-homestays-karta-rock-hewn-churches-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 810,
        "availableCount": 3
      },
      {
        "id": "local-homestays-karta-rock-hewn-churches-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 1050,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "robe-rahwa-hotel",
    "name": "Robe Rahwa Hotel",
    "regionId": "oromia",
    "destinationIds": [
      "sheikhhussein"
    ],
    "description": "Comfortable accommodation near Sheikh Hussein Shrine, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1500–3000 birr",
    "minPriceEtb": 1500,
    "maxPriceEtb": 3000,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/gondar-castle.jpg"
    ],
    "rooms": [
      {
        "id": "robe-rahwa-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1500,
        "availableCount": 6
      },
      {
        "id": "robe-rahwa-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2025,
        "availableCount": 3
      },
      {
        "id": "robe-rahwa-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 2625,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "local-guest-houses-sheikh-hussein-shrine",
    "name": "Local Guest Houses (Sheikh Hussein Shrine)",
    "regionId": "oromia",
    "destinationIds": [
      "sheikhhussein"
    ],
    "description": "Comfortable accommodation near Sheikh Hussein Shrine, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "500–1200 birr",
    "minPriceEtb": 500,
    "maxPriceEtb": 1200,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/gondar-castle.jpg"
    ],
    "rooms": [
      {
        "id": "local-guest-houses-sheikh-hussein-shrine-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 500,
        "availableCount": 6
      },
      {
        "id": "local-guest-houses-sheikh-hussein-shrine-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 675,
        "availableCount": 3
      },
      {
        "id": "local-guest-houses-sheikh-hussein-shrine-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 875,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "aregash-lodge",
    "name": "Aregash Lodge",
    "regionId": "sidama",
    "destinationIds": [
      "yirgalem"
    ],
    "description": "Comfortable accommodation near Yirgalem Forest, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "3000–6000 birr",
    "minPriceEtb": 3000,
    "maxPriceEtb": 6000,
    "rating": 4.3,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/simien-mountains.jpg"
    ],
    "rooms": [
      {
        "id": "aregash-lodge-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 3000,
        "availableCount": 6
      },
      {
        "id": "aregash-lodge-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 4050,
        "availableCount": 3
      },
      {
        "id": "aregash-lodge-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 5250,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "local-guest-houses-yirgalem-forest",
    "name": "Local Guest Houses (Yirgalem Forest)",
    "regionId": "sidama",
    "destinationIds": [
      "yirgalem"
    ],
    "description": "Comfortable accommodation near Yirgalem Forest, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "500–1500 birr",
    "minPriceEtb": 500,
    "maxPriceEtb": 1500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/simien-mountains.jpg"
    ],
    "rooms": [
      {
        "id": "local-guest-houses-yirgalem-forest-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 500,
        "availableCount": 6
      },
      {
        "id": "local-guest-houses-yirgalem-forest-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 675,
        "availableCount": 3
      },
      {
        "id": "local-guest-houses-yirgalem-forest-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 875,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "bekoji-hotel",
    "name": "Bekoji Hotel",
    "regionId": "oromia",
    "destinationIds": [
      "arsimountains"
    ],
    "description": "Comfortable accommodation near Arsi Mountains, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "800–1500 birr",
    "minPriceEtb": 800,
    "maxPriceEtb": 1500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/simien-mountains.jpg"
    ],
    "rooms": [
      {
        "id": "bekoji-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 800,
        "availableCount": 6
      },
      {
        "id": "bekoji-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 1080,
        "availableCount": 3
      },
      {
        "id": "bekoji-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 1400,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "assela-town-hotels",
    "name": "Assela Town Hotels",
    "regionId": "oromia",
    "destinationIds": [
      "arsimountains"
    ],
    "description": "Comfortable accommodation near Arsi Mountains, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "500–1200 birr",
    "minPriceEtb": 500,
    "maxPriceEtb": 1200,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/simien-mountains.jpg"
    ],
    "rooms": [
      {
        "id": "assela-town-hotels-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 500,
        "availableCount": 6
      },
      {
        "id": "assela-town-hotels-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 675,
        "availableCount": 3
      },
      {
        "id": "assela-town-hotels-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 875,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "local-eco-camps",
    "name": "Local Eco-Camps",
    "regionId": "oromia",
    "destinationIds": [
      "arsimountains"
    ],
    "description": "Comfortable accommodation near Arsi Mountains, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "300–800 birr",
    "minPriceEtb": 300,
    "maxPriceEtb": 800,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/simien-mountains.jpg"
    ],
    "rooms": [
      {
        "id": "local-eco-camps-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 300,
        "availableCount": 6
      },
      {
        "id": "local-eco-camps-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 405,
        "availableCount": 3
      },
      {
        "id": "local-eco-camps-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 525,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "metehara-safari-lodge",
    "name": "Metehara Safari Lodge",
    "regionId": "oromia",
    "destinationIds": [
      "fentale"
    ],
    "description": "Comfortable accommodation near Fentale Volcano, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1500–3500 birr",
    "minPriceEtb": 1500,
    "maxPriceEtb": 3500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/danakil-depression.jpg"
    ],
    "rooms": [
      {
        "id": "metehara-safari-lodge-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1500,
        "availableCount": 6
      },
      {
        "id": "metehara-safari-lodge-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2025,
        "availableCount": 3
      },
      {
        "id": "metehara-safari-lodge-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 2625,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "local-guest-houses-fentale-volcano",
    "name": "Local Guest Houses (Fentale Volcano)",
    "regionId": "oromia",
    "destinationIds": [
      "fentale"
    ],
    "description": "Comfortable accommodation near Fentale Volcano, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "500–1200 birr",
    "minPriceEtb": 500,
    "maxPriceEtb": 1200,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/danakil-depression.jpg"
    ],
    "rooms": [
      {
        "id": "local-guest-houses-fentale-volcano-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 500,
        "availableCount": 6
      },
      {
        "id": "local-guest-houses-fentale-volcano-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 675,
        "availableCount": 3
      },
      {
        "id": "local-guest-houses-fentale-volcano-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 875,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "kality-addis-hotels",
    "name": "Kality Addis Hotels",
    "regionId": "oromia",
    "destinationIds": [
      "melkakunture"
    ],
    "description": "Comfortable accommodation near Melka Kunture, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1500–3000 birr",
    "minPriceEtb": 1500,
    "maxPriceEtb": 3000,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/aksum-obelisks.jpg"
    ],
    "rooms": [
      {
        "id": "kality-addis-hotels-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1500,
        "availableCount": 6
      },
      {
        "id": "kality-addis-hotels-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2025,
        "availableCount": 3
      },
      {
        "id": "kality-addis-hotels-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 2625,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "akaki-guest-houses",
    "name": "Akaki Guest Houses",
    "regionId": "oromia",
    "destinationIds": [
      "melkakunture"
    ],
    "description": "Comfortable accommodation near Melka Kunture, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "600–1500 birr",
    "minPriceEtb": 600,
    "maxPriceEtb": 1500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/aksum-obelisks.jpg"
    ],
    "rooms": [
      {
        "id": "akaki-guest-houses-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 600,
        "availableCount": 6
      },
      {
        "id": "akaki-guest-houses-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 810,
        "availableCount": 3
      },
      {
        "id": "akaki-guest-houses-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 1050,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "local-lodges-near-awash",
    "name": "Local Lodges near Awash",
    "regionId": "oromia",
    "destinationIds": [
      "melkakunture"
    ],
    "description": "Comfortable accommodation near Melka Kunture, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "800–2000 birr",
    "minPriceEtb": 800,
    "maxPriceEtb": 2000,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/aksum-obelisks.jpg"
    ],
    "rooms": [
      {
        "id": "local-lodges-near-awash-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 800,
        "availableCount": 6
      },
      {
        "id": "local-lodges-near-awash-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 1080,
        "availableCount": 3
      },
      {
        "id": "local-lodges-near-awash-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 1400,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "adulala-resort",
    "name": "Adulala Resort",
    "regionId": "oromia",
    "destinationIds": [
      "addadimariam"
    ],
    "description": "Comfortable accommodation near Addadi Mariam, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "3000–6000 birr",
    "minPriceEtb": 3000,
    "maxPriceEtb": 6000,
    "rating": 4.3,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/lalibela-churches.jpg"
    ],
    "rooms": [
      {
        "id": "adulala-resort-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 3000,
        "availableCount": 6
      },
      {
        "id": "adulala-resort-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 4050,
        "availableCount": 3
      },
      {
        "id": "adulala-resort-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 5250,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "bishoftu-resorts",
    "name": "Bishoftu Resorts",
    "regionId": "oromia",
    "destinationIds": [
      "addadimariam"
    ],
    "description": "Comfortable accommodation near Addadi Mariam, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2000–5000 birr",
    "minPriceEtb": 2000,
    "maxPriceEtb": 5000,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/lalibela-churches.jpg"
    ],
    "rooms": [
      {
        "id": "bishoftu-resorts-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2000,
        "availableCount": 6
      },
      {
        "id": "bishoftu-resorts-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2700,
        "availableCount": 3
      },
      {
        "id": "bishoftu-resorts-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 3500,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "local-guest-houses-addadi-mariam",
    "name": "Local Guest Houses (Addadi Mariam)",
    "regionId": "oromia",
    "destinationIds": [
      "addadimariam"
    ],
    "description": "Comfortable accommodation near Addadi Mariam, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "600–1500 birr",
    "minPriceEtb": 600,
    "maxPriceEtb": 1500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/lalibela-churches.jpg"
    ],
    "rooms": [
      {
        "id": "local-guest-houses-addadi-mariam-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 600,
        "availableCount": 6
      },
      {
        "id": "local-guest-houses-addadi-mariam-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 810,
        "availableCount": 3
      },
      {
        "id": "local-guest-houses-addadi-mariam-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 1050,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "dire-dawa-samrat-hotel",
    "name": "Dire Dawa Samrat Hotel",
    "regionId": "diredawa",
    "destinationIds": [
      "diredawa"
    ],
    "description": "Comfortable accommodation near Dire Dawa, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2500 birr",
    "minPriceEtb": 2500,
    "maxPriceEtb": 2500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/harar-jugol.jpg"
    ],
    "rooms": [
      {
        "id": "dire-dawa-samrat-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2500,
        "availableCount": 6
      },
      {
        "id": "dire-dawa-samrat-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 3375,
        "availableCount": 3
      },
      {
        "id": "dire-dawa-samrat-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 4375,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "dd-palace-hotel",
    "name": "DD Palace Hotel",
    "regionId": "diredawa",
    "destinationIds": [
      "diredawa"
    ],
    "description": "Comfortable accommodation near Dire Dawa, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2200 birr",
    "minPriceEtb": 2200,
    "maxPriceEtb": 2200,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/harar-jugol.jpg"
    ],
    "rooms": [
      {
        "id": "dd-palace-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2200,
        "availableCount": 6
      },
      {
        "id": "dd-palace-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2970,
        "availableCount": 3
      },
      {
        "id": "dd-palace-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 3850,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "selam-hotel",
    "name": "Selam Hotel",
    "regionId": "diredawa",
    "destinationIds": [
      "diredawa"
    ],
    "description": "Comfortable accommodation near Dire Dawa, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1800 birr",
    "minPriceEtb": 1800,
    "maxPriceEtb": 1800,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/harar-jugol.jpg"
    ],
    "rooms": [
      {
        "id": "selam-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1800,
        "availableCount": 6
      },
      {
        "id": "selam-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2430,
        "availableCount": 3
      },
      {
        "id": "selam-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 3150,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "central-jimma-hotel",
    "name": "Central Jimma Hotel",
    "regionId": "oromia",
    "destinationIds": [
      "abajifar"
    ],
    "description": "Comfortable accommodation near Aba Jifar Palace, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2000 birr",
    "minPriceEtb": 2000,
    "maxPriceEtb": 2000,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/gondar-castle.jpg"
    ],
    "rooms": [
      {
        "id": "central-jimma-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2000,
        "availableCount": 6
      },
      {
        "id": "central-jimma-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2700,
        "availableCount": 3
      },
      {
        "id": "central-jimma-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 3500,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "shewa-jimma-hotel",
    "name": "Shewa Jimma Hotel",
    "regionId": "oromia",
    "destinationIds": [
      "abajifar"
    ],
    "description": "Comfortable accommodation near Aba Jifar Palace, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1800 birr",
    "minPriceEtb": 1800,
    "maxPriceEtb": 1800,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/gondar-castle.jpg"
    ],
    "rooms": [
      {
        "id": "shewa-jimma-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1800,
        "availableCount": 6
      },
      {
        "id": "shewa-jimma-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2430,
        "availableCount": 3
      },
      {
        "id": "shewa-jimma-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 3150,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "aba-jifar-lodge",
    "name": "Aba Jifar Lodge",
    "regionId": "oromia",
    "destinationIds": [
      "abajifar"
    ],
    "description": "Comfortable accommodation near Aba Jifar Palace, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2300 birr",
    "minPriceEtb": 2300,
    "maxPriceEtb": 2300,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/gondar-castle.jpg"
    ],
    "rooms": [
      {
        "id": "aba-jifar-lodge-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2300,
        "availableCount": 6
      },
      {
        "id": "aba-jifar-lodge-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 3105,
        "availableCount": 3
      },
      {
        "id": "aba-jifar-lodge-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 4025,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "eden-hotel",
    "name": "Eden Hotel",
    "regionId": "sidama",
    "destinationIds": [
      "hawassa"
    ],
    "description": "Comfortable accommodation near Hawassa, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2100 birr",
    "minPriceEtb": 2100,
    "maxPriceEtb": 2100,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/blue-nile-falls.jpg"
    ],
    "rooms": [
      {
        "id": "eden-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2100,
        "availableCount": 6
      },
      {
        "id": "eden-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2835,
        "availableCount": 3
      },
      {
        "id": "eden-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 3675,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "hawassa-lakeview-resort",
    "name": "Hawassa Lakeview Resort",
    "regionId": "sidama",
    "destinationIds": [
      "hawassa"
    ],
    "description": "Comfortable accommodation near Hawassa, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "3800 birr",
    "minPriceEtb": 3800,
    "maxPriceEtb": 3800,
    "rating": 4.3,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/blue-nile-falls.jpg"
    ],
    "rooms": [
      {
        "id": "hawassa-lakeview-resort-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 3800,
        "availableCount": 6
      },
      {
        "id": "hawassa-lakeview-resort-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 5130,
        "availableCount": 3
      },
      {
        "id": "hawassa-lakeview-resort-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 6650,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "kuriftu-resort-bishoftu",
    "name": "Kuriftu Resort Bishoftu",
    "regionId": "oromia",
    "destinationIds": [
      "bishoftu"
    ],
    "description": "Comfortable accommodation near Bishoftu, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "6000 birr",
    "minPriceEtb": 6000,
    "maxPriceEtb": 6000,
    "rating": 4.6,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/blue-nile-falls.jpg"
    ],
    "rooms": [
      {
        "id": "kuriftu-resort-bishoftu-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 6000,
        "availableCount": 6
      },
      {
        "id": "kuriftu-resort-bishoftu-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 8100,
        "availableCount": 3
      },
      {
        "id": "kuriftu-resort-bishoftu-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 10500,
        "availableCount": 2
      }
    ],
    "isFeatured": true,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "babogaya-resort",
    "name": "Babogaya Resort",
    "regionId": "oromia",
    "destinationIds": [
      "bishoftu"
    ],
    "description": "Comfortable accommodation near Bishoftu, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "3500 birr",
    "minPriceEtb": 3500,
    "maxPriceEtb": 3500,
    "rating": 4.3,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/blue-nile-falls.jpg"
    ],
    "rooms": [
      {
        "id": "babogaya-resort-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 3500,
        "availableCount": 6
      },
      {
        "id": "babogaya-resort-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 4725,
        "availableCount": 3
      },
      {
        "id": "babogaya-resort-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 6125,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "asham-africa-hotel",
    "name": "Asham Africa Hotel",
    "regionId": "oromia",
    "destinationIds": [
      "bishoftu"
    ],
    "description": "Comfortable accommodation near Bishoftu, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "3200 birr",
    "minPriceEtb": 3200,
    "maxPriceEtb": 3200,
    "rating": 4.3,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/blue-nile-falls.jpg"
    ],
    "rooms": [
      {
        "id": "asham-africa-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 3200,
        "availableCount": 6
      },
      {
        "id": "asham-africa-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 4320,
        "availableCount": 3
      },
      {
        "id": "asham-africa-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 5600,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "ethio-german-lodge",
    "name": "Ethio-German Lodge",
    "regionId": "oromia",
    "destinationIds": [
      "debrelibanos"
    ],
    "description": "Comfortable accommodation near Debre Libanos, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2000 birr",
    "minPriceEtb": 2000,
    "maxPriceEtb": 2000,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/lalibela-churches.jpg"
    ],
    "rooms": [
      {
        "id": "ethio-german-lodge-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2000,
        "availableCount": 6
      },
      {
        "id": "ethio-german-lodge-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2700,
        "availableCount": 3
      },
      {
        "id": "ethio-german-lodge-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 3500,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "debre-libanos-guest-house",
    "name": "Debre Libanos Guest House",
    "regionId": "oromia",
    "destinationIds": [
      "debrelibanos"
    ],
    "description": "Comfortable accommodation near Debre Libanos, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1500 birr",
    "minPriceEtb": 1500,
    "maxPriceEtb": 1500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/lalibela-churches.jpg"
    ],
    "rooms": [
      {
        "id": "debre-libanos-guest-house-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1500,
        "availableCount": 6
      },
      {
        "id": "debre-libanos-guest-house-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2025,
        "availableCount": 3
      },
      {
        "id": "debre-libanos-guest-house-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 2625,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "blue-nile-gorge-lodge",
    "name": "Blue Nile Gorge Lodge",
    "regionId": "oromia",
    "destinationIds": [
      "debrelibanos"
    ],
    "description": "Comfortable accommodation near Debre Libanos, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2500 birr",
    "minPriceEtb": 2500,
    "maxPriceEtb": 2500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/lalibela-churches.jpg"
    ],
    "rooms": [
      {
        "id": "blue-nile-gorge-lodge-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2500,
        "availableCount": 6
      },
      {
        "id": "blue-nile-gorge-lodge-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 3375,
        "availableCount": 3
      },
      {
        "id": "blue-nile-gorge-lodge-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 4375,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "red-sea-hotel",
    "name": "Red Sea Hotel",
    "regionId": "somali",
    "destinationIds": [
      "jijiga"
    ],
    "description": "Comfortable accommodation near Jijiga, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1800 birr",
    "minPriceEtb": 1800,
    "maxPriceEtb": 1800,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/danakil-depression.jpg"
    ],
    "rooms": [
      {
        "id": "red-sea-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1800,
        "availableCount": 6
      },
      {
        "id": "red-sea-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2430,
        "availableCount": 3
      },
      {
        "id": "red-sea-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 3150,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "jijiga-grand-hotel",
    "name": "Jijiga Grand Hotel",
    "regionId": "somali",
    "destinationIds": [
      "jijiga"
    ],
    "description": "Comfortable accommodation near Jijiga, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2500 birr",
    "minPriceEtb": 2500,
    "maxPriceEtb": 2500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/danakil-depression.jpg"
    ],
    "rooms": [
      {
        "id": "jijiga-grand-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2500,
        "availableCount": 6
      },
      {
        "id": "jijiga-grand-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 3375,
        "availableCount": 3
      },
      {
        "id": "jijiga-grand-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 4375,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "yam-hotel",
    "name": "Yam Hotel",
    "regionId": "somali",
    "destinationIds": [
      "jijiga"
    ],
    "description": "Comfortable accommodation near Jijiga, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2000 birr",
    "minPriceEtb": 2000,
    "maxPriceEtb": 2000,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/danakil-depression.jpg"
    ],
    "rooms": [
      {
        "id": "yam-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2000,
        "availableCount": 6
      },
      {
        "id": "yam-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2700,
        "availableCount": 3
      },
      {
        "id": "yam-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 3500,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "gambella-star-hotel",
    "name": "Gambella Star Hotel",
    "regionId": "gambella",
    "destinationIds": [
      "gambella"
    ],
    "description": "Comfortable accommodation near Gambella National Park, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1900 birr",
    "minPriceEtb": 1900,
    "maxPriceEtb": 1900,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/blue-nile-falls.jpg"
    ],
    "rooms": [
      {
        "id": "gambella-star-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1900,
        "availableCount": 6
      },
      {
        "id": "gambella-star-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2565,
        "availableCount": 3
      },
      {
        "id": "gambella-star-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 3325,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "grand-hotel-gambella",
    "name": "Grand Hotel Gambella",
    "regionId": "gambella",
    "destinationIds": [
      "gambella"
    ],
    "description": "Comfortable accommodation near Gambella National Park, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2500 birr",
    "minPriceEtb": 2500,
    "maxPriceEtb": 2500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/blue-nile-falls.jpg"
    ],
    "rooms": [
      {
        "id": "grand-hotel-gambella-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2500,
        "availableCount": 6
      },
      {
        "id": "grand-hotel-gambella-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 3375,
        "availableCount": 3
      },
      {
        "id": "grand-hotel-gambella-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 4375,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "anuak-riverside-lodge",
    "name": "Anuak Riverside Lodge",
    "regionId": "gambella",
    "destinationIds": [
      "gambella"
    ],
    "description": "Comfortable accommodation near Gambella National Park, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "3000 birr",
    "minPriceEtb": 3000,
    "maxPriceEtb": 3000,
    "rating": 4.3,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/blue-nile-falls.jpg"
    ],
    "rooms": [
      {
        "id": "anuak-riverside-lodge-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 3000,
        "availableCount": 6
      },
      {
        "id": "anuak-riverside-lodge-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 4050,
        "availableCount": 3
      },
      {
        "id": "anuak-riverside-lodge-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 5250,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "entoto-park-lodge",
    "name": "Entoto Park Lodge",
    "regionId": "addisababa",
    "destinationIds": [
      "entoto"
    ],
    "description": "Comfortable accommodation near Mount Entoto, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "3000 birr",
    "minPriceEtb": 3000,
    "maxPriceEtb": 3000,
    "rating": 4.3,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/simien-mountains.jpg"
    ],
    "rooms": [
      {
        "id": "entoto-park-lodge-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 3000,
        "availableCount": 6
      },
      {
        "id": "entoto-park-lodge-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 4050,
        "availableCount": 3
      },
      {
        "id": "entoto-park-lodge-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 5250,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "yaya-village",
    "name": "Yaya Village",
    "regionId": "addisababa",
    "destinationIds": [
      "entoto"
    ],
    "description": "Comfortable accommodation near Mount Entoto, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "3500 birr",
    "minPriceEtb": 3500,
    "maxPriceEtb": 3500,
    "rating": 4.3,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/simien-mountains.jpg"
    ],
    "rooms": [
      {
        "id": "yaya-village-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 3500,
        "availableCount": 6
      },
      {
        "id": "yaya-village-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 4725,
        "availableCount": 3
      },
      {
        "id": "yaya-village-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 6125,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "addis-view-hotel",
    "name": "Addis View Hotel",
    "regionId": "addisababa",
    "destinationIds": [
      "entoto"
    ],
    "description": "Comfortable accommodation near Mount Entoto, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2400 birr",
    "minPriceEtb": 2400,
    "maxPriceEtb": 2400,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/simien-mountains.jpg"
    ],
    "rooms": [
      {
        "id": "addis-view-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2400,
        "availableCount": 6
      },
      {
        "id": "addis-view-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 3240,
        "availableCount": 3
      },
      {
        "id": "addis-view-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 4200,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "ankober-hotel",
    "name": "Ankober Hotel",
    "regionId": "amhara",
    "destinationIds": [
      "ankober"
    ],
    "description": "Comfortable accommodation near Ankober Palace, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1800 birr",
    "minPriceEtb": 1800,
    "maxPriceEtb": 1800,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/simien-mountains.jpg"
    ],
    "rooms": [
      {
        "id": "ankober-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1800,
        "availableCount": 6
      },
      {
        "id": "ankober-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2430,
        "availableCount": 3
      },
      {
        "id": "ankober-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 3150,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "ankober-palace-lodge",
    "name": "Ankober Palace Lodge",
    "regionId": "amhara",
    "destinationIds": [
      "ankober"
    ],
    "description": "Comfortable accommodation near Ankober Palace, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2500 birr",
    "minPriceEtb": 2500,
    "maxPriceEtb": 2500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/simien-mountains.jpg"
    ],
    "rooms": [
      {
        "id": "ankober-palace-lodge-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2500,
        "availableCount": 6
      },
      {
        "id": "ankober-palace-lodge-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 3375,
        "availableCount": 3
      },
      {
        "id": "ankober-palace-lodge-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 4375,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "mountain-view-guest-house",
    "name": "Mountain View Guest House",
    "regionId": "amhara",
    "destinationIds": [
      "ankober"
    ],
    "description": "Comfortable accommodation near Ankober Palace, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1600 birr",
    "minPriceEtb": 1600,
    "maxPriceEtb": 1600,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/simien-mountains.jpg"
    ],
    "rooms": [
      {
        "id": "mountain-view-guest-house-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1600,
        "availableCount": 6
      },
      {
        "id": "mountain-view-guest-house-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2160,
        "availableCount": 3
      },
      {
        "id": "mountain-view-guest-house-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 2800,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "arada-forest-lodge",
    "name": "Arada Forest Lodge",
    "regionId": "oromia",
    "destinationIds": [
      "menagesha"
    ],
    "description": "Comfortable accommodation near Menagesha Suba Forest, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2200 birr",
    "minPriceEtb": 2200,
    "maxPriceEtb": 2200,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/simien-mountains.jpg"
    ],
    "rooms": [
      {
        "id": "arada-forest-lodge-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2200,
        "availableCount": 6
      },
      {
        "id": "arada-forest-lodge-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2970,
        "availableCount": 3
      },
      {
        "id": "arada-forest-lodge-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 3850,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "suba-eco-lodge",
    "name": "Suba Eco Lodge",
    "regionId": "oromia",
    "destinationIds": [
      "menagesha"
    ],
    "description": "Comfortable accommodation near Menagesha Suba Forest, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2000 birr",
    "minPriceEtb": 2000,
    "maxPriceEtb": 2000,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/simien-mountains.jpg"
    ],
    "rooms": [
      {
        "id": "suba-eco-lodge-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2000,
        "availableCount": 6
      },
      {
        "id": "suba-eco-lodge-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2700,
        "availableCount": 3
      },
      {
        "id": "suba-eco-lodge-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 3500,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "wolmera-guest-house",
    "name": "Wolmera Guest House",
    "regionId": "oromia",
    "destinationIds": [
      "menagesha"
    ],
    "description": "Comfortable accommodation near Menagesha Suba Forest, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1500 birr",
    "minPriceEtb": 1500,
    "maxPriceEtb": 1500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/simien-mountains.jpg"
    ],
    "rooms": [
      {
        "id": "wolmera-guest-house-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1500,
        "availableCount": 6
      },
      {
        "id": "wolmera-guest-house-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2025,
        "availableCount": 3
      },
      {
        "id": "wolmera-guest-house-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 2625,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "goba-wabe-shebelle-hotel",
    "name": "Goba Wabe Shebelle Hotel",
    "regionId": "oromia",
    "destinationIds": [
      "harenna"
    ],
    "description": "Comfortable accommodation near Harenna Forest, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2000 birr",
    "minPriceEtb": 2000,
    "maxPriceEtb": 2000,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/simien-mountains.jpg"
    ],
    "rooms": [
      {
        "id": "goba-wabe-shebelle-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2000,
        "availableCount": 6
      },
      {
        "id": "goba-wabe-shebelle-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2700,
        "availableCount": 3
      },
      {
        "id": "goba-wabe-shebelle-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 3500,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "gode-grand-hotel",
    "name": "Gode Grand Hotel",
    "regionId": "somali",
    "destinationIds": [
      "somali"
    ],
    "description": "Comfortable accommodation near Somali Region, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "2000 birr",
    "minPriceEtb": 2000,
    "maxPriceEtb": 2000,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/danakil-depression.jpg"
    ],
    "rooms": [
      {
        "id": "gode-grand-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 2000,
        "availableCount": 6
      },
      {
        "id": "gode-grand-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2700,
        "availableCount": 3
      },
      {
        "id": "gode-grand-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 3500,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "shabelle-hotel",
    "name": "Shabelle Hotel",
    "regionId": "somali",
    "destinationIds": [
      "somali"
    ],
    "description": "Comfortable accommodation near Somali Region, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1800 birr",
    "minPriceEtb": 1800,
    "maxPriceEtb": 1800,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/danakil-depression.jpg"
    ],
    "rooms": [
      {
        "id": "shabelle-hotel-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1800,
        "availableCount": 6
      },
      {
        "id": "shabelle-hotel-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2430,
        "availableCount": 3
      },
      {
        "id": "shabelle-hotel-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 3150,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "kebri-dahar-guest-house",
    "name": "Kebri Dahar Guest House",
    "regionId": "somali",
    "destinationIds": [
      "somali"
    ],
    "description": "Comfortable accommodation near Somali Region, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "1500 birr",
    "minPriceEtb": 1500,
    "maxPriceEtb": 1500,
    "rating": 4.3,
    "amenities": [
      "Local Breakfast",
      "Guide Desk",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/danakil-depression.jpg"
    ],
    "rooms": [
      {
        "id": "kebri-dahar-guest-house-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 1500,
        "availableCount": 6
      },
      {
        "id": "kebri-dahar-guest-house-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 2025,
        "availableCount": 3
      },
      {
        "id": "kebri-dahar-guest-house-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 2625,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  },
  {
    "id": "agoro-lodge",
    "name": "Agoro Lodge",
    "regionId": "tigray",
    "destinationIds": [
      "gheraltamountains"
    ],
    "description": "Comfortable accommodation near Gheralta Mountains, ideal for travelers exploring the area. (Sample listing details)",
    "priceRangeDisplay": "3100 birr",
    "minPriceEtb": 3100,
    "maxPriceEtb": 3100,
    "rating": 4.3,
    "amenities": [
      "Breakfast Included",
      "Airport / Tour Pickup",
      "Wi-Fi",
      "24h Reception"
    ],
    "imageUrl": "/images/ethiopian-lodge.jpg",
    "gallery": [
      "/images/ethiopian-lodge.jpg",
      "/images/lalibela-churches.jpg"
    ],
    "rooms": [
      {
        "id": "agoro-lodge-std",
        "name": "Standard Room",
        "capacity": 2,
        "pricePerNightEtb": 3100,
        "availableCount": 6
      },
      {
        "id": "agoro-lodge-dlx",
        "name": "Deluxe View Room",
        "capacity": 2,
        "pricePerNightEtb": 4185,
        "availableCount": 3
      },
      {
        "id": "agoro-lodge-fam",
        "name": "Family / Group Suite",
        "capacity": 4,
        "pricePerNightEtb": 5425,
        "availableCount": 2
      }
    ],
    "isFeatured": false,
    "isPublished": true,
    "isSampleDetails": true
  }
];
