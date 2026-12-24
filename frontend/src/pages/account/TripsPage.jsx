import { useState } from 'react';
import { Link } from 'react-router-dom';
import { Map as MapIcon, Plus, Trash2, Calendar, Edit2, Printer } from 'lucide-react';
import { useAuth } from '../../context/AuthContext';
import { useAppData } from '../../context/AppDataContext';
import { EmptyState } from '../../components/common/CommonUI';
import { validateDateRange, validatePositiveNumber, validateText, firstError } from '../../services/validation';

const STOP_KINDS = [
  { value: 'destination', label: 'Destination' },
  { value: 'hotel', label: 'Hotel' },
  { value: 'tour', label: 'Tour' },
  { value: 'experience', label: 'Experience' },
];

export default function TripsPage() {
  const { userTrips, createTrip, updateTrip, deleteTrip, addItemToTrip, removeItemFromTrip } = useAuth();
  const { destinations, experiences, tours, hotels } = useAppData();

  const [showNew, setShowNew] = useState(false);
  const [form, setForm] = useState({ title: '', startDate: '', endDate: '', notes: '' });
  const [submitting, setSubmitting] = useState(false);

  const [editingTripId, setEditingTripId] = useState(null);
  const [editForm, setEditForm] = useState({ title: '', startDate: '', endDate: '', notes: '' });
  const [savingEdit, setSavingEdit] = useState(false);

  const [addingTripId, setAddingTripId] = useState(null);
  const [stopForm, setStopForm] = useState({ kind: 'destination', itemId: '', dayNumber: 1 });
  const [addingStop, setAddingStop] = useState(false);
  const [error, setError] = useState('');

  const getOptionsForKind = (trip, kind) => {
    const existingIds = new Set(
      trip.items.filter((i) => i.kind === kind).map((i) => i.itemId)
    );
    const source =
      kind === 'destination'
        ? destinations.map((d) => ({ id: d.id, label: d.name, published: d.isPublished }))
        : kind === 'hotel'
        ? hotels.map((h) => ({ id: h.id, label: h.name, published: h.isPublished }))
        : kind === 'tour'
        ? tours.map((t) => ({ id: t.id, label: t.title, published: t.isPublished }))
        : experiences.map((e) => ({ id: e.id, label: e.title, published: e.isPublished }));

    return source.filter((item) => item.published && !existingIds.has(item.id));
  };

  const openAddStop = (trip) => {
    setError('');
    setEditingTripId(null);
    const opts = getOptionsForKind(trip, 'destination');
    const maxDay = trip.items.reduce((m, i) => Math.max(m, i.dayNumber || 1), 0);
    setAddingTripId(trip.id);
    setStopForm({
      kind: 'destination',
      itemId: opts[0]?.id || '',
      dayNumber: Math.max(1, maxDay + 1),
    });
  };

  const openEditTrip = (trip) => {
    setError('');
    setAddingTripId(null);
    setEditingTripId(trip.id);
    setEditForm({
      title: trip.title || '',
      startDate: trip.startDate || '',
      endDate: trip.endDate || '',
      notes: trip.notes || '',
    });
  };

  const handleSaveEdit = async (e, tripId) => {
    e.preventDefault();
    setError('');
    const validationError = firstError([
      validateText(editForm.title, 'Trip title', { max: 200 }),
      validateDateRange(editForm.startDate, editForm.endDate),
    ]);
    if (validationError) {
      setError(validationError);
      return;
    }
    setSavingEdit(true);
    try {
      await updateTrip(tripId, editForm);
      setEditingTripId(null);
    } catch (err) {
      setError(err.message || 'Could not update trip.');
    } finally {
      setSavingEdit(false);
    }
  };

  const handleStopKindChange = (trip, nextKind) => {
    const opts = getOptionsForKind(trip, nextKind);
    setStopForm((prev) => ({ ...prev, kind: nextKind, itemId: opts[0]?.id || '' }));
  };

  const handleAddStop = async (e, tripId) => {
    e.preventDefault();
    setError('');
    const validationError = firstError([
      !stopForm.itemId ? 'Please select a place or item to add.' : '',
      validatePositiveNumber(stopForm.dayNumber, 'Day number', { min: 1, integer: true }),
    ]);
    if (validationError) {
      setError(validationError);
      return;
    }
    setAddingStop(true);
    try {
      await addItemToTrip(tripId, stopForm.kind, stopForm.itemId, Number(stopForm.dayNumber));
      setAddingTripId(null);
    } catch (err) {
      setError(err.message || 'Could not add stop to trip.');
    } finally {
      setAddingStop(false);
    }
  };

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
    setError('');
    const validationError = firstError([
      validateText(form.title, 'Trip title', { max: 200 }),
      validateDateRange(form.startDate, form.endDate),
    ]);
    if (validationError) {
      setError(validationError);
      return;
    }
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

  const groupByDay = (items) => {
    const grouped = new Map();
    const sorted = [...items].sort((a, b) => (a.dayNumber || 1) - (b.dayNumber || 1));
    for (const item of sorted) {
      const day = item.dayNumber || 1;
      if (!grouped.has(day)) grouped.set(day, []);
      grouped.get(day).push(item);
    }
    return Array.from(grouped.entries());
  };

  return (
    <div>
      <div className="d-flex flex-wrap justify-content-between align-items-center gap-3 mb-4">
        <div>
          <h1 className="font-display fw-bold h3 mb-1">My Trips &amp; Itineraries</h1>
          <p className="text-muted small mb-0">Organize destinations, stays, and experiences by day.</p>
        </div>
        <div className="d-flex gap-2">
          {userTrips.length > 0 && (
            <button type="button" onClick={() => window.print()} className="btn btn-outline-ink btn-sm px-3 d-inline-flex align-items-center gap-1">
              <Printer size={15} /> Print
            </button>
          )}
          <button type="button" onClick={() => setShowNew((v) => !v)} className="btn btn-forest btn-sm px-3 d-inline-flex align-items-center gap-1">
            <Plus size={16} /> New Trip
          </button>
        </div>
      </div>

      {error && <div className="alert alert-danger py-2 small">{error}</div>}

      {showNew && (
        <form onSubmit={handleCreate} noValidate className="et-card p-4 mb-4">
          <h6 className="font-display fw-bold mb-3">Create Trip Plan</h6>
          <div className="row g-3">
            <div className="col-md-6">
              <label className="form-label small fw-semibold">Trip Title</label>
              <input type="text" className="form-control" value={form.title} onChange={(e) => setForm({ ...form, title: e.target.value })} placeholder="e.g., Southern Rift Valley Loop" maxLength={200} required />
            </div>
            <div className="col-6 col-md-3">
              <label className="form-label small fw-semibold">Start Date</label>
              <input type="date" className="form-control" value={form.startDate} onChange={(e) => setForm({ ...form, startDate: e.target.value })} />
            </div>
            <div className="col-6 col-md-3">
              <label className="form-label small fw-semibold">End Date</label>
              <input type="date" className="form-control" value={form.endDate} min={form.startDate || undefined} onChange={(e) => setForm({ ...form, endDate: e.target.value })} />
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
          {userTrips.map((trip) => {
            const isAddingHere = addingTripId === trip.id;
            const isEditingHere = editingTripId === trip.id;
            const availableOptions = isAddingHere ? getOptionsForKind(trip, stopForm.kind) : [];
            const dayGroups = groupByDay(trip.items);

            return (
              <div key={trip.id} className="et-card p-4">
                {isEditingHere ? (
                  <form onSubmit={(e) => handleSaveEdit(e, trip.id)} noValidate className="mb-3">
                    <div className="row g-2">
                      <div className="col-md-6">
                        <input type="text" className="form-control form-control-sm" value={editForm.title} onChange={(e) => setEditForm({ ...editForm, title: e.target.value })} maxLength={200} required />
                      </div>
                      <div className="col-6 col-md-3">
                        <input type="date" className="form-control form-control-sm" value={editForm.startDate} onChange={(e) => setEditForm({ ...editForm, startDate: e.target.value })} />
                      </div>
                      <div className="col-6 col-md-3">
                        <input type="date" className="form-control form-control-sm" value={editForm.endDate} min={editForm.startDate || undefined} onChange={(e) => setEditForm({ ...editForm, endDate: e.target.value })} />
                      </div>
                      <div className="col-12">
                        <input type="text" className="form-control form-control-sm" value={editForm.notes} onChange={(e) => setEditForm({ ...editForm, notes: e.target.value })} placeholder="Notes..." />
                      </div>
                    </div>
                    <div className="d-flex gap-2 mt-2">
                      <button type="submit" disabled={savingEdit} className="btn btn-forest btn-sm px-3">
                        {savingEdit ? 'Saving...' : 'Save'}
                      </button>
                      <button type="button" onClick={() => setEditingTripId(null)} className="btn btn-outline-ink btn-sm">Cancel</button>
                    </div>
                  </form>
                ) : (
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
                    <div className="d-flex align-items-center gap-2">
                      <button
                        type="button"
                        onClick={() => (isAddingHere ? setAddingTripId(null) : openAddStop(trip))}
                        className="btn btn-outline-ink btn-sm d-inline-flex align-items-center gap-1"
                      >
                        <Plus size={14} /> Add Stop
                      </button>
                      <button
                        type="button"
                        onClick={() => openEditTrip(trip)}
                        className="btn btn-outline-ink btn-sm"
                        aria-label="Edit trip"
                      >
                        <Edit2 size={14} />
                      </button>
                      <button type="button" onClick={() => handleDeleteTrip(trip.id)} className="btn btn-outline-danger btn-sm" aria-label="Delete trip">
                        <Trash2 size={14} />
                      </button>
                    </div>
                  </div>
                )}

                {isAddingHere && (
                  <form onSubmit={(e) => handleAddStop(e, trip.id)} noValidate className="border rounded-3 p-3 mt-3 bg-light">
                    <div className="row g-2 align-items-end">
                      <div className="col-6 col-md-3">
                        <label className="form-label small fw-semibold mb-1">Type</label>
                        <select
                          className="form-select form-select-sm"
                          value={stopForm.kind}
                          onChange={(e) => handleStopKindChange(trip, e.target.value)}
                          disabled={addingStop}
                        >
                          {STOP_KINDS.map((k) => (
                            <option key={k.value} value={k.value}>{k.label}</option>
                          ))}
                        </select>
                      </div>
                      <div className="col-12 col-md-5">
                        <label className="form-label small fw-semibold mb-1">Place / Item</label>
                        <select
                          className="form-select form-select-sm"
                          value={stopForm.itemId}
                          onChange={(e) => setStopForm((prev) => ({ ...prev, itemId: e.target.value }))}
                          disabled={addingStop || availableOptions.length === 0}
                          required
                        >
                          {availableOptions.length > 0 ? (
                            availableOptions.map((opt) => (
                              <option key={opt.id} value={opt.id}>{opt.label}</option>
                            ))
                          ) : (
                            <option value="">All items already added</option>
                          )}
                        </select>
                      </div>
                      <div className="col-6 col-md-2">
                        <label className="form-label small fw-semibold mb-1">Day</label>
                        <input
                          type="number"
                          className="form-control form-control-sm"
                          min={1}
                          step={1}
                          required
                          value={stopForm.dayNumber}
                          onChange={(e) => setStopForm((prev) => ({ ...prev, dayNumber: e.target.value }))}
                          disabled={addingStop}
                        />
                      </div>
                      <div className="col-12 col-md-2 d-flex gap-1">
                        <button
                          type="submit"
                          disabled={addingStop || !stopForm.itemId}
                          className="btn btn-forest btn-sm flex-grow-1"
                        >
                          {addingStop ? 'Adding...' : 'Add'}
                        </button>
                        <button
                          type="button"
                          onClick={() => setAddingTripId(null)}
                          disabled={addingStop}
                          className="btn btn-outline-ink btn-sm"
                        >
                          Cancel
                        </button>
                      </div>
                    </div>
                  </form>
                )}

                <div className="border-top pt-3 mt-3">
                  {dayGroups.length > 0 ? (
                    <div className="d-flex flex-column gap-3">
                      {dayGroups.map(([day, entries]) => (
                        <div key={day}>
                          <div className="small fw-semibold text-uppercase mb-2" style={{ color: 'var(--et-accent)', fontSize: '0.75rem' }}>
                            Day {day}
                          </div>
                          <div className="d-flex flex-column gap-2">
                            {entries.map((entry) => {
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
                        </div>
                      ))}
                    </div>
                  ) : (
                    <p className="small text-muted mb-0">No stops yet — click “Add Stop” above or “Add to Trip” on any destination, tour, or hotel page.</p>
                  )}
                </div>
              </div>
            );
          })}
        </div>
      ) : (
        <EmptyState
          icon={MapIcon}
          title="No trip itineraries yet"
          description="Create a trip board and add Ethiopian destinations, hotels, and tours."
          action={<button type="button" onClick={() => setShowNew(true)} className="btn btn-forest btn-sm px-4">Create First Trip</button>}
        />
      )}
    </div>
  );
}
