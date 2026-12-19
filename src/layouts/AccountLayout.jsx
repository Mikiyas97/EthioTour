import { NavLink, Outlet } from 'react-router-dom';
import { User, CalendarCheck, Heart, Map } from 'lucide-react';
import Navbar from '../components/common/Navbar';
import Footer from '../components/common/Footer';
import MobileNav from '../components/common/MobileNav';

const accountLinks = [
  { to: '/account/profile', label: 'Profile', icon: User },
  { to: '/account/bookings', label: 'My Bookings', icon: CalendarCheck },
  { to: '/account/favorites', label: 'Favorites', icon: Heart },
  { to: '/account/trips', label: 'My Trips', icon: Map },
];

export default function AccountLayout() {
  return (
    <div className="min-vh-100 d-flex flex-column bg-white">
      <Navbar />
      <div className="container py-4 flex-grow-1 pb-5 pb-md-4" style={{ paddingTop: '96px' }}>
        <div className="et-tab-track mb-4" style={{ maxWidth: 560 }}>
          {accountLinks.map((link) => (
            <NavLink
              key={link.to}
              to={link.to}
              className={({ isActive }) => `et-tab-btn text-decoration-none ${isActive ? 'active' : ''}`}
            >
              <link.icon size={15} />
              <span>{link.label}</span>
            </NavLink>
          ))}
        </div>
        <Outlet />
      </div>
      <Footer />
      <MobileNav />
    </div>
  );
}
