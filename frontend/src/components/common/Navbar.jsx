import { useState } from 'react';
import { Link, NavLink, useNavigate } from 'react-router-dom';
import { Compass, Menu, X, Heart, User, LogOut, CalendarCheck, Map } from 'lucide-react';
import { useAuth } from '../../context/AuthContext';

const publicLinks = [
  { to: '/destinations', label: 'Destinations' },
  { to: '/regions', label: 'Regions' },
  { to: '/experiences', label: 'Experiences' },
  { to: '/events', label: 'Events' },
  { to: '/food-culture', label: 'Food & Culture' },
  { to: '/tours', label: 'Tours' },
  { to: '/hotels', label: 'Hotels' },
  { to: '/guide', label: 'Travel Guide' },
];

export default function Navbar() {
  const { currentUser, signOut } = useAuth();
  const [mobileOpen, setMobileOpen] = useState(false);
  const navigate = useNavigate();

  const handleSignOut = () => {
    signOut();
    setMobileOpen(false);
    navigate('/');
  };

  return (
    <header className="et-navbar-wrap">
      <div className="et-navbar">
        <div className="et-navbar-inner">
          <Link to="/" className="d-flex align-items-center gap-2 text-decoration-none flex-shrink-0">
            <span
              className="d-inline-flex align-items-center justify-content-center rounded-3"
              style={{ width: 36, height: 36, backgroundColor: 'var(--et-accent)', color: '#ffffff' }}
            >
              <Compass size={20} />
            </span>
            <span className="font-display fw-bold fs-5" style={{ color: 'var(--et-ink)' }}>
              Ethio<span style={{ color: 'var(--et-accent)' }}>Tour</span>
            </span>
          </Link>

          <nav className="d-none d-lg-flex align-items-center gap-1" aria-label="Primary navigation">
            {publicLinks.map((item) => (
              <NavLink
                key={item.to}
                to={item.to}
                className={({ isActive }) => `et-nav-pill ${isActive ? 'active' : ''}`}
              >
                {item.label}
              </NavLink>
            ))}
          </nav>

          <div className="d-flex align-items-center gap-2 flex-shrink-0">
            {currentUser ? (
              <>
                {currentUser.role !== 'admin' && (
                  <>
                    <Link
                      to="/account/favorites"
                      className="et-icon-btn d-none d-sm-inline-flex"
                      title="Saved Favorites"
                      aria-label="Saved Favorites"
                    >
                      <Heart size={17} />
                    </Link>
                    <Link
                      to="/account/trips"
                      className="et-icon-btn d-none d-sm-inline-flex"
                      title="My Trips"
                      aria-label="My Trips"
                    >
                      <Map size={17} />
                    </Link>
                  </>
                )}
                <Link
                  to={currentUser.role === 'admin' ? '/admin' : '/account/profile'}
                  className="btn btn-sm btn-outline-ink d-inline-flex align-items-center gap-2 px-3 py-2"
                >
                  <User size={15} />
                  <span className="d-none d-md-inline">
                    {currentUser.role === 'admin' ? 'Admin Console' : currentUser.name.split(' ')[0]}
                  </span>
                </Link>
                <button
                  type="button"
                  onClick={handleSignOut}
                  className="et-icon-btn d-none d-md-inline-flex"
                  title="Sign Out"
                  aria-label="Sign Out"
                >
                  <LogOut size={16} />
                </button>
              </>
            ) : (
              <>
                <Link to="/login" className="btn btn-sm btn-outline-ink px-3 py-2 d-none d-sm-inline-flex">
                  Sign In
                </Link>
                <Link to="/signup" className="btn btn-sm btn-forest px-3 py-2">
                  Get Started
                </Link>
              </>
            )}

            <button
              type="button"
              onClick={() => setMobileOpen((prev) => !prev)}
              className="et-icon-btn d-lg-none"
              aria-label="Toggle menu"
            >
              {mobileOpen ? <X size={18} /> : <Menu size={18} />}
            </button>
          </div>
        </div>
      </div>

      {mobileOpen && (
        <div className="d-lg-none et-mobile-drawer p-3">
          <div className="d-flex flex-column gap-1">
            {publicLinks.map((item) => (
              <NavLink
                key={item.to}
                to={item.to}
                onClick={() => setMobileOpen(false)}
                className={({ isActive }) =>
                  `px-3 py-2 rounded-3 text-decoration-none fw-medium ${
                    isActive ? 'bg-light text-danger' : 'text-dark'
                  }`
                }
              >
                {item.label}
              </NavLink>
            ))}
            {currentUser ? (
              <>
                <hr className="my-2" />
                {currentUser.role === 'admin' ? (
                  <Link
                    to="/admin"
                    onClick={() => setMobileOpen(false)}
                    className="px-3 py-2 rounded-3 text-decoration-none fw-semibold"
                    style={{ color: 'var(--et-accent)' }}
                  >
                    Admin Console
                  </Link>
                ) : (
                  <Link
                    to="/account/bookings"
                    onClick={() => setMobileOpen(false)}
                    className="px-3 py-2 rounded-3 text-decoration-none text-dark d-flex align-items-center gap-2"
                  >
                    <CalendarCheck size={16} /> My Bookings
                  </Link>
                )}
                <button
                  type="button"
                  onClick={handleSignOut}
                  className="btn btn-outline-ink btn-sm mt-2"
                >
                  Sign Out
                </button>
              </>
            ) : (
              <Link
                to="/login"
                onClick={() => setMobileOpen(false)}
                className="btn btn-outline-ink btn-sm mt-2"
              >
                Sign In
              </Link>
            )}
          </div>
        </div>
      )}
    </header>
  );
}
