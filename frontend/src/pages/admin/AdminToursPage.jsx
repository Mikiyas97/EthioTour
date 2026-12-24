import { useState } from 'react';
import { Plus, Edit2, Trash2, Eye, EyeOff } from 'lucide-react';
import { useAppData } from '../../context/AppDataContext';
import { slugify } from '../../services/mappers';
import { ImageUploadField } from '../../components/common/CommonUI';
import { validatePositiveNumber, validateSlug, validateText, firstError } from '../../services/validation';

const TOUR_CATEGORIES = [
  'Heritage',
  'Adventure',
  'Culture',
  'Nature',
  'Wildlife',
  'Festivals',
];

const BLANK_TOUR = {
  id: '',
  slug: '',
  title: '',
  region: 'Amhara',
  category: 'Heritage',
  summary: '',
  description: '',
  durationDays: 3,
  durationLabel: '3 Days / 2 Nights',
  destinationIds: [],
  pricePerPersonEtb: 18000,
  difficulty: 'Moderate',
  imageUrl: '/images/lalibela-churches.jpg',
  isPublished: true,
  inclusionsText: 'Accommodation\nLocal guide\nPark entrance fees',
  exclusionsText: 'Domestic flights\nPersonal insurance',
  itinerary: [{ day: 1, title: 'Arrival & Historic Sites', destinationId: null, description: 'Guided exploration.' }],
};

