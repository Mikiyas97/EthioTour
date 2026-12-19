import { createContext, useContext, useState, useEffect, useCallback, useMemo } from 'react';
import { initialUsers, initialFavorites, initialTrips } from '../data/demoSeed';
import { readStorage, writeStorage } from '../services/storage';

const AuthContext = createContext(null);

export function AuthProvider({ children }) {
  const [users, setUsers] = useState(() => readStorage('users', initialUsers));
  const [currentUserId, setCurrentUserId] = useState(() => readStorage('session_user_id', null));
  const [favoritesByUser, setFavoritesByUser] = useState(() => readStorage('favorites', initialFavorites));
  const [trips, setTrips] = useState(() => readStorage('trips', initialTrips));

  useEffect(() => writeStorage('users', users), [users]);
  useEffect(() => writeStorage('session_user_id', currentUserId), [currentUserId]);
  useEffect(() => writeStorage('favorites', favoritesByUser), [favoritesByUser]);
  useEffect(() => writeStorage('trips', trips), [trips]);

  const currentUser = users.find((u) => u.id === currentUserId) || null;

  const signIn = useCallback((email, password) => {
    const normalized = email.trim().toLowerCase();
    const user = users.find((u) => u.email.toLowerCase() === normalized);
    if (!user) return { ok: false, error: 'No account found with that email.' };
    if (user.passwordDemo !== password) return { ok: false, error: 'Incorrect password.' };
    if (user.status === 'suspended') return { ok: false, error: 'This demo account is suspended.' };
    setCurrentUserId(user.id);
    return { ok: true, user };
  }, [users]);

  const signUp = useCallback(({ name, email, password, phone = '', country = 'Ethiopia' }) => {
    const normalized = email.trim().toLowerCase();
    if (users.some((u) => u.email.toLowerCase() === normalized)) {
      return { ok: false, error: 'An account with this email already exists.' };
    }
    const newUser = {
      id: `usr-${Date.now()}`,
      name: name.trim(),
      email: normalized,
      passwordDemo: password,
      role: 'customer',
      status: 'active',
      phone: phone.trim(),
      country: country.trim() || 'Ethiopia',
      joinedAt: new Date().toISOString().split('T')[0],
    };
    setUsers((prev) => [newUser, ...prev]);
    setCurrentUserId(newUser.id);
    return { ok: true, user: newUser };
  }, [users]);

  const signOut = useCallback(() => {
    setCurrentUserId(null);
  }, []);

  const updateProfile = useCallback((updates) => {
    if (!currentUserId) return;
    setUsers((prev) => prev.map((u) => (u.id === currentUserId ? { ...u, ...updates } : u)));
  }, [currentUserId]);

  const toggleUserStatus = useCallback((userId) => {
    setUsers((prev) =>
      prev.map((u) =>
        u.id === userId ? { ...u, status: u.status === 'active' ? 'suspended' : 'active' } : u
      )
    );
  }, []);

  // Favorites scoped to active user
  const userFavorites = useMemo(() => {
    if (!currentUserId) return { destinations: [], experiences: [], tours: [], hotels: [] };
    return favoritesByUser[currentUserId] || { destinations: [], experiences: [], tours: [], hotels: [] };
  }, [currentUserId, favoritesByUser]);

  const isFavorite = useCallback((kind, itemId) => {
    return (userFavorites[kind] || []).includes(itemId);
  }, [userFavorites]);

  const toggleFavorite = useCallback((kind, itemId) => {
    if (!currentUserId) return false;
    setFavoritesByUser((prev) => {
      const current = prev[currentUserId] || { destinations: [], experiences: [], tours: [], hotels: [] };
      const list = current[kind] || [];
      const nextList = list.includes(itemId) ? list.filter((id) => id !== itemId) : [...list, itemId];
      return {
        ...prev,
        [currentUserId]: { ...current, [kind]: nextList },
      };
    });
    return true;
  }, [currentUserId]);

  // Trips scoped to active user
  const userTrips = currentUserId ? trips.filter((t) => t.userId === currentUserId) : [];

  const createTrip = useCallback(({ title, startDate = '', endDate = '', notes = '' }) => {
    if (!currentUserId) return null;
    const trip = {
      id: `trip-${Date.now()}`,
      userId: currentUserId,
      title: title.trim(),
      startDate,
      endDate,
      notes,
      items: [],
    };
    setTrips((prev) => [trip, ...prev]);
    return trip;
  }, [currentUserId]);

  const deleteTrip = useCallback((tripId) => {
    setTrips((prev) => prev.filter((t) => t.id !== tripId));
  }, []);

  const addItemToTrip = useCallback((tripId, kind, itemId, dayNumber = 1) => {
    setTrips((prev) =>
      prev.map((t) => {
        if (t.id !== tripId) return t;
        if (t.items.some((i) => i.kind === kind && i.itemId === itemId)) return t;
        return {
          ...t,
          items: [...t.items, { id: `ti-${Date.now()}`, kind, itemId, dayNumber }],
        };
      })
    );
  }, []);

  const removeItemFromTrip = useCallback((tripId, itemEntryId) => {
    setTrips((prev) =>
      prev.map((t) =>
        t.id === tripId ? { ...t, items: t.items.filter((i) => i.id !== itemEntryId) } : t
      )
    );
  }, []);

  const resetAuthSeed = useCallback(() => {
    setUsers(initialUsers);
    setFavoritesByUser(initialFavorites);
    setTrips(initialTrips);
    setCurrentUserId(null);
  }, []);

  return (
    <AuthContext.Provider
      value={{
        users,
        currentUser,
        signIn,
        signUp,
        signOut,
        updateProfile,
        toggleUserStatus,
        userFavorites,
        isFavorite,
        toggleFavorite,
        userTrips,
        createTrip,
        deleteTrip,
        addItemToTrip,
        removeItemFromTrip,
        resetAuthSeed,
      }}
    >
      {children}
    </AuthContext.Provider>
  );
}

export function useAuth() {
  const ctx = useContext(AuthContext);
  if (!ctx) throw new Error('useAuth must be used inside AuthProvider');
  return ctx;
}
