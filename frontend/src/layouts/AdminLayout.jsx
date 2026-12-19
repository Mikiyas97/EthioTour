import { useState } from 'react';
import { Link, NavLink, Outlet, useNavigate } from 'react-router-dom';
import {
  LayoutDashboard,
  MapPin,
  Briefcase,
  Building2,
  Sparkles,
  CalendarCheck,
  Users,
  SlidersHorizontal,
  ExternalLink,
  LogOut,
  Menu,
  X,
  Compass,
  RotateCcw,
} from 'lucide-react';
import { useAuth } from '../context/AuthContext';
import { useAppData } from '../context/AppDataContext';

const adminNav = [
  { to: '/admin', label: 'Dashboard', icon: LayoutDashboard, end: true },
  { to: '/admin/destinations', label: 'Destinations', icon: MapPin },
  { to: '/admin/tours', label: 'Tour Packages', icon: Briefcase },
  { to: '/admin/hotels', label: 'Hotels & Rooms', icon: Building2 },
  { to: '/admin/experiences', label: 'Experiences', icon: Sparkles },
  { to: '/admin/bookings', label: 'Bookings', icon: CalendarCheck },
  { to: '/admin/users', label: 'Users', icon: Users },
  { to: '/admin/content', label: 'Content', icon: SlidersHorizontal },
];

export default function AdminLayout() {
  const { currentUser, signOut, resetAuthSeed } = useAuth();
  const { resetAllData } = useAppData();
  const [sidebarOpen, setSidebarOpen] = useState(false);
  const navigate = useNavigate();

  const handleSignOut = () => {
    signOut();
    navigate('/login');
  };

  const handleResetDemo = () => {
    if (window.confirm('Reset all destinations, tours, hotels, bookings, and content to initial demo seed?')) {
      resetAllData();
      resetAuthSeed();
      navigate('/login');
    }
  };

  const sidebarContent = (
    <div className="d-flex flex-column h-100 p-3">
      <div className="d-flex align-items-center justify-content-between mb-4 px-2">
        <Link to="/admin" className="d-flex align-items-center gap-2 text-decoration-none">
          <span
            className="d-inline-flex align-items-center justify-content-center rounded-3"
            style={{ width: 32, height: 32, backgroundColor: 'var(--et-accent)', color: '#ffffff' }}
          >
            <Compass size={18} />
          </span>
          <div>
            <span className="font-display fw-bold text-dark d-block lh-1">EthioTour</span>
            <small className="text-muted" style={{ fontSize: '0.7rem' }}>Admin Console</small>
          </div>
        </Link>
        <button
          type="button"
          className="btn btn-sm d-lg-none"
          onClick={() => setSidebarOpen(false)}
          aria-label="Close sidebar"
        >
          <X size={18} />
        </button>
      </div>

      <nav className="d-flex flex-column gap-1 flex-grow-1" aria-label="Admin navigation">
        {adminNav.map((item) => (
          <NavLink
            key={item.to}
            to={item.to}
            end={item.end}
            onClick={() => setSidebarOpen(false)}
            className={({ isActive }) => `et-admin-nav-link ${isActive ? 'active' : ''}`}
          >
            <item.icon size={17} />
            <span>{item.label}</span>
          </NavLink>
        ))}
      </nav>

      <div className="border-top pt-3 d-flex flex-column gap-2">
        <Link to="/" className="btn btn-sm btn-outline-ink d-flex align-items-center justify-content-center gap-2">
          <ExternalLink size={14} /> View Public Site
        </Link>
        <button
          type="button"
          onClick={handleResetDemo}
          className="btn btn-sm btn-outline-ink d-flex align-items-center justify-content-center gap-2 text-muted"
        >
          <RotateCcw size={14} /> Reset Demo Data
        </button>
        <button
          type="button"
          onClick={handleSignOut}
          className="btn btn-sm btn-outline-danger d-flex align-items-center justify-content-center gap-2"
        >
          <LogOut size={14} /> Sign Out
        </button>
      </div>
    </div>
  );

  return (
    <div className="min-vh-100 d-flex bg-white">
      {/* Desktop Sidebar */}
      <aside className="et-admin-sidebar d-none d-lg-block flex-shrink-0">{sidebarContent}</aside>

      {/* Mobile Drawer Sidebar */}
      {sidebarOpen && (
        <div
          className="position-fixed top-0 start-0 w-100 h-100 d-lg-none"
          style={{ zIndex: 1050, backgroundColor: 'rgba(17,17,19,0.4)' }}
          onClick={() => setSidebarOpen(false)}
        >
          <div className="et-admin-sidebar h-100 bg-white" onClick={(e) => e.stopPropagation()}>
            {sidebarContent}
          </div>
        </div>
      )}

      {/* Main Content */}
      <div className="flex-grow-1 d-flex flex-column min-w-0 bg-white">
        <header className="border-bottom bg-white px-3 px-md-4 py-3 d-flex align-items-center justify-content-between">
          <div className="d-flex align-items-center gap-2">
            <button
              type="button"
              className="et-icon-btn d-lg-none"
              onClick={() => setSidebarOpen(true)}
              aria-label="Open admin menu"
            >
              <Menu size={18} />
            </button>
            <span className="small text-muted fw-medium">EthioTour Management</span>
          </div>
          <div className="d-flex align-items-center gap-2">
            <span className="badge rounded-pill border text-dark bg-white px-3 py-1.5">
              Admin: {currentUser?.name || 'Administrator'}
            </span>
          </div>
        </header>

        <main className="p-3 p-md-4 flex-grow-1 bg-white">
          <Outlet />
        </main>
      </div>
    </div>
  );
}
