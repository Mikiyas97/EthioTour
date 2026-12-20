import { createContext, useContext, useState, useEffect, useCallback } from 'react';
import { api, fetchAllPages, isTransientBackendError, retryOnTransient, setAuthFailureHandler } from '../services/api';
import { readTokens, writeTokens, clearTokens } from '../services/storage';
import {
  CONTENT_TYPE_BY_KIND,
  KIND_BY_CONTENT_TYPE,
  mapTrip,
  mapUser,
} from '../services/mappers';

const AuthContext = createContext(null);

const EMPTY_FAVORITES = {
  destinations: [],
  experiences: [],
  tours: [],
  hotels: [],
};

function groupFavorites(list) {
  const grouped = { destinations: [], experiences: [], tours: [], hotels: [] };
  for (const fav of list) {
    const kind = KIND_BY_CONTENT_TYPE[fav.contentType];
    if (kind && !grouped[kind].includes(fav.contentId)) {
      grouped[kind].push(fav.contentId);
    }
  }
  return grouped;
}

export function AuthProvider({ children }) {
  const [currentUser, setCurrentUser] = useState(null);
  const [authReady, setAuthReady] = useState(false);
  const [userFavorites, setUserFavorites] = useState(EMPTY_FAVORITES);
  const [userTrips, setUserTrips] = useState([]);

  const resetSessionState = useCallback(() => {
    setCurrentUser(null);
    setUserFavorites(EMPTY_FAVORITES);
    setUserTrips([]);
  }, []);

  const hydrateUserSession = useCallback(async (initialUser = null) => {
    const [me, profile, favs, trips] = await Promise.all([
      initialUser ? Promise.resolve(initialUser) : api.get('/api/v1/auth/me'),
      api.get('/api/v1/profile').catch(() => null),
      fetchAllPages('/api/v1/favorites', {}, 100).catch(() => []),
      api.get('/api/v1/trips').catch(() => []),
    ]);
    const user = mapUser(me, profile);
    setCurrentUser(user);
    setUserFavorites(groupFavorites(favs));
    setUserTrips((trips || []).map(mapTrip));
    return user;
  }, []);

  useEffect(() => {
    setAuthFailureHandler(() => {
      resetSessionState();
    });
    return () => setAuthFailureHandler(null);
  }, [resetSessionState]);

  useEffect(() => {
    let active = true;
    const tokens = readTokens();
    if (!tokens?.accessToken) {
      setAuthReady(true);
      return undefined;
    }

    retryOnTransient(() => hydrateUserSession(), { isCancelled: () => !active })
      .catch((err) => {
        if (!isTransientBackendError(err)) {
          clearTokens();
        }
        if (active) resetSessionState();
      })
      .finally(() => {
        if (active) setAuthReady(true);
      });

    return () => {
      active = false;
    };
  }, [hydrateUserSession, resetSessionState]);

  const signIn = useCallback(async (email, password) => {
    try {
      const auth = await api.post(
        '/api/v1/auth/login',
        { email: email.trim(), password },
        { auth: false }
      );
      writeTokens({ accessToken: auth.accessToken, refreshToken: auth.refreshToken });
      const user = await hydrateUserSession(auth.user);
      return { ok: true, user };
    } catch (err) {
      return { ok: false, error: err.message || 'Sign in failed.' };
    }
  }, [hydrateUserSession]);

  const signUp = useCallback(async ({ name, email, password, phone = '', country = 'Ethiopia' }) => {
    try {
      await api.post(
        '/api/v1/auth/register',
        {
          fullName: name.trim(),
          email: email.trim(),
          password,
          phone: phone.trim() || null,
          country: country.trim() || 'Ethiopia',
        },
        { auth: false }
      );
      return await signIn(email, password);
    } catch (err) {
      return { ok: false, error: err.message || 'Registration failed.' };
    }
  }, [signIn]);

  const signOut = useCallback(async () => {
    const tokens = readTokens();
    clearTokens();
    resetSessionState();
    if (tokens?.refreshToken) {
      await api.post('/api/v1/auth/logout', { refreshToken: tokens.refreshToken }, { auth: false }).catch(() => {});
    }
  }, [resetSessionState]);

  const updateProfile = useCallback(async (updates) => {
    const updated = await api.put('/api/v1/profile', {
      displayName: (updates.name || currentUser?.name || '').trim(),
      phone: updates.phone ?? currentUser?.phone ?? '',
      country: updates.country ?? currentUser?.country ?? 'Ethiopia',
      bio: updates.bio ?? currentUser?.bio ?? '',
    });
    const nextUser = mapUser(updated, updated);
    setCurrentUser(nextUser);
    return nextUser;
  }, [currentUser]);

  const updatePreferences = useCallback(async ({ preferredCurrency, travelStyle, travelInterests }) => {
    const updated = await api.patch('/api/v1/profile/preferences', {
      preferredCurrency,
      travelStyle,
      travelInterests,
    });
    const nextUser = mapUser(updated, updated);
    setCurrentUser(nextUser);
    return nextUser;
  }, []);

  const changePassword = useCallback(async ({ currentPassword, newPassword }) => {
    await api.post('/api/v1/auth/change-password', { currentPassword, newPassword });
  }, []);

  const deactivateAccount = useCallback(async () => {
    await api.patch('/api/v1/profile/status', { status: 'DEACTIVATED' });
    clearTokens();
    resetSessionState();
  }, [resetSessionState]);

  const isFavorite = useCallback((kind, itemId) => {
    return (userFavorites[kind] || []).includes(itemId);
  }, [userFavorites]);

  const toggleFavorite = useCallback(async (kind, itemId) => {
    if (!currentUser) return false;
    const contentType = CONTENT_TYPE_BY_KIND[kind];
    if (!contentType) return false;

    const res = await api.post('/api/v1/favorites/toggle', {
      contentType,
      contentId: itemId,
    });

    setUserFavorites((prev) => {
      const list = prev[kind] || [];
      const exists = list.includes(itemId);
      const nextList = res.favorited
        ? (exists ? list : [...list, itemId])
        : list.filter((id) => id !== itemId);
      return { ...prev, [kind]: nextList };
    });
    return Boolean(res.favorited);
  }, [currentUser]);

  const createTrip = useCallback(async ({ title, startDate = '', endDate = '', notes = '' }) => {
    if (!currentUser) return null;
    const created = await api.post('/api/v1/trips', {
      title: title.trim(),
      startDate: startDate || null,
      endDate: endDate || null,
      notes: notes || null,
    });
    const mapped = mapTrip(created);
    setUserTrips((prev) => [mapped, ...prev]);
    return mapped;
  }, [currentUser]);

  const updateTrip = useCallback(async (tripId, { title, startDate = '', endDate = '', notes = '' }) => {
    const updated = await api.put(`/api/v1/trips/${tripId}`, {
      title: title.trim(),
      startDate: startDate || null,
      endDate: endDate || null,
      notes: notes || null,
    });
    const mapped = mapTrip(updated);
    setUserTrips((prev) => prev.map((t) => (t.id === tripId ? mapped : t)));
    return mapped;
  }, []);

  const deleteTrip = useCallback(async (tripId) => {
    await api.del(`/api/v1/trips/${tripId}`);
    setUserTrips((prev) => prev.filter((t) => t.id !== tripId));
  }, []);

  const addItemToTrip = useCallback(async (tripId, kind, itemId, dayNumber = 1) => {
    const contentType = CONTENT_TYPE_BY_KIND[kind];
    const updated = await api.post(`/api/v1/trips/${tripId}/items`, {
      contentType,
      itemId,
      dayNumber,
    });
    const mapped = mapTrip(updated);
    setUserTrips((prev) => prev.map((t) => (t.id === tripId ? mapped : t)));
    return mapped;
  }, []);

  const removeItemFromTrip = useCallback(async (tripId, itemEntryId) => {
    const updated = await api.del(`/api/v1/trips/${tripId}/items/${itemEntryId}`);
    const mapped = mapTrip(updated);
    setUserTrips((prev) => prev.map((t) => (t.id === tripId ? mapped : t)));
    return mapped;
  }, []);

  return (
    <AuthContext.Provider
      value={{
        currentUser,
        authReady,
        signIn,
        signUp,
        signOut,
        updateProfile,
        updatePreferences,
        changePassword,
        deactivateAccount,
        userFavorites,
        isFavorite,
        toggleFavorite,
        userTrips,
        createTrip,
        updateTrip,
        deleteTrip,
        addItemToTrip,
        removeItemFromTrip,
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
