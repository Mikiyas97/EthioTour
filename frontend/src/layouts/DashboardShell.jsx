import { useState } from 'react';
import { Link, NavLink, Outlet, useNavigate } from 'react-router-dom';
import { Compass, ExternalLink, LogOut, Menu, User, X } from 'lucide-react';
import { useAuth } from '../context/AuthContext';

function UserProfileModal({ user, onClose, onSignOut }) {
  if (!user) return null;
  const isAdmin = user.role === 'admin';
  const joined = user.joinedAt ? String(user.joinedAt).split('T')[0] : null;

  return (
    <div
      className="modal d-block"
      style={{ backgroundColor: 'rgba(17,17,19,0.5)', zIndex: 1060 }}
      onClick={onClose}
    >
      <div className="modal-dialog modal-dialog-centered" onClick={(e) => e.stopPropagation()}>
        <div className="modal-content rounded-4 bg-white p-4 border">
          <div className="d-flex justify-content-between align-items-start gap-3 mb-3">
            <div className="d-flex align-items-center gap-3">
              <span
                className="d-inline-flex align-items-center justify-content-center rounded-circle flex-shrink-0"
                style={{ width: 46, height: 46, backgroundColor: 'var(--et-accent-soft)', color: 'var(--et-accent)' }}
              >
                <User size={22} />
              </span>
              <div>
                <h5 className="font-display fw-bold mb-0">{user.name || user.fullName}</h5>
                <div className="small text-muted">{user.email}</div>
              </div>
            </div>
            <button type="button" className="btn-close" onClick={onClose} aria-label="Close" />
          </div>

          <div className="d-flex flex-wrap gap-2 mb-3">
            <span
              className="badge rounded-pill px-3 py-1 text-uppercase"
              style={{ backgroundColor: 'var(--et-accent)', color: '#ffffff', fontSize: '0.72rem' }}
            >
              {isAdmin ? 'Admin' : 'Visitor'}
            </span>
            <span className="badge rounded-pill px-3 py-1 bg-success-subtle text-success text-capitalize" style={{ fontSize: '0.72rem' }}>
              {user.status || 'active'}
            </span>
          </div>

          <div className="border-top pt-3 d-flex flex-column gap-2 small">
            <div className="d-flex justify-content-between">
              <span className="text-muted">Full Name</span>
              <span className="fw-semibold text-dark">{user.fullName || user.name}</span>
            </div>
            <div className="d-flex justify-content-between">
              <span className="text-muted">Phone</span>
              <span className="fw-medium text-dark">{user.phone || 'Not provided'}</span>
            </div>
            <div className="d-flex justify-content-between">
              <span className="text-muted">Country</span>
              <span className="fw-medium text-dark">{user.country || 'Ethiopia'}</span>
            </div>
            {!isAdmin && user.preferredCurrency && (
              <div className="d-flex justify-content-between">
                <span className="text-muted">Preferred Currency</span>
                <span className="fw-medium text-dark">{user.preferredCurrency}</span>
              </div>
            )}
            {joined && (
              <div className="d-flex justify-content-between">
                <span className="text-muted">Member Since</span>
                <span className="fw-medium text-dark">{joined}</span>
              </div>
            )}
            {user.bio && (
              <div className="border-top pt-2 mt-1">
                <div className="text-muted mb-1">Bio</div>
                <div className="text-dark">{user.bio}</div>
              </div>
            )}
          </div>

          <div className="d-flex justify-content-end gap-2 border-top pt-3 mt-3">
            {!isAdmin && (
              <Link to="/account/profile" onClick={onClose} className="btn btn-outline-ink btn-sm px-3">
                Edit Profile
              </Link>
            )}
            <button type="button" onClick={onSignOut} className="btn btn-outline-danger btn-sm px-3">
              Sign Out
            </button>
            <button type="button" onClick={onClose} className="btn btn-forest btn-sm px-3">
              Close
            </button>
          </div>
        </div>
      </div>
    </div>
  );
}

export default function DashboardShell({
  brandSubtitle,
  brandTo,
  headerTitle,
  navItems,
  publicLinkTo = '/',
  publicLinkLabel = 'View Public Site',
  signOutRedirect = '/login',
}) {
  const { currentUser, signOut } = useAuth();
  const [sidebarOpen, setSidebarOpen] = useState(false);
  const [profileOpen, setProfileOpen] = useState(false);
  const navigate = useNavigate();

  const handleSignOut = async () => {
    setProfileOpen(false);
    await signOut();
    navigate(signOutRedirect);
  };

  const rolePrefix = currentUser?.role === 'admin' ? 'Admin' : 'Traveler';

  const sidebarContent = (
    <div className="d-flex flex-column h-100 p-3">
      <div className="d-flex align-items-center justify-content-between mb-4 px-2">
        <Link to={brandTo} className="d-flex align-items-center gap-2 text-decoration-none">
          <span
            className="d-inline-flex align-items-center justify-content-center rounded-3"
            style={{ width: 32, height: 32, backgroundColor: 'var(--et-accent)', color: '#ffffff' }}
          >
            <Compass size={18} />
          </span>
          <div>
            <span className="font-display fw-bold text-dark d-block lh-1">EthioTour</span>
            <small className="text-muted" style={{ fontSize: '0.7rem' }}>{brandSubtitle}</small>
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

      <nav className="d-flex flex-column gap-1 flex-grow-1" aria-label="Dashboard navigation">
        {navItems.map((item) => (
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
        <Link to={publicLinkTo} className="btn btn-sm btn-outline-ink d-flex align-items-center justify-content-center gap-2">
          <ExternalLink size={14} /> {publicLinkLabel}
        </Link>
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
      <aside className="et-admin-sidebar d-none d-lg-block flex-shrink-0">{sidebarContent}</aside>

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

      <div className="flex-grow-1 d-flex flex-column min-w-0 bg-white">
        <header className="border-bottom bg-white px-3 px-md-4 py-3 d-flex align-items-center justify-content-between">
          <div className="d-flex align-items-center gap-2">
            <button
              type="button"
              className="et-icon-btn d-lg-none"
              onClick={() => setSidebarOpen(true)}
              aria-label="Open menu"
            >
              <Menu size={18} />
            </button>
            <span className="small text-muted fw-medium">{headerTitle}</span>
          </div>

          <button
            type="button"
            onClick={() => setProfileOpen(true)}
            className="btn btn-sm rounded-pill border bg-white text-dark d-inline-flex align-items-center gap-2 px-3 py-1.5"
            aria-label="View account details"
          >
            <span
              className="d-inline-flex align-items-center justify-content-center rounded-circle"
              style={{ width: 22, height: 22, backgroundColor: 'var(--et-accent-soft)', color: 'var(--et-accent)' }}
            >
              <User size={13} />
            </span>
            <span className="small fw-medium">
              {rolePrefix}: {currentUser?.name || 'Account'}
            </span>
          </button>
        </header>

        <main className="p-3 p-md-4 flex-grow-1 bg-white">
          <Outlet />
        </main>
      </div>

      {profileOpen && (
        <UserProfileModal
          user={currentUser}
          onClose={() => setProfileOpen(false)}
          onSignOut={handleSignOut}
        />
      )}
    </div>
  );
}
