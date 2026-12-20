const AVAILABLE_IMAGES = new Set([
  '/images/aksum-obelisks.jpg',
  '/images/bale-mountains.jpg',
  '/images/blue-nile-falls.jpg',
  '/images/danakil-depression.jpg',
  '/images/erta-ale.jpg',
  '/images/ethiopian-coffee.jpg',
  '/images/ethiopian-lodge.jpg',
  '/images/gondar-castle.jpg',
  '/images/harar-jugol.jpg',
  '/images/lake-tana.jpg',
  '/images/lalibela-churches.jpg',
  '/images/simien-mountains.jpg',
]);

const KEYWORD_IMAGES = [
  [/lalibela/, '/images/lalibela-churches.jpg'],
  [/simien|ras-dashen|gheralta|ankober/, '/images/simien-mountains.jpg'],
  [/aksum|yeha|debre-damo|tiya/, '/images/aksum-obelisks.jpg'],
  [/gondar|fasil|timket/, '/images/gondar-castle.jpg'],
  [/lake-tana|tana|hawassa|langano|wenchi|abijatta|bishoftu|chamo|baro|irreecha|fichee/, '/images/lake-tana.jpg'],
  [/tis-abay|blue-nile|nile/, '/images/blue-nile-falls.jpg'],
  [/erta-ale/, '/images/erta-ale.jpg'],
  [/dallol|danakil|afrera/, '/images/danakil-depression.jpg'],
  [/harar|jugol|rimbaud|dire-dawa/, '/images/harar-jugol.jpg'],
  [/bale|sanetti|sof-omar|awash|kaffa|chebera|gambella|nechisar|wolf/, '/images/bale-mountains.jpg'],
  [/coffee|buna|yirgalem|merkato|gurage|dorze|konso|omo|meskel|doro-wat|kitfo|tej/, '/images/ethiopian-coffee.jpg'],
];

const API_BASE = (import.meta.env.VITE_API_BASE_URL || '').replace(/\/$/, '');

function withApiBase(path) {
  return API_BASE && path.startsWith('/') ? `${API_BASE}${path}` : path;
}

// Maps seeded V5/V8 image paths (which reference non-existent subfolders) to backend/uploads/images/*.jpg
export function resolveImageUrl(url, hint = '', fallback = '/images/simien-mountains.jpg') {
  if (url && (url.startsWith('http://') || url.startsWith('https://'))) {
    return url;
  }
  if (url && (url.startsWith('/uploads/') || AVAILABLE_IMAGES.has(url))) {
    return withApiBase(url);
  }
  const haystack = `${url || ''} ${hint || ''}`.toLowerCase();
  for (const [pattern, target] of KEYWORD_IMAGES) {
    if (pattern.test(haystack)) return withApiBase(target);
  }
  return withApiBase(fallback);
}

export function slugify(text) {
  return String(text || '')
    .toLowerCase()
    .trim()
    .replace(/[^a-z0-9]+/g, '-')
    .replace(/^-|-$/g, '');
}

export function mapDestination(d) {
  const categories = d.categories?.length ? d.categories : (d.category ? [d.category] : []);
  const imageUrl = resolveImageUrl(d.imageUrl, `${d.slug} ${d.name}`);
  const gallery = d.gallery?.length
    ? d.gallery.map((g) => resolveImageUrl(g, `${d.slug} ${d.name}`, imageUrl))
    : [imageUrl];

  return {
    id: d.id,
    code: d.code || '',
    slug: d.slug || '',
    name: d.name,
    region: d.region || '',
    regionId: slugify(d.region),
    category: d.category || categories[0] || 'Heritage',
    categories,
    summary: d.summary || '',
    shortSummary: d.summary || '',
    description: d.description || d.summary || '',
    backgroundHistory: d.description || d.summary || '',
    culturalNote: d.culturalNote || '',
    safetyGuideline: d.safetyGuideline || '',
    ticketPriceRaw: d.ticketPriceRaw || (d.entryFeeEtb != null ? `${Number(d.entryFeeEtb).toLocaleString()} ETB` : 'Check locally'),
    entryFeeEtb: d.entryFeeEtb != null ? Number(d.entryFeeEtb) : null,
    openingHoursRaw: d.openingHoursRaw || '',
    openingHoursDisplay: d.openingHoursDisplay || d.openingHoursRaw || 'Morning to afternoon (confirm locally)',
    highlights: d.highlights || [],
    bestTimeToVisit: d.bestTimeToVisit || 'Year-round',
    bestSeason: d.bestTimeToVisit || 'Year-round',
    imageUrl,
    gallery,
    isUnesco: Boolean(d.unesco),
    isFeatured: Boolean(d.featured),
    isPublished: d.published !== false,
  };
}

