import { createContext, useContext, useState, useEffect, useCallback } from 'react';
import { api, fetchAllPages, retryOnTransient } from '../services/api';
import { useAuth } from './AuthContext';
import {
  mapBooking,
  mapDestination,
  mapEvent,
  mapExperience,
  mapFoodCulture,
  mapHotel,
  mapTour,
  resolveImageUrl,
  slugify,
} from '../services/mappers';

const AppDataContext = createContext(null);

const DEFAULT_SITE_CONTENT = {
  heroTitle: 'Discover Ethiopia.',
  heroSubtitle: '',
  heroImageUrl: '/images/simien-mountains.jpg',
  featuredDestinationIds: [],
  featuredExperienceIds: [],
  featuredTourIds: [],
  featuredHotelIds: [],
  promoBanner: {
    enabled: false,
    title: '',
    subtitle: '',
    targetUrl: '/tours',
  },
};

function normalizeSiteContent(sc) {
  if (!sc) return DEFAULT_SITE_CONTENT;
  return {
    ...sc,
    heroImageUrl: resolveImageUrl(sc.heroImageUrl, 'simien'),
    featuredDestinationIds: sc.featuredDestinationIds || [],
    featuredExperienceIds: sc.featuredExperienceIds || [],
    featuredTourIds: sc.featuredTourIds || [],
    featuredHotelIds: sc.featuredHotelIds || [],
    promoBanner: sc.promoBanner || DEFAULT_SITE_CONTENT.promoBanner,
  };
}

