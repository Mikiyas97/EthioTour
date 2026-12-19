import { createContext, useContext, useState, useEffect, useCallback } from 'react';
import { initialRegions } from '../data/regions';
import { initialDestinations } from '../data/destinations';
import { initialHotels } from '../data/hotels';
import {
  initialExperiences,
  initialTourPackages,
  initialBookings,
  initialSiteContent,
  travelGuideSections,
} from '../data/demoSeed';
import { readStorage, writeStorage, clearAppStorage } from '../services/storage';

const AppDataContext = createContext(null);

function makeReferenceCode(type) {
  const prefix = type === 'tour' ? 'ET-TR' : 'ET-HT';
  const rand = Math.floor(1000 + Math.random() * 9000);
  return `${prefix}-${rand}`;
}

export function AppDataProvider({ children }) {
  const [regions] = useState(initialRegions);
  const [destinations, setDestinations] = useState(() => readStorage('destinations', initialDestinations));
  const [hotels, setHotels] = useState(() => readStorage('hotels', initialHotels));
  const [experiences, setExperiences] = useState(() => readStorage('experiences', initialExperiences));
  const [tours, setTours] = useState(() => readStorage('tours', initialTourPackages));
  const [bookings, setBookings] = useState(() => readStorage('bookings', initialBookings));
  const [siteContent, setSiteContent] = useState(() => readStorage('site_content', initialSiteContent));

  useEffect(() => writeStorage('destinations', destinations), [destinations]);
  useEffect(() => writeStorage('hotels', hotels), [hotels]);
  useEffect(() => writeStorage('experiences', experiences), [experiences]);
  useEffect(() => writeStorage('tours', tours), [tours]);
  useEffect(() => writeStorage('bookings', bookings), [bookings]);
  useEffect(() => writeStorage('site_content', siteContent), [siteContent]);

  // Destinations CRUD
  const saveDestination = useCallback((dest) => {
    setDestinations((prev) => {
      const exists = prev.some((d) => d.id === dest.id);
      if (exists) return prev.map((d) => (d.id === dest.id ? { ...d, ...dest } : d));
      return [dest, ...prev];
    });
  }, []);

  const deleteDestination = useCallback((id) => {
    setDestinations((prev) => prev.filter((d) => d.id !== id));
  }, []);

  // Tours CRUD
  const saveTour = useCallback((tour) => {
    setTours((prev) => {
      const exists = prev.some((t) => t.id === tour.id);
      if (exists) return prev.map((t) => (t.id === tour.id ? { ...t, ...tour } : t));
      return [tour, ...prev];
    });
  }, []);

  const deleteTour = useCallback((id) => {
    setTours((prev) => prev.filter((t) => t.id !== id));
  }, []);

  // Hotels CRUD
  const saveHotel = useCallback((hotel) => {
    setHotels((prev) => {
      const exists = prev.some((h) => h.id === hotel.id);
      if (exists) return prev.map((h) => (h.id === hotel.id ? { ...h, ...hotel } : h));
      return [hotel, ...prev];
    });
  }, []);

  const deleteHotel = useCallback((id) => {
    setHotels((prev) => prev.filter((h) => h.id !== id));
  }, []);

  // Experiences CRUD
  const saveExperience = useCallback((exp) => {
    setExperiences((prev) => {
      const exists = prev.some((e) => e.id === exp.id);
      if (exists) return prev.map((e) => (e.id === exp.id ? { ...e, ...exp } : e));
      return [exp, ...prev];
    });
  }, []);

  const deleteExperience = useCallback((id) => {
    setExperiences((prev) => prev.filter((e) => e.id !== id));
  }, []);

  // Simulated Bookings
  const createBooking = useCallback((payload) => {
    const newBooking = {
      ...payload,
      id: `bk-${Date.now()}`,
      referenceCode: makeReferenceCode(payload.type),
      status: 'pending',
      createdAt: new Date().toISOString().split('T')[0],
    };
    setBookings((prev) => [newBooking, ...prev]);
    return newBooking;
  }, []);

  const updateBookingStatus = useCallback((bookingId, status) => {
    setBookings((prev) => prev.map((b) => (b.id === bookingId ? { ...b, status } : b)));
  }, []);

  // Site Content
  const updateSiteContent = useCallback((updates) => {
    setSiteContent((prev) => ({ ...prev, ...updates }));
  }, []);

  const resetAllData = useCallback(() => {
    clearAppStorage();
    setDestinations(initialDestinations);
    setHotels(initialHotels);
    setExperiences(initialExperiences);
    setTours(initialTourPackages);
    setBookings(initialBookings);
    setSiteContent(initialSiteContent);
  }, []);

  return (
    <AppDataContext.Provider
      value={{
        regions,
        destinations,
        hotels,
        experiences,
        tours,
        bookings,
        siteContent,
        travelGuideSections,
        saveDestination,
        deleteDestination,
        saveTour,
        deleteTour,
        saveHotel,
        deleteHotel,
        saveExperience,
        deleteExperience,
        createBooking,
        updateBookingStatus,
        updateSiteContent,
        resetAllData,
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
