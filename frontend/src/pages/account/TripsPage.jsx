import { useState } from 'react';
import { Link } from 'react-router-dom';
import { Map, Plus, Trash2, Calendar } from 'lucide-react';
import { useAuth } from '../../context/AuthContext';
import { useAppData } from '../../context/AppDataContext';
import { EmptyState } from '../../components/common/CommonUI';

export default function TripsPage() {
  const { userTrips, createTrip, deleteTrip, removeItemFromTrip } = useAuth();
  const { destinations, experiences, tours, hotels } = useAppData();

  const [showNew, setShowNew] = useState(false);
  const [form, setForm] = useState({ title: '', startDate: '', endDate: '', notes: '' });
  const [submitting, setSubmitting] = useState(false);
  const [error, setError] = useState('');

  const resolveItem = (entry) => {
    if (entry.kind === 'destination') {
      const d = destinations.find((x) => x.id === entry.itemId);
      const name = d?.name || entry.itemSummary?.name;
      return name ? { name, to: `/destinations/${entry.itemId}`, badge: 'Destination' } : null;
    }
    if (entry.kind === 'experience') {
      const e = experiences.find((x) => x.id === entry.itemId);
      const name = e?.title || entry.itemSummary?.name;
      return name ? { name, to: `/experiences/${entry.itemId}`, badge: 'Experience' } : null;
    }
    if (entry.kind === 'tour') {
      const t = tours.find((x) => x.id === entry.itemId);
      const name = t?.title || entry.itemSummary?.name;
      return name ? { name, to: `/tours/${entry.itemId}`, badge: 'Tour' } : null;
    }
    const h = hotels.find((x) => x.id === entry.itemId);
    const name = h?.name || entry.itemSummary?.name;
    return name ? { name, to: `/hotels/${entry.itemId}`, badge: 'Hotel' } : null;
  };

  const handleCreate = async (e) => {
    e.preventDefault();
    if (!form.title.trim()) return;
    setError('');
    setSubmitting(true);
    try {
      await createTrip(form);
      setForm({ title: '', startDate: '', endDate: '', notes: '' });
      setShowNew(false);
    } catch (err) {
      setError(err.message || 'Could not create trip.');
    } finally {
      setSubmitting(false);
    }
  };

  const handleDeleteTrip = async (tripId) => {
    setError('');
    try {
      await deleteTrip(tripId);
    } catch (err) {
      setError(err.message || 'Could not delete trip.');
    }
  };

  const handleRemoveItem = async (tripId, entryId) => {
    setError('');
    try {
      await removeItemFromTrip(tripId, entryId);
    } catch (err) {
      setError(err.message || 'Could not remove stop.');
    }
  };

  return (
    <div>
      <div className="d-flex justify-content-between align-items-center gap-3 mb-4">
        <div>
          <h1 className="font-display fw-bold h3 mb-1">My Trips &amp; Itineraries</h1>
          <p className="text-muted small mb-0">Organize destinations, stays, and experiences into travel plans.</p>
        </div>
        <button type="button" onClick={() => setShowNew((v) => !v)} className="btn btn-forest btn-sm px-3 d-inline-flex align-items-center gap-1">
          <Plus size={16} /> New Trip
        </button>
      </div>

      {error && <div className="alert alert-danger py-2 small">{error}</div>}

      {showNew && (
        <form onSubmit={handleCreate} className="et-card p-4 mb-4">
          <h6 className="font-display fw-bold mb-3">Create Trip Plan</h6>
          <div className="row g-3">
            <div className="col-md-6">
              <label className="form-label small fw-semibold">Trip Title</label>
              <input type="text" className="form-control" value={form.title} onChange={(e) => setForm({ ...form, title: e.target.value })} placeholder="e.g., Southern Rift Valley Loop" required />
            </div>
            <div className="col-6 col-md-3">
              <label className="form-label small fw-semibold">Start Date</label>
              <input type="date" className="form-control" value={form.startDate} onChange={(e) => setForm({ ...form, startDate: e.target.value })} />
            </div>
            <div className="col-6 col-md-3">
              <label className="form-label small fw-semibold">End Date</label>
              <input type="date" className="form-control" value={form.endDate} onChange={(e) => setForm({ ...form, endDate: e.target.value })} />
            </div>
            <div className="col-12">
              <label className="form-label small fw-semibold">Notes</label>
              <input type="text" className="form-control" value={form.notes} onChange={(e) => setForm({ ...form, notes: e.target.value })} placeholder="Optional travel notes..." />
            </div>
          </div>
          <div className="d-flex gap-2 mt-3">
            <button type="submit" disabled={submitting} className="btn btn-forest btn-sm px-4">
              {submitting ? 'Creating...' : 'Create Trip'}
            </button>
            <button type="button" onClick={() => setShowNew(false)} className="btn btn-outline-ink btn-sm">Cancel</button>
          </div>
        </form>
      )}

      {userTrips.length > 0 ? (
        <div className="d-flex flex-column gap-4">
          {userTrips.map((trip) => (
            <div key={trip.id} className="et-card p-4">
              <div className="d-flex justify-content-between align-items-start gap-3 mb-2">
                <div>
                  <h5 className="font-display fw-bold mb-1">{trip.title}</h5>
                  {(trip.startDate || trip.endDate) && (
                    <div className="small text-muted d-inline-flex align-items-center gap-1">
                      <Calendar size={13} /> {trip.startDate || 'TBD'} → {trip.endDate || 'TBD'}
                    </div>
                  )}
                  {trip.notes && <p className="small text-muted mt-1 mb-0">{trip.notes}</p>}
                </div>
                <button type="button" onClick={() => handleDeleteTrip(trip.id)} className="btn btn-outline-danger btn-sm" aria-label="Delete trip">
                  <Trash2 size={14} />
                </button>
              </div>

              <div className="border-top pt-3 mt-3">
                {trip.items.length > 0 ? (
                  <div className="d-flex flex-column gap-2">
                    {trip.items.map((entry) => {
                      const info = resolveItem(entry);
                      if (!info) return null;
                      return (
                        <div key={entry.id} className="d-flex align-items-center justify-content-between border rounded-3 px-3 py-2">
                          <div className="d-flex align-items-center gap-2">
                            <span className="badge bg-light text-dark border" style={{ fontSize: '0.7rem' }}>{info.badge}</span>
                            <Link to={info.to} className="text-decoration-none fw-medium text-dark small">{info.name}</Link>
                          </div>
                          <button type="button" onClick={() => handleRemoveItem(trip.id, entry.id)} className="btn btn-link btn-sm text-danger p-0">
                            Remove
                          </button>
                        </div>
                      );
                    })}
                  </div>
                ) : (
                  <p className="small text-muted mb-0">No stops yet — use “Add to Trip” on any destination, tour, or hotel page.</p>
                )}
              </div>
            </div>
          ))}
        </div>
      ) : (
        <EmptyState
          icon={Map}
          title="No trip itineraries yet"
          description="Create a trip board and add Ethiopian destinations, hotels, and tours."
          action={<button type="button" onClick={() => setShowNew(true)} className="btn btn-forest btn-sm px-4">Create First Trip</button>}
        />
      )}
    </div>
  );
}