export default function AdminToursPage() {
  const { tours, regions, destinations, saveTour, toggleTourPublish, deleteTour } = useAppData();
  const [editing, setEditing] = useState(null);
  const [saving, setSaving] = useState(false);
  const [error, setError] = useState('');

  const openEdit = (t) => {
    setError('');
    setEditing({
      ...t,
      inclusionsText: (t.inclusions || []).join('\n'),
      exclusionsText: (t.exclusions || []).join('\n'),
    });
  };

  const handleSave = async (e) => {
    e.preventDefault();
    setError('');
    const computedSlug = editing.slug || slugify(editing.title);
    const dayErrors = (editing.itinerary || []).map((day, idx) =>
      validateText(day.title, `Itinerary day ${idx + 1} title`)
    );
    const validationError = firstError([
      validateText(editing.title, 'Package title', { max: 180 }),
      validateSlug(computedSlug),
      validatePositiveNumber(editing.pricePerPersonEtb, 'Price per person', { min: 1 }),
      validatePositiveNumber(editing.durationDays, 'Days', { min: 1, integer: true }),
      validateText(editing.summary, 'Summary', { max: 500 }),
      ...dayErrors,
    ]);
    if (validationError) {
      setError(validationError);
      return;
    }
    setSaving(true);
    try {
      const payload = {
        id: editing.id || null,
        slug: computedSlug,
        title: editing.title,
        region: editing.region || regions[0]?.name || 'Amhara',
        category: editing.category || 'Heritage',
        summary: editing.summary,
        description: editing.description || editing.summary,
        durationDays: Number(editing.durationDays),
        durationLabel: editing.durationLabel || `${editing.durationDays} Days`,
        destinationIds: editing.destinationIds,
        pricePerPersonEtb: Number(editing.pricePerPersonEtb),
        difficulty: editing.difficulty,
        imageUrl: editing.imageUrl,
        isFeatured: Boolean(editing.isFeatured),
        isPublished: Boolean(editing.isPublished),
        inclusions: editing.inclusionsText.split('\n').map((s) => s.trim()).filter(Boolean),
        exclusions: editing.exclusionsText.split('\n').map((s) => s.trim()).filter(Boolean),
        itinerary: editing.itinerary,
      };
      await saveTour(payload);
      setEditing(null);
    } catch (err) {
      setError(err.message || 'Could not save tour package.');
    } finally {
      setSaving(false);
    }
  };

  const handleTogglePublish = async (t) => {
    setError('');
    try {
      await toggleTourPublish(t.id, !t.isPublished);
    } catch (err) {
      setError(err.message || 'Could not update visibility.');
    }
  };

  const handleDelete = async (t) => {
    if (!window.confirm(`Delete ${t.title}?`)) return;
    setError('');
    try {
      await deleteTour(t.id);
    } catch (err) {
      setError(err.message || 'Could not delete tour package.');
    }
  };

  const toggleDest = (dId) => {
    setEditing((prev) => ({
      ...prev,
      destinationIds: prev.destinationIds.includes(dId)
        ? prev.destinationIds.filter((x) => x !== dId)
        : [...prev.destinationIds, dId],
    }));
  };

  const addDay = () => {
    setEditing((prev) => ({
      ...prev,
      itinerary: [
        ...prev.itinerary,
        { day: prev.itinerary.length + 1, title: '', destinationId: prev.destinationIds[0] || null, description: '' },
      ],
    }));
  };

  const updateDay = (idx, field, val) => {
    setEditing((prev) => ({
      ...prev,
      itinerary: prev.itinerary.map((d, i) => (i === idx ? { ...d, [field]: val } : d)),
    }));
  };

  return (
    <div>
      <div className="d-flex justify-content-between align-items-center mb-4">
        <div>
          <h1 className="font-display fw-bold h3 mb-1">Tour Package Management</h1>
          <p className="text-muted small mb-0">Create and publish itineraries linked to Ethiopian destinations.</p>
        </div>
        <button
          type="button"
          onClick={() => { setError(''); setEditing({ ...BLANK_TOUR, region: regions[0]?.name || 'Amhara' }); }}
          className="btn btn-forest btn-sm px-3 d-inline-flex align-items-center gap-1"
        >
          <Plus size={16} /> Create Package
        </button>
      </div>

      {error && <div className="alert alert-danger py-2 small">{error}</div>}

      <div className="et-card p-3">
        <div className="table-responsive">
          <table className="table align-middle small mb-0">
            <thead>
              <tr className="text-muted">
                <th>Package</th>
                <th>Duration</th>
                <th>Stops</th>
                <th>Price</th>
                <th>Status</th>
                <th className="text-end">Actions</th>
              </tr>
            </thead>
            <tbody>
              {tours.map((t) => (
                <tr key={t.id}>
                  <td className="fw-semibold">{t.title}</td>
                  <td>{t.durationLabel}</td>
                  <td>{t.destinationIds.length} stops</td>
                  <td className="fw-semibold">{t.pricePerPersonEtb.toLocaleString()} ETB</td>
                  <td>
                    <button
                      type="button"
                      onClick={() => handleTogglePublish(t)}
                      className={`btn btn-sm py-0 px-2 ${t.isPublished ? 'btn-outline-success' : 'btn-outline-secondary'}`}
                    >
                      {t.isPublished ? <><Eye size={12} className="me-1" />Published</> : <><EyeOff size={12} className="me-1" />Hidden</>}
                    </button>
                  </td>
                  <td className="text-end">
                    <div className="d-inline-flex gap-1">
                      <button type="button" onClick={() => openEdit(t)} className="btn btn-outline-ink btn-sm py-1 px-2"><Edit2 size={13} /></button>
                      <button type="button" onClick={() => handleDelete(t)} className="btn btn-outline-danger btn-sm py-1 px-2"><Trash2 size={13} /></button>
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
                <h5 className="modal-title font-display fw-bold">{editing.id ? 'Edit Tour Package' : 'New Tour Package'}</h5>
                <button type="button" className="btn-close" onClick={() => setEditing(null)} />
              </div>
              <div className="modal-body d-flex flex-column gap-3">
                {error && <div className="alert alert-danger py-2 small mb-0">{error}</div>}
                <div className="row g-3">
                  <div className="col-md-6">
                    <label className="form-label small fw-semibold">Package Title</label>
                    <input type="text" className="form-control" value={editing.title} onChange={(e) => setEditing({ ...editing, title: e.target.value })} maxLength={180} required />
                  </div>
                  <div className="col-md-3">
                    <label className="form-label small fw-semibold">Region</label>
                    <select className="form-select" value={editing.region} onChange={(e) => setEditing({ ...editing, region: e.target.value })}>
                      {regions.map((r) => <option key={r.id} value={r.name}>{r.name}</option>)}
                    </select>
                  </div>
                  <div className="col-md-3">
                    <label className="form-label small fw-semibold">Price / Person (ETB)</label>
                    <input type="number" className="form-control" min={1} value={editing.pricePerPersonEtb} onChange={(e) => setEditing({ ...editing, pricePerPersonEtb: e.target.value })} required />
                  </div>
                </div>
                <div className="row g-3">
                  <div className="col-md-4">
                    <label className="form-label small fw-semibold">Category</label>
                    <select
                      className="form-select"
                      value={editing.category || TOUR_CATEGORIES[0]}
                      onChange={(e) => setEditing({ ...editing, category: e.target.value })}
                      required
                    >
                      {editing.category && !TOUR_CATEGORIES.includes(editing.category) && (
                        <option value={editing.category}>{editing.category}</option>
                      )}
                      {TOUR_CATEGORIES.map((cat) => (
                        <option key={cat} value={cat}>{cat}</option>
                      ))}
                    </select>
                  </div>
                  <div className="col-md-4">
                    <label className="form-label small fw-semibold">Days</label>
                    <input type="number" className="form-control" min={1} step={1} required value={editing.durationDays} onChange={(e) => setEditing({ ...editing, durationDays: e.target.value })} />
                  </div>
                  <div className="col-md-4">
                    <label className="form-label small fw-semibold">Duration Label</label>
                    <input type="text" className="form-control" value={editing.durationLabel} onChange={(e) => setEditing({ ...editing, durationLabel: e.target.value })} />
                  </div>
                </div>
                <ImageUploadField
                  label="Tour Cover Image"
                  value={editing.imageUrl}
                  hint={editing.title}
                  onUploaded={(url) => setEditing((prev) => ({ ...prev, imageUrl: url }))}
                  onUploadError={setError}
                  disabled={saving}
                />
                <div>
                  <label className="form-label small fw-semibold">Summary</label>
                  <textarea className="form-control" rows={2} value={editing.summary} onChange={(e) => setEditing({ ...editing, summary: e.target.value })} maxLength={500} required />
                </div>
                <div>
                  <label className="form-label small fw-semibold">Destinations Covered (Click to toggle)</label>
                  <div className="d-flex flex-wrap gap-1 border rounded-3 p-2" style={{ maxHeight: 130, overflowY: 'auto' }}>
                    {destinations.map((d) => (
                      <button
                        key={d.id}
                        type="button"
                        onClick={() => toggleDest(d.id)}
                        className={`btn btn-sm py-0 px-2 ${editing.destinationIds.includes(d.id) ? 'btn-forest' : 'btn-outline-ink'}`}
                        style={{ fontSize: '0.75rem' }}
                      >
                        {d.name}
                      </button>
                    ))}
                  </div>
                </div>
                <div>
                  <div className="d-flex justify-content-between align-items-center mb-2">
                    <label className="form-label small fw-semibold mb-0">Day-by-Day Itinerary</label>
                    <button type="button" onClick={addDay} className="btn btn-outline-ink btn-sm">+ Add Day</button>
                  </div>
                  <div className="d-flex flex-column gap-2">
                    {editing.itinerary.map((day, idx) => (
                      <div key={idx} className="border rounded-3 p-2">
                        <div className="row g-2">
                          <div className="col-md-4">
                            <input type="text" className="form-control form-control-sm" placeholder={`Day ${day.day} title`} value={day.title} onChange={(e) => updateDay(idx, 'title', e.target.value)} />
                          </div>
                          <div className="col-md-8">
                            <input type="text" className="form-control form-control-sm" placeholder="Day description" value={day.description} onChange={(e) => updateDay(idx, 'description', e.target.value)} />
                          </div>
                        </div>
                      </div>
                    ))}
                  </div>
                </div>
                <div className="row g-3">
                  <div className="col-md-6">
                    <label className="form-label small fw-semibold">Inclusions (1 per line)</label>
                    <textarea className="form-control form-control-sm" rows={3} value={editing.inclusionsText} onChange={(e) => setEditing({ ...editing, inclusionsText: e.target.value })} />
                  </div>
                  <div className="col-md-6">
                    <label className="form-label small fw-semibold">Exclusions (1 per line)</label>
                    <textarea className="form-control form-control-sm" rows={3} value={editing.exclusionsText} onChange={(e) => setEditing({ ...editing, exclusionsText: e.target.value })} />
                  </div>
                </div>
              </div>
              <div className="modal-footer">
                <button type="button" className="btn btn-outline-ink btn-sm" onClick={() => setEditing(null)}>Cancel</button>
                <button type="submit" disabled={saving} className="btn btn-forest btn-sm px-4">
                  {saving ? 'Saving...' : 'Save Package'}
                </button>
              </div>
            </form>
          </div>
        </div>
      )}
    </div>
  );
}
