import { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import { Check, Shield } from 'lucide-react';
import { useAuth } from '../../context/AuthContext';
import { useAppData } from '../../context/AppDataContext';

export default function ProfilePage() {
  const { currentUser, updateProfile, userFavorites, userTrips } = useAuth();
  const { bookings } = useAppData();

  const [form, setForm] = useState({
    name: currentUser?.name || '',
    phone: currentUser?.phone || '',
    country: currentUser?.country || 'Ethiopia',
    bio: currentUser?.bio || '',
  });
  const [saving, setSaving] = useState(false);
  const [savedNotice, setSavedNotice] = useState(false);
  const [error, setError] = useState('');

  useEffect(() => {
    if (currentUser) {
      setForm({
        name: currentUser.name || '',
        phone: currentUser.phone || '',
        country: currentUser.country || 'Ethiopia',
        bio: currentUser.bio || '',
      });
    }
  }, [currentUser]);

  const myBookingsCount = bookings.filter((b) => b.userId === currentUser.id).length;
  const favTotal =
    (userFavorites.destinations?.length || 0) +
    (userFavorites.experiences?.length || 0) +
    (userFavorites.tours?.length || 0) +
    (userFavorites.hotels?.length || 0);

  const handleSave = async (e) => {
    e.preventDefault();
    setError('');
    setSaving(true);
    try {
      await updateProfile(form);
      setSavedNotice(true);
      setTimeout(() => setSavedNotice(false), 2000);
    } catch (err) {
      setError(err.message || 'Could not update profile.');
    } finally {
      setSaving(false);
    }
  };

  return (
    <div>
      <div className="d-flex flex-wrap justify-content-between align-items-center gap-3 mb-4">
        <div>
          <h1 className="font-display fw-bold h3 mb-1">Traveler Profile</h1>
          <p className="text-muted small mb-0">Manage your contact details and view account activity.</p>
        </div>
        {currentUser.role === 'admin' && (
          <Link to="/admin" className="btn btn-forest btn-sm d-inline-flex align-items-center gap-2 px-3">
            <Shield size={15} /> Open Admin Console
          </Link>
        )}
      </div>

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

      <div className="et-card p-4" style={{ maxWidth: 620 }}>
        <h5 className="font-display fw-bold mb-3">Profile Details</h5>
        {error && <div className="alert alert-danger py-2 small">{error}</div>}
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
            {savedNotice && (
              <span className="small text-success d-inline-flex align-items-center gap-1">
                <Check size={15} /> Saved
              </span>
            )}
          </div>
        </form>
      </div>
    </div>
  );
}