export function AppDataProvider({ children }) {
  const { currentUser, authReady } = useAuth();

  const [regions, setRegions] = useState([]);
  const [destinations, setDestinations] = useState([]);
  const [hotels, setHotels] = useState([]);
  const [experiences, setExperiences] = useState([]);
  const [tours, setTours] = useState([]);
  const [events, setEvents] = useState([]);
  const [foodCulture, setFoodCulture] = useState([]);
  const [bookings, setBookings] = useState([]);
  const [siteContent, setSiteContent] = useState(DEFAULT_SITE_CONTENT);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  const loadCatalog = useCallback(async (asAdmin = false) => {
    const destBase = asAdmin ? '/api/v1/admin/destinations' : '/api/v1/destinations';
    const expBase = asAdmin ? '/api/v1/admin/experiences' : '/api/v1/experiences';
    const tourBase = asAdmin ? '/api/v1/admin/tours' : '/api/v1/tours';
    const hotelBase = asAdmin ? '/api/v1/admin/hotels' : '/api/v1/accommodations';
    const eventBase = asAdmin ? '/api/v1/admin/events' : '/api/v1/events';

    const [regs, dests, exps, tourList, hotelList, eventList, foodList, content] = await Promise.all([
      api.get('/api/v1/regions', undefined, { auth: false }),
      fetchAllPages(destBase, { sort: 'name,asc' }, 50),
      fetchAllPages(expBase, { sort: 'name,asc' }, 100),
      fetchAllPages(tourBase, { sort: 'name,asc' }, 100),
      fetchAllPages(hotelBase, { sort: 'name,asc' }, 100),
      fetchAllPages(eventBase, { sort: 'eventDate,asc' }, 50),
      fetchAllPages('/api/v1/food-culture', { sort: 'name,asc' }, 100),
      api.get('/api/v1/site-content', undefined, { auth: false }),
    ]);

    setRegions((regs || []).map((r) => ({ ...r, id: r.slug || r.id, uuid: r.id })));
    setDestinations(dests.map(mapDestination));
    setExperiences(exps.map(mapExperience));
    setTours(tourList.map(mapTour));
    setHotels(hotelList.map(mapHotel));
    setEvents(eventList.map(mapEvent));
    setFoodCulture(foodList.map(mapFoodCulture));
    setSiteContent(normalizeSiteContent(content));
  }, []);

  useEffect(() => {
    let active = true;
    retryOnTransient(() => loadCatalog(false), { isCancelled: () => !active })
      .then(() => {
        if (active) setError(null);
      })
      .catch((err) => {
        if (active) setError(err.message || 'Failed to load catalog data from backend.');
      })
      .finally(() => {
        if (active) setLoading(false);
      });
    return () => {
      active = false;
    };
  }, [loadCatalog]);

  const reloadCatalog = useCallback(async () => {
    setLoading(true);
    try {
      await loadCatalog(currentUser?.role === 'admin');
      setError(null);
    } catch (err) {
      setError(err.message || 'Failed to load catalog data from backend.');
    } finally {
      setLoading(false);
    }
  }, [loadCatalog, currentUser]);

  const refreshBookings = useCallback(async (user = currentUser) => {
    if (!user) {
      setBookings([]);
      return [];
    }
    const path = user.role === 'admin' ? '/api/v1/admin/bookings' : '/api/v1/bookings';
    const list = await fetchAllPages(path, {}, 100);
    const mapped = list.map(mapBooking);
    setBookings(mapped);
    return mapped;
  }, [currentUser]);

  useEffect(() => {
    if (!authReady) return;
    if (!currentUser) {
      setBookings([]);
      return;
    }
    refreshBookings(currentUser).catch(() => {});
    if (currentUser.role === 'admin') {
      loadCatalog(true).catch(() => {});
    }
  }, [authReady, currentUser, refreshBookings, loadCatalog]);

  const fetchDestinationDetail = useCallback(async (idOrSlug) => {
    const raw = await api.get(`/api/v1/destinations/${encodeURIComponent(idOrSlug)}`, undefined, { auth: false });
    const mapped = mapDestination(raw);
    setDestinations((prev) => {
      const idx = prev.findIndex((d) => d.id === mapped.id);
      if (idx === -1) return [mapped, ...prev];
      const next = [...prev];
      next[idx] = mapped;
      return next;
    });
    return mapped;
  }, []);

  const fetchTourDetail = useCallback(async (idOrSlug) => {
    const raw = await api.get(`/api/v1/tours/${encodeURIComponent(idOrSlug)}`, undefined, { auth: false });
    const mapped = mapTour(raw);
    setTours((prev) => {
      const idx = prev.findIndex((t) => t.id === mapped.id);
      return idx === -1 ? [mapped, ...prev] : prev.map((t) => (t.id === mapped.id ? mapped : t));
    });
    return mapped;
  }, []);

  const fetchHotelDetail = useCallback(async (idOrSlug) => {
    const raw = await api.get(`/api/v1/accommodations/${encodeURIComponent(idOrSlug)}`, undefined, { auth: false });
    const mapped = mapHotel(raw);
    setHotels((prev) => {
      const idx = prev.findIndex((h) => h.id === mapped.id);
      return idx === -1 ? [mapped, ...prev] : prev.map((h) => (h.id === mapped.id ? mapped : h));
    });
    return mapped;
  }, []);

  const fetchExperienceDetail = useCallback(async (idOrSlug) => {
    const raw = await api.get(`/api/v1/experiences/${encodeURIComponent(idOrSlug)}`, undefined, { auth: false });
    const mapped = mapExperience(raw);
    setExperiences((prev) => {
      const idx = prev.findIndex((e) => e.id === mapped.id);
      return idx === -1 ? [mapped, ...prev] : prev.map((e) => (e.id === mapped.id ? mapped : e));
    });
    return mapped;
  }, []);

  const fetchEventDetail = useCallback(async (idOrSlug) => {
    const raw = await api.get(`/api/v1/events/${encodeURIComponent(idOrSlug)}`, undefined, { auth: false });
    const mapped = mapEvent(raw);
    setEvents((prev) => {
      const idx = prev.findIndex((e) => e.id === mapped.id);
      return idx === -1 ? [mapped, ...prev] : prev.map((e) => (e.id === mapped.id ? mapped : e));
    });
    return mapped;
  }, []);

  const fetchFoodCultureDetail = useCallback(async (idOrSlug) => {
    const raw = await api.get(`/api/v1/food-culture/${encodeURIComponent(idOrSlug)}`, undefined, { auth: false });
    const mapped = mapFoodCulture(raw);
    setFoodCulture((prev) => {
      const idx = prev.findIndex((f) => f.id === mapped.id);
      return idx === -1 ? [mapped, ...prev] : prev.map((f) => (f.id === mapped.id ? mapped : f));
    });
    return mapped;
  }, []);

  // Destinations CRUD (Admin)
  const saveDestination = useCallback(async (dest) => {
    const regionName = regions.find((r) => r.id === dest.regionId || r.name === dest.region)?.name
      || dest.region
      || 'Amhara';
    const payload = {
      code: dest.code ? dest.code.trim() : null,
      slug: dest.slug || slugify(dest.name),
      name: dest.name,
      region: regionName,
      category: dest.category || dest.categories?.[0] || 'Heritage',
      categories: dest.categories?.length ? dest.categories : [dest.category || 'Heritage'],
      summary: dest.shortSummary || dest.summary,
      description: dest.backgroundHistory || dest.description,
      culturalNote: dest.culturalNote || null,
      safetyGuideline: dest.safetyGuideline || null,
      ticketPriceRaw: dest.ticketPriceRaw || null,
      entryFeeEtb: dest.entryFeeEtb !== '' && dest.entryFeeEtb != null ? Number(dest.entryFeeEtb) : null,
      openingHoursRaw: dest.openingHoursRaw || null,
      openingHoursDisplay: dest.openingHoursDisplay || null,
      highlights: dest.highlights || [],
      bestTimeToVisit: dest.bestSeason || dest.bestTimeToVisit || null,
      imageUrl: dest.imageUrl || null,
      gallery: dest.gallery || (dest.imageUrl ? [dest.imageUrl] : []),
      unesco: Boolean(dest.isUnesco),
      featured: Boolean(dest.isFeatured),
      published: dest.isPublished !== false,
    };

    const saved = dest.id
      ? await api.put(`/api/v1/admin/destinations/${dest.id}`, payload)
      : await api.post('/api/v1/admin/destinations', payload);
    const mapped = mapDestination(saved);
    setDestinations((prev) => (
      prev.some((d) => d.id === mapped.id)
        ? prev.map((d) => (d.id === mapped.id ? mapped : d))
        : [mapped, ...prev]
    ));
    return mapped;
  }, [regions]);

  const toggleDestinationPublish = useCallback(async (id, published) => {
    const saved = await api.patch(`/api/v1/admin/destinations/${id}/publish`, { published });
    const mapped = mapDestination(saved);
    setDestinations((prev) => prev.map((d) => (d.id === id ? mapped : d)));
    return mapped;
  }, []);

  const deleteDestination = useCallback(async (id) => {
    await api.del(`/api/v1/admin/destinations/${id}`);
    setDestinations((prev) => prev.filter((d) => d.id !== id));
  }, []);

  // Tours CRUD (Admin)
  const saveTour = useCallback(async (tour) => {
    const payload = {
      slug: tour.slug || slugify(tour.title || tour.name),
      name: tour.title || tour.name,
      region: tour.region || 'Amhara',
      category: tour.category || 'Heritage',
      durationDays: Number(tour.durationDays) || 1,
      basePriceUsd: tour.basePriceUsd ? Number(tour.basePriceUsd) : null,
      pricePerPersonEtb: Number(tour.pricePerPersonEtb) || 0,
      summary: tour.summary,
      description: tour.description || tour.summary,
      highlights: tour.highlights || null,
      imageUrl: tour.imageUrl || null,
      durationLabel: tour.durationLabel || `${tour.durationDays} Days`,
      difficulty: tour.difficulty || 'Moderate',
      destinationIds: tour.destinationIds || [],
      inclusions: tour.inclusions || [],
      exclusions: tour.exclusions || [],
      itinerary: (tour.itinerary || []).map((stop, idx) => ({
        day: Number(stop.day) || idx + 1,
        title: stop.title,
        destinationId: stop.destinationId || null,
        description: stop.description || '',
      })),
      featured: Boolean(tour.isFeatured),
      published: tour.isPublished !== false,
    };

    const saved = tour.id
      ? await api.put(`/api/v1/admin/tours/${tour.id}`, payload)
      : await api.post('/api/v1/admin/tours', payload);
    const mapped = mapTour(saved);
    setTours((prev) => (
      prev.some((t) => t.id === mapped.id)
        ? prev.map((t) => (t.id === mapped.id ? mapped : t))
        : [mapped, ...prev]
    ));
    return mapped;
  }, []);

  const toggleTourPublish = useCallback(async (id, published) => {
    const saved = await api.patch(`/api/v1/admin/tours/${id}/publish`, { published });
    const mapped = mapTour(saved);
    setTours((prev) => prev.map((t) => (t.id === id ? mapped : t)));
    return mapped;
  }, []);

  const deleteTour = useCallback(async (id) => {
    await api.del(`/api/v1/admin/tours/${id}`);
    setTours((prev) => prev.filter((t) => t.id !== id));
  }, []);

  // Hotels CRUD (Admin)
  const saveHotel = useCallback(async (hotel) => {
    const regionName = regions.find((r) => r.id === hotel.regionId || r.name === hotel.region)?.name
      || hotel.region
      || 'Amhara';
    const payload = {
      slug: hotel.slug || slugify(hotel.name),
      name: hotel.name,
      region: regionName,
      category: hotel.category || 'Boutique',
      accommodationType: hotel.accommodationType || 'HOTEL',
      priceTier: hotel.priceTier || 'MIDRANGE',
      nightlyRateUsd: hotel.nightlyRateUsd ? Number(hotel.nightlyRateUsd) : null,
      summary: hotel.summary || hotel.description?.slice(0, 200) || hotel.name,
      description: hotel.description || hotel.summary || hotel.name,
      imageUrl: hotel.imageUrl || null,
      destinationIds: hotel.destinationIds || [],
      priceRangeDisplay: hotel.priceRangeDisplay || null,
      minPriceEtb: hotel.minPriceEtb != null ? Number(hotel.minPriceEtb) : null,
      maxPriceEtb: hotel.maxPriceEtb != null ? Number(hotel.maxPriceEtb) : null,
      rating: hotel.rating != null ? Number(hotel.rating) : 4.5,
      amenities: hotel.amenities || [],
      gallery: hotel.gallery || (hotel.imageUrl ? [hotel.imageUrl] : []),
      rooms: (hotel.rooms || []).map((r) => ({
        id: r.id || null,
        name: r.name,
        capacity: Number(r.capacity) || 2,
        pricePerNightEtb: Number(r.pricePerNightEtb) || 0,
        availableCount: Number(r.availableCount) || 1,
      })),
      featured: Boolean(hotel.isFeatured),
      published: hotel.isPublished !== false,
    };

    const saved = hotel.id
      ? await api.put(`/api/v1/admin/hotels/${hotel.id}`, payload)
      : await api.post('/api/v1/admin/hotels', payload);
    const mapped = mapHotel(saved);
    setHotels((prev) => (
      prev.some((h) => h.id === mapped.id)
        ? prev.map((h) => (h.id === mapped.id ? mapped : h))
        : [mapped, ...prev]
    ));
    return mapped;
  }, [regions]);

  const toggleHotelPublish = useCallback(async (id, published) => {
    const saved = await api.patch(`/api/v1/admin/hotels/${id}/publish`, { published });
    const mapped = mapHotel(saved);
    setHotels((prev) => prev.map((h) => (h.id === id ? mapped : h)));
    return mapped;
  }, []);

  const deleteHotel = useCallback(async (id) => {
    await api.del(`/api/v1/admin/hotels/${id}`);
    setHotels((prev) => prev.filter((h) => h.id !== id));
  }, []);

  // Experiences CRUD (Admin)
  const saveExperience = useCallback(async (exp) => {
    const destRegion = destinations.find((d) => d.id === exp.destinationId)?.region;
    const payload = {
      slug: exp.slug || slugify(exp.title || exp.name),
      name: exp.title || exp.name,
      region: exp.region || destRegion || 'Ethiopia',
      category: exp.category || 'Culture',
      destinationId: exp.destinationId || null,
      durationHours: Number(exp.durationHours) || 3,
      priceUsd: exp.priceUsd != null ? Number(exp.priceUsd) : 45,
      summary: exp.summary,
      description: exp.description || exp.summary,
      imageUrl: exp.imageUrl || null,
      locationLabel: exp.locationLabel || destRegion || 'Ethiopia',
      durationLabel: exp.duration || exp.durationLabel || `${exp.durationHours || 3} hours`,
      bestTime: exp.bestTime || 'Year-round',
      practicalInfo: exp.practicalInfo || null,
      featured: Boolean(exp.isFeatured),
      published: exp.isPublished !== false,
    };

    const saved = exp.id
      ? await api.put(`/api/v1/admin/experiences/${exp.id}`, payload)
      : await api.post('/api/v1/admin/experiences', payload);
    const mapped = mapExperience(saved);
    setExperiences((prev) => (
      prev.some((e) => e.id === mapped.id)
        ? prev.map((e) => (e.id === mapped.id ? mapped : e))
        : [mapped, ...prev]
    ));
    return mapped;
  }, [destinations]);

  const deleteExperience = useCallback(async (id) => {
    await api.del(`/api/v1/admin/experiences/${id}`);
    setExperiences((prev) => prev.filter((e) => e.id !== id));
  }, []);

  // Events CRUD (Admin)
  const saveEvent = useCallback(async (ev) => {
    const payload = {
      slug: ev.slug || slugify(ev.name),
      name: ev.name,
      region: ev.region || 'Amhara',
      category: ev.category || 'Cultural',
      eventMonth: ev.eventMonth,
      eventDate: ev.eventDate || null,
      location: ev.location,
      summary: ev.summary,
      description: ev.description || ev.summary,
      imageUrl: ev.imageUrl || null,
    };
    const saved = ev.id
      ? await api.put(`/api/v1/admin/events/${ev.id}`, payload)
      : await api.post('/api/v1/admin/events', payload);
    const mapped = mapEvent(saved);
    setEvents((prev) => (
      prev.some((e) => e.id === mapped.id)
        ? prev.map((e) => (e.id === mapped.id ? mapped : e))
        : [mapped, ...prev]
    ));
    return mapped;
  }, []);

  const deleteEvent = useCallback(async (id) => {
    await api.del(`/api/v1/admin/events/${id}`);
    setEvents((prev) => prev.filter((e) => e.id !== id));
  }, []);

  // Bookings (Visitor & Admin)
  const createBooking = useCallback(async (payload) => {
    let created;
    if (payload.type === 'tour') {
      created = await api.post('/api/v1/bookings/tours', {
        tourPackageId: payload.itemId,
        travelDate: payload.tourDetails.travelDate,
        travelers: Number(payload.tourDetails.travelers),
        contactName: payload.contactInfo?.name,
        contactEmail: payload.contactInfo?.email,
        contactPhone: payload.contactInfo?.phone,
        notes: payload.tourDetails.notes || null,
      });
    } else {
      created = await api.post('/api/v1/bookings/hotels', {
        accommodationId: payload.itemId,
        roomId: payload.hotelDetails.roomId || null,
        checkIn: payload.hotelDetails.checkIn,
        checkOut: payload.hotelDetails.checkOut,
        guests: Number(payload.hotelDetails.guests),
        contactName: payload.contactInfo?.name,
        contactEmail: payload.contactInfo?.email,
        contactPhone: payload.contactInfo?.phone,
      });
    }
    const mapped = mapBooking(created);
    setBookings((prev) => [mapped, ...prev]);
    return mapped;
  }, []);

  const cancelBooking = useCallback(async (bookingId) => {
    const updated = await api.patch(`/api/v1/bookings/${bookingId}/cancel`);
    const mapped = mapBooking(updated);
    setBookings((prev) => prev.map((b) => (b.id === bookingId ? mapped : b)));
    return mapped;
  }, []);

  const updateBookingStatus = useCallback(async (bookingId, status) => {
    const updated = await api.patch(`/api/v1/admin/bookings/${bookingId}/status`, {
      status: String(status).toUpperCase(),
    });
    const mapped = mapBooking(updated);
    setBookings((prev) => prev.map((b) => (b.id === bookingId ? mapped : b)));
    return mapped;
  }, []);

  // Site Content (Admin)
  const updateSiteContent = useCallback(async (updates) => {
    const saved = await api.put('/api/v1/admin/site-content', {
      heroTitle: updates.heroTitle,
      heroSubtitle: updates.heroSubtitle,
      heroImageUrl: updates.heroImageUrl,
      featuredDestinationIds: updates.featuredDestinationIds || [],
      featuredExperienceIds: updates.featuredExperienceIds || [],
      featuredTourIds: updates.featuredTourIds || [],
      featuredHotelIds: updates.featuredHotelIds || [],
      promoBanner: updates.promoBanner,
    });
    const normalized = normalizeSiteContent(saved);
    setSiteContent(normalized);
    return normalized;
  }, []);

  return (
    <AppDataContext.Provider
      value={{
        regions,
        destinations,
        hotels,
        experiences,
        tours,
        events,
        foodCulture,
        bookings,
        siteContent,
        loading,
        error,
        reloadCatalog,
        refreshBookings,
        fetchDestinationDetail,
        fetchTourDetail,
        fetchHotelDetail,
        fetchExperienceDetail,
        fetchEventDetail,
        fetchFoodCultureDetail,
        saveDestination,
        toggleDestinationPublish,
        deleteDestination,
        saveTour,
        toggleTourPublish,
        deleteTour,
        saveHotel,
        toggleHotelPublish,
        deleteHotel,
        saveExperience,
        deleteExperience,
        saveEvent,
        deleteEvent,
        createBooking,
        cancelBooking,
        updateBookingStatus,
        updateSiteContent,
      }}
    >
      {children}
    </AppDataContext.Provider>
  );
}

export function useAppData() {
  const ctx = useContext(AppDataContext);
  if (!ctx) throw new Error('useAppData must be used inside AppDataProvider');
  return ctx;
}
