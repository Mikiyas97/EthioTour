import { BrowserRouter, Routes, Route, useLocation } from 'react-router-dom';
import { useEffect } from 'react';
import { AuthProvider } from './context/AuthContext';
import { AppDataProvider } from './context/AppDataContext';
import PublicLayout from './layouts/PublicLayout';
import AccountLayout from './layouts/AccountLayout';
import { RequireAuth } from './components/common/RouteGuards';

import HomePage from './pages/public/HomePage';
import DestinationsPage from './pages/public/DestinationsPage';
import DestinationDetailPage from './pages/public/DestinationDetailPage';
import ExperiencesPage from './pages/public/ExperiencesPage';
import ExperienceDetailPage from './pages/public/ExperienceDetailPage';
import ToursPage from './pages/public/ToursPage';
import TourDetailPage from './pages/public/TourDetailPage';
import HotelsPage from './pages/public/HotelsPage';
import HotelDetailPage from './pages/public/HotelDetailPage';
import TravelGuidePage from './pages/public/TravelGuidePage';

import LoginPage from './pages/auth/LoginPage';
import SignupPage from './pages/auth/SignupPage';
import ProfilePage from './pages/account/ProfilePage';
import BookingsPage from './pages/account/BookingsPage';
import FavoritesPage from './pages/account/FavoritesPage';
import TripsPage from './pages/account/TripsPage';
import BookingCheckoutPage from './pages/account/BookingCheckoutPage';

function ScrollToTop() {
  const { pathname } = useLocation();
  useEffect(() => {
    window.scrollTo(0, 0);
  }, [pathname]);
  return null;
}

export default function App() {
  return (
    <AuthProvider>
      <AppDataProvider>
        <BrowserRouter>
          <ScrollToTop />
          <Routes>
            <Route path="/login" element={<LoginPage />} />
            <Route path="/signup" element={<SignupPage />} />

            <Route element={<PublicLayout />}>
              <Route path="/" element={<HomePage />} />
              <Route path="/destinations" element={<DestinationsPage />} />
              <Route path="/destinations/:id" element={<DestinationDetailPage />} />
              <Route path="/experiences" element={<ExperiencesPage />} />
              <Route path="/experiences/:id" element={<ExperienceDetailPage />} />
              <Route path="/tours" element={<ToursPage />} />
              <Route path="/tours/:id" element={<TourDetailPage />} />
              <Route path="/hotels" element={<HotelsPage />} />
              <Route path="/hotels/:id" element={<HotelDetailPage />} />
              <Route path="/guide" element={<TravelGuidePage />} />

              <Route element={<RequireAuth />}>
                <Route path="/book/tour/:id" element={<BookingCheckoutPage mode="tour" />} />
                <Route path="/book/hotel/:id" element={<BookingCheckoutPage mode="hotel" />} />
              </Route>
            </Route>

            <Route element={<RequireAuth />}>
              <Route element={<AccountLayout />}>
                <Route path="/account/profile" element={<ProfilePage />} />
                <Route path="/account/bookings" element={<BookingsPage />} />
                <Route path="/account/favorites" element={<FavoritesPage />} />
                <Route path="/account/trips" element={<TripsPage />} />
              </Route>
            </Route>
          </Routes>
        </BrowserRouter>
      </AppDataProvider>
    </AuthProvider>
  );
}
