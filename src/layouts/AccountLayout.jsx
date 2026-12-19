import { Link, NavLink, Outlet, useNavigate } from 'react-router-dom';
import { User, CalendarCheck, Heart, Map, Compass, ArrowLeft, LogOut } from 'lucide-react';
import { useAuth } from '../context/AuthContext';

const accountLinks = [
  { to: '/account/profile', label: 'Profile', icon: User },
  { to: '/account/bookings', label: 'My Bookings', icon: CalendarCheck },
  { to: '/account/favorites', label: 'Favorites', icon: Heart },
  { to: '/account/trips', label: 'My Trips', icon: Map },
];

export default function AccountLayout() {
  const { currentUser, signOut } = useAuth();
  const navigate = useNavigate();

  const handleSignOut = () => {
    signOut();
    navigate('/');
  };

  return (
    <div className="min-vh-100 d-flex flex-column bg-white">
      <header className="border-bottom bg-white">
        <div className="container py-3 d-flex align-items-center justify-content-between gap-3">
          <Link to="/" className="d-flex align-items-center gap-2 text-decoration-none">
            <span
              className="d-inline-flex align-items-center justify-content-center rounded-3"
              style={{ width: 34, height: 34, backgroundColor: 'var(--et-accent)', color: '#ffffff' }}
            >
              <Compass size={18} />
            </span>
            <span className="font-display fw-bold fs-5 text-dark">
              Ethio<span style={{ color: 'var(--et-accent)' }}>Tour</span>
            </span>
          </Link>

          <div className="d-flex align-items-center gap-2">
            <Link to="/destinations" className="btn btn-sm btn-outline-ink d-inline-flex align-items-center gap-1 px-3 py-2">
              <ArrowLeft size={14} /> Explore
            </Link>
            <button
              type="button"
              onClick={handleSignOut}
              className="btn btn-sm btn-outline-danger d-inline-flex align-items-center gap-1 px-3 py-2"
            >
              <LogOut size={14} /> Sign Out
            </button>
          </div>
        </div>
      </header>

      <div className="container py-4 flex-grow-1">
        <div className="d-flex flex-wrap align-items-center justify-content-between gap-3 mb-4">
          <div className="et-tab-track" style={{ maxWidth: 560 }}>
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
          {currentUser && (
            <span className="small text-muted">
              Signed in as <strong className="text-dark">{currentUser.name}</strong>
            </span>
          )}
        </div>
        <Outlet />
      </div>
    </div>
  );
}
