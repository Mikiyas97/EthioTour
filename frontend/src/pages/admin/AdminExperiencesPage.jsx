import { useState } from 'react';
import { Plus, Edit2, Trash2 } from 'lucide-react';
import { useAppData } from '../../context/AppDataContext';
import { slugify } from '../../services/mappers';
import { ImageUploadField } from '../../components/common/CommonUI';
import { validateSlug, validateText, firstError } from '../../services/validation';

const EXPERIENCE_CATEGORIES = [
  'Culture',
  'Heritage',
  'Adventure',
  'Wildlife',
  'Food & Coffee',
  'Festivals',
  'Nature',
];

const BLANK_EXP = {
  id: '',
  slug: '',
  title: '',
  category: 'Culture',
  region: 'Amhara',
  destinationId: '',
  locationLabel: '',
  summary: '',
  description: '',
  durationHours: 3,
  duration: 'Half Day',
  bestTime: 'Year-round',
  practicalInfo: '',
  imageUrl: '/images/ethiopian-coffee.jpg',
  isPublished: true,
};

export default function AdminExperiencesPage() {
  const { experiences, destinations, regions, saveExperience, deleteExperience } = useAppData();
  const [editing, setEditing] = useState(null);
  const [saving, setSaving] = useState(false);
  const [error, setError] = useState('');

  const handleSave = async (e) => {
    e.preventDefault();
    setError('');
    const computedSlug = editing.slug || slugify(editing.title);
    const validationError = firstError([
      validateText(editing.title, 'Experience title', { max: 180 }),
      validateSlug(computedSlug),
      validateText(editing.summary, 'Summary', { max: 500 }),
      validateText(editing.description, 'Description'),
    ]);
    if (validationError) {
      setError(validationError);
      return;
    }
    setSaving(true);
    try {
      const dest = destinations.find((d) => d.id === editing.destinationId);
      await saveExperience({
        ...editing,
        id: editing.id || null,
        slug: computedSlug,
        destinationId: editing.destinationId || null,
        region: editing.region || dest?.region || regions[0]?.name || 'Ethiopia',
        locationLabel: editing.locationLabel || dest?.name || 'Ethiopia',
      });
      setEditing(null);
    } catch (err) {
      setError(err.message || 'Could not save experience.');
    } finally {
      setSaving(false);
    }
  };

  const handleDelete = async (exp) => {
    if (!window.confirm(`Delete ${exp.title}?`)) return;
    setError('');
    try {
      await deleteExperience(exp.id);
    } catch (err) {
      setError(err.message || 'Could not delete experience.');
    }
  };

  return (
    <div>
      <div className="d-flex justify-content-between align-items-center mb-4">
        <div>
          <h1 className="font-display fw-bold h3 mb-1">Experience Management</h1>
          <p className="text-muted small mb-0">Organize cultural, culinary, festival, and adventure activities.</p>
        </div>
        <button
          type="button"
          onClick={() => {
            setError('');
            setEditing({
              ...BLANK_EXP,
              destinationId: destinations[0]?.id || '',
              region: regions[0]?.name || 'Amhara',
            });
          }}
          className="btn btn-forest btn-sm px-3 d-inline-flex align-items-center gap-1"
        >
          <Plus size={16} /> Add Experience
        </button>
      </div>

      {error && <div className="alert alert-danger py-2 small">{error}</div>}

      <div className="et-card p-3">
        <div className="table-responsive">
          <table className="table align-middle small mb-0">
            <thead>
              <tr className="text-muted">
                <th>Title</th>
                <th>Category</th>
                <th>Location</th>
                <th>Duration</th>
                <th className="text-end">Actions</th>
              </tr>
            </thead>
            <tbody>
              {experiences.map((exp) => (
                <tr key={exp.id}>
                  <td className="fw-semibold">{exp.title}</td>
                  <td><span className="badge bg-light text-dark border">{exp.category}</span></td>
                  <td>{exp.locationLabel}</td>
                  <td>{exp.duration}</td>
                  <td className="text-end">
                    <div className="d-inline-flex gap-1">
                      <button type="button" onClick={() => { setError(''); setEditing({ ...exp, destinationId: exp.destinationId || '' }); }} className="btn btn-outline-ink btn-sm py-1 px-2"><Edit2 size={13} /></button>
                      <button type="button" onClick={() => handleDelete(exp)} className="btn btn-outline-danger btn-sm py-1 px-2"><Trash2 size={13} /></button>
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
          <div className="modal-dialog modal-lg" onClick={(e) => e.stopPropagation()}>
            <form onSubmit={handleSave} noValidate className="modal-content rounded-4 bg-white">
              <div className="modal-header">
                <h5 className="modal-title font-display fw-bold">{editing.id ? 'Edit Experience' : 'New Experience'}</h5>
                <button type="button" className="btn-close" onClick={() => setEditing(null)} />
              </div>
              <div className="modal-body d-flex flex-column gap-3">
                {error && <div className="alert alert-danger py-2 small mb-0">{error}</div>}
                <div className="row g-3">
                  <div className="col-md-7">
                    <label className="form-label small fw-semibold">Title</label>
                    <input type="text" className="form-control" value={editing.title} onChange={(e) => setEditing({ ...editing, title: e.target.value })} maxLength={180} required />
                  </div>
                  <div className="col-md-5">
                    <label className="form-label small fw-semibold">Category</label>
                    <select className="form-select" value={editing.category} onChange={(e) => setEditing({ ...editing, category: e.target.value })}>
                      {EXPERIENCE_CATEGORIES.map((c) => <option key={c} value={c}>{c}</option>)}
                    </select>
                  </div>
                </div>
                <div className="row g-3">
                  <div className="col-md-6">
                    <label className="form-label small fw-semibold">Destination</label>
                    <select className="form-select" value={editing.destinationId || ''} onChange={(e) => setEditing({ ...editing, destinationId: e.target.value })}>
                      <option value="">None</option>
                      {destinations.map((d) => <option key={d.id} value={d.id}>{d.name}</option>)}
                    </select>
                  </div>
                  <div className="col-md-6">
                    <label className="form-label small fw-semibold">Location Label</label>
                    <input type="text" className="form-control" value={editing.locationLabel || ''} onChange={(e) => setEditing({ ...editing, locationLabel: e.target.value })} />
                  </div>
                </div>
                <ImageUploadField
                  label="Experience Image"
                  value={editing.imageUrl}
                  hint={editing.title}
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
                  {saving ? 'Saving...' : 'Save Experience'}
                </button>
              </div>
            </form>
          </div>
        </div>
      )}
    </div>
  );
}
