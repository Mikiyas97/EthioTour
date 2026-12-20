import { useState, useEffect } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { Check, Shield, Lock, Sliders } from 'lucide-react';
import { useAuth } from '../../context/AuthContext';
import { useAppData } from '../../context/AppDataContext';

const TRAVEL_STYLES = ['CULTURAL', 'ADVENTURE', 'LUXURY', 'BUDGET', 'FAMILY', 'SOLO', 'ECO_TOURISM'];
const PASSWORD_PATTERN = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d).{8,100}$/;

export default function ProfilePage() {
  const {
    currentUser,
    updateProfile,
    updatePreferences,
    changePassword,
    deactivateAccount,
    userFavorites,
    userTrips,
  } = useAuth();
  const { bookings } = useAppData();
  const navigate = useNavigate();

  const [form, setForm] = useState({
    name: currentUser?.name || '',
    phone: currentUser?.phone || '',
    country: currentUser?.country || 'Ethiopia',
    bio: currentUser?.bio || '',
  });
  const [prefs, setPrefs] = useState({
    preferredCurrency: currentUser?.preferredCurrency || 'ETB',
    travelStyle: currentUser?.travelStyle || 'CULTURAL',
    interestsText: (currentUser?.travelInterests || []).join(', '),
  });
  const [pwForm, setPwForm] = useState({ currentPassword: '', newPassword: '' });

  const [saving, setSaving] = useState(false);
  const [savingPrefs, setSavingPrefs] = useState(false);
  const [savingPw, setSavingPw] = useState(false);
  const [savedNotice, setSavedNotice] = useState('');
  const [error, setError] = useState('');

  useEffect(() => {
    if (currentUser) {
      setForm({
        name: currentUser.name || '',
        phone: currentUser.phone || '',
        country: currentUser.country || 'Ethiopia',
        bio: currentUser.bio || '',
      });
      setPrefs({
        preferredCurrency: currentUser.preferredCurrency || 'ETB',
        travelStyle: currentUser.travelStyle || 'CULTURAL',
        interestsText: (currentUser.travelInterests || []).join(', '),
      });
    }
  }, [currentUser]);

  const myBookingsCount = bookings.filter((b) => b.userId === currentUser.id).length;
  const favTotal =
    (userFavorites.destinations?.length || 0) +
    (userFavorites.experiences?.length || 0) +
    (userFavorites.tours?.length || 0) +
    (userFavorites.hotels?.length || 0);

  const flashNotice = (label) => {
    setSavedNotice(label);
    setTimeout(() => setSavedNotice(''), 2400);
  };

  const handleSave = async (e) => {
    e.preventDefault();
    setError('');
    setSaving(true);
    try {
      await updateProfile(form);
      flashNotice('profile');
    } catch (err) {
      setError(err.message || 'Could not update profile.');
    } finally {
      setSaving(false);
    }
  };

  const handleSavePrefs = async (e) => {
    e.preventDefault();
    setError('');
    setSavingPrefs(true);
    try {
      const travelInterests = prefs.interestsText
        .split(',')
        .map((s) => s.trim())
        .filter(Boolean);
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
    if (!PASSWORD_PATTERN.test(pwForm.newPassword)) {
      setError('New password must be 8+ characters with uppercase, lowercase, and a number.');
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
      navigate('/');
    } catch (err) {
      setError(err.message || 'Could not deactivate account.');
    }
  };

  return (
    <div>
      <div className="d-flex flex-wrap justify-content-between align-items-center gap-3 mb-4">
        <div>
          <h1 className="font-display fw-bold h3 mb-1">Traveler Profile</h1>
          <p className="text-muted small mb-0">Manage your contact details, travel preferences, and security.</p>
        </div>
        {currentUser.role === 'admin' && (
          <Link to="/admin" className="btn btn-forest btn-sm d-inline-flex align-items-center gap-2 px-3">
            <Shield size={15} /> Open Admin Console
          </Link>
        )}
      </div>

      {error && <div className="alert alert-danger py-2 small">{error}</div>}

      <div className="row g-3 mb-4">
        <div className="col-4">
          <div className="et-card p-3 text-center">
            <div className="font-display fw-bold fs-4">{myBookingsCount}</div>
            <div className="small text-muted">Bookings</div>
          </div>
        </div>
        <div className="col-4">
          <div className="et-card p-3 text-center">
            <div className="font-display fw-bold fs-4">{favTotal}</div>
            <div className="small text-muted">Saved Items</div>
          </div>
        </div>
        <div className="col-4">
          <div className="et-card p-3 text-center">
            <div className="font-display fw-bold fs-4">{userTrips.length}</div>
            <div className="small text-muted">Trip Plans</div>
          </div>
        </div>
      </div>

      <div className="row g-4">
        <div className="col-lg-6">
          <div className="et-card p-4 h-100">
            <h5 className="font-display fw-bold mb-3">Profile Details</h5>
            <form onSubmit={handleSave} className="d-flex flex-column gap-3">
              <div>
                <label className="form-label small fw-semibold">Display Name</label>
                <input type="text" className="form-control" value={form.name} onChange={(e) => setForm({ ...form, name: e.target.value })} required />
              </div>
              <div>
                <label className="form-label small fw-semibold">Email</label>
                <input type="email" className="form-control" value={currentUser.email} disabled />
              </div>
              <div className="row g-3">
                <div className="col-sm-6">
                  <label className="form-label small fw-semibold">Phone</label>
                  <input type="text" className="form-control" value={form.phone} onChange={(e) => setForm({ ...form, phone: e.target.value })} />
                </div>
                <div className="col-sm-6">
                  <label className="form-label small fw-semibold">Country / Residence</label>
                  <input type="text" className="form-control" value={form.country} onChange={(e) => setForm({ ...form, country: e.target.value })} />
                </div>
              </div>
              <div>
                <label className="form-label small fw-semibold">Bio</label>
                <textarea className="form-control" rows={2} value={form.bio} onChange={(e) => setForm({ ...form, bio: e.target.value })} placeholder="Travel interests..." />
              </div>
              <div className="d-flex align-items-center gap-3 mt-1">
                <button type="submit" disabled={saving} className="btn btn-forest px-4">
                  {saving ? 'Saving...' : 'Save Changes'}
                </button>
                {savedNotice === 'profile' && (
                  <span className="small text-success d-inline-flex align-items-center gap-1">
                    <Check size={15} /> Saved
                  </span>
                )}
              </div>
            </form>
          </div>
        </div>

        <div className="col-lg-6 d-flex flex-column gap-4">
          <div className="et-card p-4">
            <h5 className="font-display fw-bold mb-3 d-flex align-items-center gap-2">
              <Sliders size={17} style={{ color: 'var(--et-accent)' }} /> Travel Preferences
            </h5>
            <form onSubmit={handleSavePrefs} className="d-flex flex-column gap-3">
              <div className="row g-3">
                <div className="col-sm-6">
                  <label className="form-label small fw-semibold">Display Currency</label>
                  <select
                    className="form-select"
                    value={prefs.preferredCurrency}
                    onChange={(e) => setPrefs({ ...prefs, preferredCurrency: e.target.value })}
                  >
                    <option value="ETB">ETB (Ethiopian Birr)</option>
                    <option value="USD">USD (US Dollar)</option>
                  </select>
                </div>
                <div className="col-sm-6">
                  <label className="form-label small fw-semibold">Travel Style</label>
                  <select
                    className="form-select"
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
                <label className="form-label small fw-semibold">Interests (comma-separated)</label>
                <input
                  type="text"
                  className="form-control"
                  value={prefs.interestsText}
                  onChange={(e) => setPrefs({ ...prefs, interestsText: e.target.value })}
                  placeholder="Heritage, Highlands, Coffee"
                />
              </div>
              <div className="d-flex align-items-center gap-3">
                <button type="submit" disabled={savingPrefs} className="btn btn-forest btn-sm px-4">
                  {savingPrefs ? 'Updating...' : 'Save Preferences'}
                </button>
                {savedNotice === 'prefs' && (
                  <span className="small text-success d-inline-flex align-items-center gap-1">
                    <Check size={15} /> Preferences updated
                  </span>
                )}
              </div>
            </form>
          </div>

          <div className="et-card p-4">
            <h5 className="font-display fw-bold mb-3 d-flex align-items-center gap-2">
              <Lock size={17} style={{ color: 'var(--et-accent)' }} /> Change Password
            </h5>
            <form onSubmit={handleChangePassword} className="d-flex flex-column gap-3">
              <div>
                <label className="form-label small fw-semibold">Current Password</label>
                <input
                  type="password"
                  className="form-control form-control-sm"
                  value={pwForm.currentPassword}
                  onChange={(e) => setPwForm({ ...pwForm, currentPassword: e.target.value })}
                  required
                />
              </div>
              <div>
                <label className="form-label small fw-semibold">New Password</label>
                <input
                  type="password"
                  className="form-control form-control-sm"
                  value={pwForm.newPassword}
                  onChange={(e) => setPwForm({ ...pwForm, newPassword: e.target.value })}
                  required
                />
                <div className="form-text">8+ characters with uppercase, lowercase, and a number.</div>
              </div>
              <div className="d-flex align-items-center justify-content-between gap-2">
                <div className="d-flex align-items-center gap-2">
                  <button type="submit" disabled={savingPw} className="btn btn-outline-ink btn-sm px-3">
                    {savingPw ? 'Updating...' : 'Update Password'}
                  </button>
                  {savedNotice === 'password' && (
                    <span className="small text-success d-inline-flex align-items-center gap-1">
                      <Check size={15} /> Updated
                    </span>
                  )}
                </div>
                <button type="button" onClick={handleDeactivate} className="btn btn-link btn-sm text-danger p-0">
                  Deactivate Account
                </button>
              </div>
            </form>
          </div>
        </div>
      </div>
    </div>
  );
}
