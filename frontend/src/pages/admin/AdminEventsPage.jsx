import { useState } from 'react';
import { Plus, Edit2, Trash2 } from 'lucide-react';
import { useAppData } from '../../context/AppDataContext';
import { slugify } from '../../services/mappers';
import { ImageUploadField } from '../../components/common/CommonUI';
import { validateSlug, validateText, firstError } from '../../services/validation';

const BLANK_EVENT = {
  id: '',
  slug: '',
  name: '',
  region: 'Amhara',
  category: 'Cultural',
  eventMonth: 'January',
  eventDate: '',
  location: '',
  summary: '',
  description: '',
  imageUrl: '/images/gondar-castle.jpg',
};

export default function AdminEventsPage() {
  const { events, regions, saveEvent, deleteEvent } = useAppData();
  const [editing, setEditing] = useState(null);
  const [saving, setSaving] = useState(false);
  const [error, setError] = useState('');

  const handleSave = async (e) => {
    e.preventDefault();
    setError('');
    const computedSlug = editing.slug || slugify(editing.name);
    const validationError = firstError([
      validateText(editing.name, 'Event name', { max: 180 }),
      validateSlug(computedSlug),
      validateText(editing.category, 'Category', { max: 80 }),
      validateText(editing.eventMonth, 'Event month', { max: 40 }),
      validateText(editing.location, 'Location', { max: 180 }),
      validateText(editing.summary, 'Summary', { max: 500 }),
      validateText(editing.description, 'Description'),
    ]);
    if (validationError) {
      setError(validationError);
      return;
    }
    setSaving(true);
    try {
      await saveEvent({
        ...editing,
        id: editing.id || null,
        slug: computedSlug,
      });
      setEditing(null);
    } catch (err) {
      setError(err.message || 'Could not save event.');
    } finally {
      setSaving(false);
    }
  };

  const handleDelete = async (ev) => {
    if (!window.confirm(`Delete ${ev.name}?`)) return;
    setError('');
    try {
      await deleteEvent(ev.id);
    } catch (err) {
      setError(err.message || 'Could not delete event.');
    }
  };

  return (
    <div>
      <div className="d-flex justify-content-between align-items-center mb-4">
        <div>
          <h1 className="font-display fw-bold h3 mb-1">Events &amp; Festivals</h1>
          <p className="text-muted small mb-0">Manage seasonal festivals and cultural events.</p>
        </div>
        <button
          type="button"
          onClick={() => { setError(''); setEditing({ ...BLANK_EVENT, region: regions[0]?.name || 'Amhara' }); }}
          className="btn btn-forest btn-sm px-3 d-inline-flex align-items-center gap-1"
        >
          <Plus size={16} /> Add Event
        </button>
      </div>

      {error && <div className="alert alert-danger py-2 small">{error}</div>}

      <div className="et-card p-3">
        <div className="table-responsive">
          <table className="table align-middle small mb-0">
            <thead>
              <tr className="text-muted">
                <th>Name</th>
                <th>Month</th>
                <th>Region</th>
                <th>Location</th>
                <th className="text-end">Actions</th>
              </tr>
            </thead>
            <tbody>
              {events.map((ev) => (
                <tr key={ev.id}>
                  <td className="fw-semibold">{ev.name}</td>
                  <td><span className="badge bg-light text-dark border">{ev.eventMonth}</span></td>
                  <td>{ev.region}</td>
                  <td>{ev.location}</td>
                  <td className="text-end">
                    <div className="d-inline-flex gap-1">
                      <button type="button" onClick={() => { setError(''); setEditing(ev); }} className="btn btn-outline-ink btn-sm py-1 px-2"><Edit2 size={13} /></button>
                      <button type="button" onClick={() => handleDelete(ev)} className="btn btn-outline-danger btn-sm py-1 px-2"><Trash2 size={13} /></button>
                    </div>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>

      {editing && (
        <div className="modal d-block" style={{ backgroundColor: 'rgba(17,17,19,0.5)' }} onClick={() => setEditing(null)}>
          <div className="modal-dialog modal-lg modal-dialog-scrollable" onClick={(e) => e.stopPropagation()}>
            <form onSubmit={handleSave} noValidate className="modal-content rounded-4 bg-white">
              <div className="modal-header">
                <h5 className="modal-title font-display fw-bold">{editing.id ? `Edit ${editing.name}` : 'New Event / Festival'}</h5>
                <button type="button" className="btn-close" onClick={() => setEditing(null)} />
              </div>
              <div className="modal-body d-flex flex-column gap-3">
                {error && <div className="alert alert-danger py-2 small mb-0">{error}</div>}
                <div className="row g-3">
                  <div className="col-md-6">
                    <label className="form-label small fw-semibold">Name</label>
                    <input type="text" className="form-control" value={editing.name} onChange={(e) => setEditing({ ...editing, name: e.target.value })} maxLength={180} required />
                  </div>
                  <div className="col-md-3">
                    <label className="form-label small fw-semibold">Region</label>
                    <select className="form-select" value={editing.region} onChange={(e) => setEditing({ ...editing, region: e.target.value })}>
                      {regions.map((r) => <option key={r.id} value={r.name}>{r.name}</option>)}
                    </select>
                  </div>
                  <div className="col-md-3">
                    <label className="form-label small fw-semibold">Category</label>
                    <input type="text" className="form-control" value={editing.category} onChange={(e) => setEditing({ ...editing, category: e.target.value })} maxLength={80} required />
                  </div>
                </div>
                <div className="row g-3">
                  <div className="col-md-4">
                    <label className="form-label small fw-semibold">Month</label>
                    <input type="text" className="form-control" value={editing.eventMonth} onChange={(e) => setEditing({ ...editing, eventMonth: e.target.value })} maxLength={40} required />
                  </div>
                  <div className="col-md-4">
                    <label className="form-label small fw-semibold">Date</label>
                    <input type="date" className="form-control" value={editing.eventDate || ''} onChange={(e) => setEditing({ ...editing, eventDate: e.target.value })} />
                  </div>
                  <div className="col-md-4">
                    <label className="form-label small fw-semibold">Location</label>
                    <input type="text" className="form-control" value={editing.location} onChange={(e) => setEditing({ ...editing, location: e.target.value })} maxLength={180} required />
                  </div>
                </div>
                <ImageUploadField
                  label="Event Image"
                  value={editing.imageUrl}
                  hint={editing.name}
                  onUploaded={(url) => setEditing((prev) => ({ ...prev, imageUrl: url }))}
                  onUploadError={setError}
                  disabled={saving}
                />
                <div>
                  <label className="form-label small fw-semibold">Summary</label>
                  <input type="text" className="form-control" value={editing.summary} onChange={(e) => setEditing({ ...editing, summary: e.target.value })} maxLength={500} required />
                </div>
                <div>
                  <label className="form-label small fw-semibold">Description</label>
                  <textarea className="form-control" rows={3} value={editing.description} onChange={(e) => setEditing({ ...editing, description: e.target.value })} required />
                </div>
              </div>
              <div className="modal-footer">
                <button type="button" className="btn btn-outline-ink btn-sm" onClick={() => setEditing(null)}>Cancel</button>
                <button type="submit" disabled={saving} className="btn btn-forest btn-sm px-4">
                  {saving ? 'Saving...' : 'Save Event'}
                </button>
              </div>
            </form>
          </div>
        </div>
      )}
    </div>
  );
}
