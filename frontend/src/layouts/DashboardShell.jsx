import { useState, useEffect } from 'react';
import { Link, NavLink, Outlet, useNavigate } from 'react-router-dom';
import { Check, Compass, ExternalLink, Lock, LogOut, Menu, Sliders, User, X } from 'lucide-react';
import { useAuth } from '../context/AuthContext';
import { validatePassword, validatePhone, validateText, firstError } from '../services/validation';

const TRAVEL_STYLES = ['CULTURAL', 'ADVENTURE', 'LUXURY', 'BUDGET', 'FAMILY', 'SOLO', 'ECO_TOURISM'];

function UserProfileModal({ user, onClose, onSignOut }) {
  const { updateProfile, updatePreferences, changePassword, deactivateAccount } = useAuth();
  const navigate = useNavigate();

  const [tab, setTab] = useState('profile');
  const [form, setForm] = useState({
    name: user?.name || '',
    phone: user?.phone || '',
    country: user?.country || 'Ethiopia',
    bio: user?.bio || '',
  });
  const [prefs, setPrefs] = useState({
    preferredCurrency: user?.preferredCurrency || 'ETB',
    travelStyle: user?.travelStyle || 'CULTURAL',
    interestsText: (user?.travelInterests || []).join(', '),
  });
  const [pwForm, setPwForm] = useState({ currentPassword: '', newPassword: '' });

  const [savingProfile, setSavingProfile] = useState(false);
  const [savingPrefs, setSavingPrefs] = useState(false);
  const [savingPw, setSavingPw] = useState(false);
  const [savedNotice, setSavedNotice] = useState('');
  const [error, setError] = useState('');

  useEffect(() => {
    if (!user) return;
    setForm({
      name: user.name || '',
      phone: user.phone || '',
      country: user.country || 'Ethiopia',
      bio: user.bio || '',
    });
    setPrefs({
      preferredCurrency: user.preferredCurrency || 'ETB',
      travelStyle: user.travelStyle || 'CULTURAL',
      interestsText: (user.travelInterests || []).join(', '),
    });
  }, [user]);

  if (!user) return null;
  const isAdmin = user.role === 'admin';
  const joined = user.joinedAt ? String(user.joinedAt).split('T')[0] : null;

  const flashNotice = (label) => {
    setSavedNotice(label);
    setTimeout(() => setSavedNotice(''), 2400);
  };

  const handleSaveProfile = async (e) => {
    e.preventDefault();
    setError('');
    const validationError = firstError([
      validateText(form.name, 'Display name', { min: 2, max: 150 }),
      validatePhone(form.phone),
      validateText(form.country, 'Country', { required: false, max: 100 }),
      validateText(form.bio, 'Bio', { required: false, max: 500 }),
    ]);
    if (validationError) {
      setError(validationError);
      return;
    }
    setSavingProfile(true);
    try {
      await updateProfile(form);
      flashNotice('profile');
    } catch (err) {
      setError(err.message || 'Could not update profile.');
    } finally {
      setSavingProfile(false);
    }
  };

  const handleSavePrefs = async (e) => {
    e.preventDefault();
    setError('');
    const travelInterests = prefs.interestsText
      .split(',')
      .map((s) => s.trim())
      .filter(Boolean);
    if (travelInterests.length > 15) {
      setError('At most 15 travel interests are allowed.');
      return;
    }
    const longTag = travelInterests.find((tag) => tag.length > 40);
    if (longTag) {
      setError(`Interest tag "${longTag.slice(0, 20)}..." must not exceed 40 characters.`);
      return;
    }
    setSavingPrefs(true);
    try {
      await updatePreferences({
        preferredCurrency: prefs.preferredCurrency,
        travelStyle: prefs.travelStyle,
        travelInterests,
      });
      flashNotice('prefs');
    } catch (err) {
      setError(err.message || 'Could not update preferences.');
    } finally {
      setSavingPrefs(false);
    }
  };

  const handleChangePassword = async (e) => {
    e.preventDefault();
    setError('');
    const validationError = firstError([
      !pwForm.currentPassword.trim() ? 'Current password is required.' : '',
      validatePassword(pwForm.newPassword, 'New password'),
    ]);
    if (validationError) {
      setError(validationError);
      return;
    }
    setSavingPw(true);
    try {
      await changePassword(pwForm);
      setPwForm({ currentPassword: '', newPassword: '' });
      flashNotice('password');
    } catch (err) {
      setError(err.message || 'Could not change password.');
    } finally {
      setSavingPw(false);
    }
  };

  const handleDeactivate = async () => {
    if (!window.confirm('Deactivate your account? You will be signed out immediately.')) return;
    setError('');
    try {
      await deactivateAccount();
      onClose();
      navigate('/');
    } catch (err) {
      setError(err.message || 'Could not deactivate account.');
    }
  };

  return (
    <div
      className="modal d-block"
      style={{ backgroundColor: 'rgba(17,17,19,0.5)', zIndex: 1060 }}
      onClick={onClose}
    >
      <div className="modal-dialog modal-dialog-centered modal-dialog-scrollable" onClick={(e) => e.stopPropagation()}>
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
            <button
              type="button"
              onClick={() => { setTab('profile'); setError(''); }}
              className={`btn btn-sm ${tab === 'profile' ? 'btn-forest' : 'btn-outline-ink'} d-inline-flex align-items-center gap-1`}
            >
              <User size={14} /> Profile
            </button>
            <button
              type="button"
              onClick={() => { setTab('settings'); setError(''); }}
              className={`btn btn-sm ${tab === 'settings' ? 'btn-forest' : 'btn-outline-ink'} d-inline-flex align-items-center gap-1`}
            >
              <Sliders size={14} /> Settings
            </button>
            <button
              type="button"
              onClick={() => { setTab('password'); setError(''); }}
              className={`btn btn-sm ${tab === 'password' ? 'btn-forest' : 'btn-outline-ink'} d-inline-flex align-items-center gap-1`}
            >
              <Lock size={14} /> Change Password
            </button>
          </div>

          {error && <div className="alert alert-danger py-2 small">{error}</div>}

          {tab === 'profile' && (
            <>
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
                {!isAdmin && user.travelStyle && (
                  <div className="d-flex justify-content-between">
                    <span className="text-muted">Travel Style</span>
                    <span className="fw-medium text-dark">{user.travelStyle.replace('_', ' ')}</span>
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
            </>
          )}

          {tab === 'settings' && (
            <div className="border-top pt-3 d-flex flex-column gap-4">
              <form onSubmit={handleSaveProfile} noValidate className="d-flex flex-column gap-2">
                <h6 className="font-display fw-bold small text-uppercase text-muted mb-1">Account Details</h6>
                <div>
                  <label className="form-label small fw-semibold mb-1">Display Name</label>
                  <input type="text" className="form-control form-control-sm" value={form.name} onChange={(e) => setForm({ ...form, name: e.target.value })} minLength={2} maxLength={150} required />
                </div>
                <div>
                  <label className="form-label small fw-semibold mb-1">Email</label>
                  <input type="email" className="form-control form-control-sm" value={user.email} disabled />
                </div>
                <div className="row g-2">
                  <div className="col-sm-6">
                    <label className="form-label small fw-semibold mb-1">Phone</label>
                    <input type="tel" className="form-control form-control-sm" value={form.phone} onChange={(e) => setForm({ ...form, phone: e.target.value })} maxLength={40} />
                  </div>
                  <div className="col-sm-6">
                    <label className="form-label small fw-semibold mb-1">Country / Residence</label>
                    <input type="text" className="form-control form-control-sm" value={form.country} onChange={(e) => setForm({ ...form, country: e.target.value })} maxLength={100} />
                  </div>
                </div>
                <div>
                  <label className="form-label small fw-semibold mb-1">Bio</label>
                  <textarea className="form-control form-control-sm" rows={2} value={form.bio} onChange={(e) => setForm({ ...form, bio: e.target.value })} placeholder="Travel interests..." maxLength={500} />
                </div>
                <div className="d-flex align-items-center gap-2 mt-1">
                  <button type="submit" disabled={savingProfile} className="btn btn-forest btn-sm px-3">
                    {savingProfile ? 'Saving...' : 'Save Profile'}
                  </button>
                  {savedNotice === 'profile' && (
                    <span className="small text-success d-inline-flex align-items-center gap-1">
                      <Check size={14} /> Saved
                    </span>
                  )}
                </div>
              </form>

              {!isAdmin && (
                <form onSubmit={handleSavePrefs} className="border-top pt-3 d-flex flex-column gap-2">
                  <h6 className="font-display fw-bold small text-uppercase text-muted mb-1">Travel Preferences</h6>
                  <div className="row g-2">
                    <div className="col-sm-6">
                      <label className="form-label small fw-semibold mb-1">Display Currency</label>
                      <select
                        className="form-select form-select-sm"
                        value={prefs.preferredCurrency}
                        onChange={(e) => setPrefs({ ...prefs, preferredCurrency: e.target.value })}
                      >
                        <option value="ETB">ETB (Ethiopian Birr)</option>
                        <option value="USD">USD (US Dollar)</option>
                      </select>
                    </div>
                    <div className="col-sm-6">
                      <label className="form-label small fw-semibold mb-1">Travel Style</label>
                      <select
                        className="form-select form-select-sm"
                        value={prefs.travelStyle}
                        onChange={(e) => setPrefs({ ...prefs, travelStyle: e.target.value })}
                      >
                        {TRAVEL_STYLES.map((st) => (
                          <option key={st} value={st}>{st.replace('_', ' ')}</option>
                        ))}
                      </select>
                    </div>
                  </div>
                  <div>
                    <label className="form-label small fw-semibold mb-1">Interests (comma-separated)</label>
                    <input
                      type="text"
                      className="form-control form-control-sm"
                      value={prefs.interestsText}
                      onChange={(e) => setPrefs({ ...prefs, interestsText: e.target.value })}
                      placeholder="Heritage, Highlands, Coffee"
                    />
                  </div>
                  <div className="d-flex align-items-center justify-content-between gap-2 mt-1">
                    <div className="d-flex align-items-center gap-2">
                      <button type="submit" disabled={savingPrefs} className="btn btn-forest btn-sm px-3">
                        {savingPrefs ? 'Updating...' : 'Save Preferences'}
                      </button>
                      {savedNotice === 'prefs' && (
                        <span className="small text-success d-inline-flex align-items-center gap-1">
                          <Check size={14} /> Updated
                        </span>
                      )}
                    </div>
                    <button type="button" onClick={handleDeactivate} className="btn btn-link btn-sm text-danger p-0">
                      Deactivate Account
                    </button>
                  </div>
                </form>
              )}
            </div>
          )}

          {tab === 'password' && (
            <form onSubmit={handleChangePassword} noValidate className="border-top pt-3 d-flex flex-column gap-3">
              <div>
                <label className="form-label small fw-semibold mb-1">Current Password</label>
                <input
                  type="password"
                  className="form-control form-control-sm"
                  value={pwForm.currentPassword}
                  onChange={(e) => setPwForm({ ...pwForm, currentPassword: e.target.value })}
                  autoComplete="current-password"
                  required
                />
              </div>
              <div>
                <label className="form-label small fw-semibold mb-1">New Password</label>
                <input
                  type="password"
                  className="form-control form-control-sm"
                  value={pwForm.newPassword}
                  onChange={(e) => setPwForm({ ...pwForm, newPassword: e.target.value })}
                  autoComplete="new-password"
                  minLength={8}
                  maxLength={100}
                  required
                />
                <div className="form-text">8+ characters with uppercase, lowercase, and a number.</div>
              </div>
              <div className="d-flex align-items-center gap-2">
                <button type="submit" disabled={savingPw} className="btn btn-forest btn-sm px-3">
                  {savingPw ? 'Updating...' : 'Update Password'}
                </button>
                {savedNotice === 'password' && (
                  <span className="small text-success d-inline-flex align-items-center gap-1">
                    <Check size={14} /> Password updated
                  </span>
                )}
              </div>
            </form>
          )}

          <div className="d-flex justify-content-end gap-2 border-top pt-3 mt-3">
            <button type="button" onClick={onSignOut} className="btn btn-outline-danger btn-sm px-3">
              Sign Out
            </button>
            <button type="button" onClick={onClose} className="btn btn-outline-ink btn-sm px-3">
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
      <aside className="et-admin-sidebar et-admin-sidebar-sticky d-none d-lg-block flex-shrink-0">{sidebarContent}</aside>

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
        <header className="et-dashboard-topbar border-bottom px-3 px-md-4 py-3 d-flex align-items-center justify-content-between">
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