export function mapExperience(e) {
  const imageUrl = resolveImageUrl(e.imageUrl, `${e.slug} ${e.name}`, '/images/ethiopian-coffee.jpg');
  return {
    id: e.id,
    slug: e.slug || '',
    name: e.name,
    title: e.name,
    region: e.region || '',
    category: e.category || 'Culture',
    destinationId: e.destinationId || null,
    durationHours: e.durationHours || 3,
    duration: e.durationLabel || `${e.durationHours || 3} hours`,
    durationLabel: e.durationLabel || `${e.durationHours || 3} hours`,
    priceUsd: e.priceUsd != null ? Number(e.priceUsd) : 0,
    locationLabel: e.locationLabel || e.region || 'Ethiopia',
    summary: e.summary || '',
    description: e.description || e.summary || '',
    bestTime: e.bestTime || 'Year-round',
    practicalInfo: e.practicalInfo || 'Confirm availability locally with licensed operators.',
    imageUrl,
    isFeatured: Boolean(e.featured),
    isPublished: e.published !== false,
  };
}

export function mapTour(t) {
  const imageUrl = resolveImageUrl(t.imageUrl, `${t.slug} ${t.name}`, '/images/lalibela-churches.jpg');
  const pricePerPersonEtb = Number(t.pricePerPersonEtb || (t.basePriceUsd ? Number(t.basePriceUsd) * 125 : 0));
  return {
    id: t.id,
    slug: t.slug || '',
    name: t.name,
    title: t.name,
    region: t.region || '',
    category: t.category || 'Heritage',
    durationDays: t.durationDays || 1,
    durationLabel: t.durationLabel || `${t.durationDays || 1} Days`,
    basePriceUsd: t.basePriceUsd != null ? Number(t.basePriceUsd) : 0,
    pricePerPersonEtb,
    difficulty: t.difficulty || 'Moderate',
    summary: t.summary || '',
    description: t.description || t.summary || '',
    highlights: t.highlights || '',
    imageUrl,
    destinationIds: t.destinationIds || [],
    inclusions: t.inclusions || [],
    exclusions: t.exclusions || [],
    itinerary: (t.itinerary || []).map((stop) => ({
      day: stop.day,
      title: stop.title,
      destinationId: stop.destinationId || null,
      description: stop.description || '',
    })),
    isFeatured: Boolean(t.featured),
    isPublished: t.published !== false,
  };
}

export function mapHotel(h) {
  const imageUrl = resolveImageUrl(h.imageUrl, `${h.slug} ${h.name}`, '/images/ethiopian-lodge.jpg');
  const rooms = (h.rooms || []).map((r) => ({
    id: r.id,
    name: r.name,
    capacity: Number(r.capacity || 2),
    pricePerNightEtb: Number(r.pricePerNightEtb || 0),
    availableCount: Number(r.availableCount || 0),
  }));
  const minPriceEtb = h.minPriceEtb != null
    ? Number(h.minPriceEtb)
    : (rooms.length ? Math.min(...rooms.map((r) => r.pricePerNightEtb)) : Number(h.nightlyRateUsd || 0) * 125);
  const maxPriceEtb = h.maxPriceEtb != null
    ? Number(h.maxPriceEtb)
    : (rooms.length ? Math.max(...rooms.map((r) => r.pricePerNightEtb)) : minPriceEtb);
  const gallery = h.gallery?.length
    ? h.gallery.map((g) => resolveImageUrl(g, `${h.slug} ${h.name}`, imageUrl))
    : [imageUrl];

  return {
    id: h.id,
    slug: h.slug || '',
    name: h.name,
    region: h.region || '',
    regionId: slugify(h.region),
    category: h.category || 'Boutique',
    accommodationType: h.accommodationType || 'HOTEL',
    priceTier: h.priceTier || 'MIDRANGE',
    nightlyRateUsd: h.nightlyRateUsd != null ? Number(h.nightlyRateUsd) : 0,
    summary: h.summary || '',
    description: h.description || h.summary || '',
    imageUrl,
    gallery,
    destinationIds: h.destinationIds || [],
    priceRangeDisplay: h.priceRangeDisplay || `${Math.round(minPriceEtb).toLocaleString()} ETB`,
    minPriceEtb,
    maxPriceEtb,
    rating: Number(h.rating || 4.5),
    amenities: h.amenities || [],
    rooms,
    isFeatured: Boolean(h.featured),
    isPublished: h.published !== false,
  };
}

