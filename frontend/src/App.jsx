import { BrowserRouter, Routes, Route, useLocation } from 'react-router-dom';
import { useEffect } from 'react';
import { AuthProvider } from './context/AuthContext';
import { AppDataProvider } from './context/AppDataContext';
import PublicLayout from './layouts/PublicLayout';
import AccountLayout from './layouts/AccountLayout';
import AdminLayout from './layouts/AdminLayout';
import { RequireAuth, RequireVisitor, RequireAdmin } from './components/common/RouteGuards';

import HomePage from './pages/public/HomePage';
import DestinationsPage from './pages/public/DestinationsPage';
import DestinationDetailPage from './pages/public/DestinationDetailPage';
import ExperiencesPage from './pages/public/ExperiencesPage';
import ExperienceDetailPage from './pages/public/ExperienceDetailPage';
import ToursPage from './pages/public/ToursPage';
import TourDetailPage from './pages/public/TourDetailPage';
import HotelsPage from './pages/public/HotelsPage';
import HotelDetailPage from './pages/public/HotelDetailPage';
import EventsPage from './pages/public/EventsPage';
import EventDetailPage from './pages/public/EventDetailPage';
import FoodCulturePage from './pages/public/FoodCulturePage';
import FoodCultureDetailPage from './pages/public/FoodCultureDetailPage';
import RegionsPage from './pages/public/RegionsPage';
import TravelGuidePage from './pages/public/TravelGuidePage';

import LoginPage from './pages/auth/LoginPage';
import SignupPage from './pages/auth/SignupPage';
import ProfilePage from './pages/account/ProfilePage';
import BookingsPage from './pages/account/BookingsPage';
import FavoritesPage from './pages/account/FavoritesPage';
import TripsPage from './pages/account/TripsPage';
import BookingCheckoutPage from './pages/account/BookingCheckoutPage';

import AdminOverviewPage from './pages/admin/AdminOverviewPage';
import AdminDestinationsPage from './pages/admin/AdminDestinationsPage';
import AdminToursPage from './pages/admin/AdminToursPage';
import AdminHotelsPage from './pages/admin/AdminHotelsPage';
import AdminExperiencesPage from './pages/admin/AdminExperiencesPage';
import AdminEventsPage from './pages/admin/AdminEventsPage';
import AdminBookingsPage from './pages/admin/AdminBookingsPage';
import AdminUsersPage from './pages/admin/AdminUsersPage';
import AdminContentPage from './pages/admin/AdminContentPage';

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
              <Route path="/events" element={<EventsPage />} />
              <Route path="/events/:id" element={<EventDetailPage />} />
              <Route path="/food-culture" element={<FoodCulturePage />} />
              <Route path="/food-culture/:id" element={<FoodCultureDetailPage />} />
              <Route path="/regions" element={<RegionsPage />} />
              <Route path="/guide" element={<TravelGuidePage />} />

              <Route element={<RequireAuth />}>
                <Route path="/book/tour/:id" element={<BookingCheckoutPage mode="tour" />} />
                <Route path="/book/hotel/:id" element={<BookingCheckoutPage mode="hotel" />} />
              </Route>
            </Route>

            <Route element={<RequireVisitor />}>
              <Route element={<AccountLayout />}>
                <Route path="/account/profile" element={<ProfilePage />} />
                <Route path="/account/bookings" element={<BookingsPage />} />
                <Route path="/account/favorites" element={<FavoritesPage />} />
                <Route path="/account/trips" element={<TripsPage />} />
              </Route>
            </Route>

            <Route element={<RequireAdmin />}>
              <Route element={<AdminLayout />}>
                <Route path="/admin" element={<AdminOverviewPage />} />
                <Route path="/admin/destinations" element={<AdminDestinationsPage />} />
                <Route path="/admin/tours" element={<AdminToursPage />} />
                <Route path="/admin/hotels" element={<AdminHotelsPage />} />
                <Route path="/admin/experiences" element={<AdminExperiencesPage />} />
                <Route path="/admin/events" element={<AdminEventsPage />} />
                <Route path="/admin/bookings" element={<AdminBookingsPage />} />
                <Route path="/admin/users" element={<AdminUsersPage />} />
                <Route path="/admin/content" element={<AdminContentPage />} />
              </Route>
            </Route>
          </Routes>
        </BrowserRouter>
      </AppDataProvider>
    </AuthProvider>
  );
}