export function mapBooking(b) {
  return {
    id: b.id,
    referenceCode: b.referenceCode,
    type: String(b.type || '').toLowerCase(),
    userId: b.userId,
    itemId: b.itemId,
    itemTitle: b.itemTitle,
    status: String(b.status || 'PENDING').toLowerCase(),
    totalPriceEtb: Number(b.totalPriceEtb || 0),
    contactInfo: b.contactInfo || { name: '', email: '', phone: '' },
    tourDetails: b.tourDetails || null,
    hotelDetails: b.hotelDetails || null,
    createdAt: b.createdAt ? String(b.createdAt).split('T')[0] : '',
    updatedAt: b.updatedAt || '',
  };
}

export function mapUser(u, profile = null) {
  return {
    id: u.id || u.userId,
    name: profile?.displayName || u.fullName || u.name || '',
    fullName: u.fullName || profile?.displayName || '',
    email: u.email,
    role: String(u.role || 'VISITOR').toLowerCase(),
    status: String(u.status || 'ACTIVE').toLowerCase(),
    phone: profile?.phone ?? u.phone ?? '',
    country: profile?.country ?? u.country ?? 'Ethiopia',
    bio: profile?.bio ?? '',
    preferredCurrency: profile?.preferredCurrency || 'ETB',
    travelStyle: profile?.travelStyle || 'CULTURAL',
    travelInterests: profile?.travelInterests || [],
    bookingsCount: u.bookingsCount ?? 0,
    joinedAt: u.joinedAt || u.createdAt || '',
  };
}

export const CONTENT_TYPE_BY_KIND = {
  destinations: 'DESTINATION',
  destination: 'DESTINATION',
  experiences: 'EXPERIENCE',
  experience: 'EXPERIENCE',
  tours: 'TOUR_PACKAGE',
  tour: 'TOUR_PACKAGE',
  hotels: 'ACCOMMODATION',
  hotel: 'ACCOMMODATION',
};

export const KIND_BY_CONTENT_TYPE = {
  DESTINATION: 'destinations',
  EXPERIENCE: 'experiences',
  TOUR_PACKAGE: 'tours',
  ACCOMMODATION: 'hotels',
};

export const TRIP_KIND_BY_CONTENT_TYPE = {
  DESTINATION: 'destination',
  EXPERIENCE: 'experience',
  TOUR_PACKAGE: 'tour',
  ACCOMMODATION: 'hotel',
};

export const USD_TO_ETB_RATE = 125;

export function formatMoney(amountEtb, currency = 'ETB') {
  const etb = Number(amountEtb || 0);
  if (String(currency).toUpperCase() === 'USD') {
    const usd = etb / USD_TO_ETB_RATE;
    return `$${usd.toLocaleString(undefined, { minimumFractionDigits: 0, maximumFractionDigits: 0 })} USD`;
  }
  return `${Math.round(etb).toLocaleString()} ETB`;
}

export function mapEvent(e) {
  const imageUrl = resolveImageUrl(e.imageUrl, `${e.slug} ${e.name}`, '/images/gondar-castle.jpg');
  return {
    id: e.id,
    slug: e.slug || '',
    name: e.name,
    region: e.region || '',
    regionId: slugify(e.region),
    category: e.category || 'Cultural',
    eventMonth: e.eventMonth || '',
    eventDate: e.eventDate || '',
    location: e.location || e.region || '',
    summary: e.summary || '',
    description: e.description || e.summary || '',
    imageUrl,
  };
}

export function mapFoodCulture(f) {
  const imageUrl = resolveImageUrl(f.imageUrl, `${f.slug} ${f.name}`, '/images/ethiopian-coffee.jpg');
  return {
    id: f.id,
    slug: f.slug || '',
    name: f.name,
    region: f.region || '',
    regionId: slugify(f.region),
    category: f.category || 'Cuisine',
    itemType: f.itemType || 'Signature Dish',
    summary: f.summary || '',
    description: f.description || f.summary || '',
    imageUrl,
  };
}

export function mapTrip(t) {
  return {
    id: t.id,
    userId: t.userId,
    title: t.title,
    startDate: t.startDate || '',
    endDate: t.endDate || '',
    notes: t.notes || '',
    items: (t.items || []).map((item) => ({
      id: item.id,
      kind: TRIP_KIND_BY_CONTENT_TYPE[item.contentType] || 'destination',
      contentType: item.contentType,
      itemId: item.itemId,
      dayNumber: item.dayNumber || 1,
      itemSummary: item.itemSummary || null,
    })),
  };
}
