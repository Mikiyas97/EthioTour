import { useState } from 'react';
import { Plus, Edit2, Trash2, Eye, EyeOff } from 'lucide-react';
import { useAppData } from '../../context/AppDataContext';
import { slugify } from '../../services/mappers';
import { ImageUploadField, GalleryUploadField } from '../../components/common/CommonUI';
import { validateSlug, validateText, firstError } from '../../services/validation';

const ALL_CATEGORIES = [
  'Heritage',
  'Nature',
  'Adventure',
  'Culture',
  'Wildlife',
  'Landmark',
];

const BLANK_FORM = {
  id: '',
  code: '',
  slug: '',
  name: '',
  regionId: 'amhara',
  categories: ['Heritage'],
  shortSummary: '',
  backgroundHistory: '',
  culturalNote: '',
  safetyGuideline: '',
  ticketPriceRaw: '1000 birr',
  entryFeeEtb: 1000,
  openingHoursRaw: '2:00 AM – 11:00 AM LC',
  openingHoursDisplay: '2:00 AM – 11:00 AM LC (Ethiopian Local Time)',
  bestSeason: 'Oct - May (Dry Season)',
  imageUrl: '/images/simien-mountains.jpg',
  isUnesco: false,
  isFeatured: false,
  isPublished: true,
};

export default function AdminDestinationsPage() {
  const {
    destinations,
    regions,
    fetchDestinationDetail,
    saveDestination,
    toggleDestinationPublish,
    deleteDestination,
  } = useAppData();
  const [query, setQuery] = useState('');
  const [regionFilter, setRegionFilter] = useState('all');
  const [editing, setEditing] = useState(null);
  const [saving, setSaving] = useState(false);
  const [error, setError] = useState('');

  const filtered = destinations.filter((d) => {
    if (regionFilter !== 'all' && d.regionId !== regionFilter && d.region.toLowerCase() !== regionFilter.toLowerCase()) {
      return false;
    }
    if (query.trim() && !d.name.toLowerCase().includes(query.toLowerCase())) return false;
    return true;
  });

  const handleOpenNew = () => {
    setError('');
    setEditing({ ...BLANK_FORM, regionId: regions[0]?.id || 'amhara', isNew: true });
  };

  const handleOpenEdit = async (d) => {
    setError('');
    try {
      const full = await fetchDestinationDetail(d.id);
      setEditing(full);
    } catch {
      setEditing(d);
    }
  };

  const handleSave = async (e) => {
    e.preventDefault();
    setError('');
    const computedSlug = editing.slug || slugify(editing.name);
    const validationError = firstError([
      validateText(editing.name, 'Destination name', { max: 180 }),
      validateSlug(computedSlug),
      !editing.categories?.length ? 'Select at least one category.' : '',
      validateText(editing.shortSummary, 'Short summary', { max: 500 }),
      validateText(editing.backgroundHistory, 'Background & history'),
    ]);
    if (validationError) {
      setError(validationError);
      return;
    }
    setSaving(true);
    try {
      const payload = {
        ...editing,
        slug: computedSlug,
        shortSummary: editing.shortSummary.trim(),
        gallery: editing.gallery?.length ? editing.gallery : [editing.imageUrl],
        entryFeeEtb: editing.entryFeeEtb !== '' && editing.entryFeeEtb !== null ? Number(editing.entryFeeEtb) : null,
      };
      delete payload.isNew;
      await saveDestination(payload);
      setEditing(null);
    } catch (err) {
      setError(err.message || 'Could not save destination.');
    } finally {
      setSaving(false);
    }
  };

  const handleTogglePublish = async (d) => {
    setError('');
    try {
      await toggleDestinationPublish(d.id, !d.isPublished);
    } catch (err) {
      setError(err.message || 'Could not update visibility.');
    }
  };

  const handleDelete = async (d) => {
    if (!window.confirm(`Delete ${d.name}?`)) return;
    setError('');
    try {
      await deleteDestination(d.id);
    } catch (err) {
      setError(err.message || 'Could not delete destination.');
    }
  };

  const toggleCategory = (cat) => {
    setEditing((prev) => ({
      ...prev,
      categories: prev.categories.includes(cat)
        ? prev.categories.filter((c) => c !== cat)
        : [...prev.categories, cat],
    }));
  };

  return (
    <div>
      <div className="d-flex flex-wrap justify-content-between align-items-center gap-3 mb-4">
        <div>
          <h1 className="font-display fw-bold h3 mb-1">Destination Management</h1>
          <p className="text-muted small mb-0">{destinations.length} destinations in backend catalog.</p>
        </div>
        <button type="button" onClick={handleOpenNew} className="btn btn-forest btn-sm px-3 d-inline-flex align-items-center gap-1">
          <Plus size={16} /> Add Destination
        </button>
      </div>

      {error && <div className="alert alert-danger py-2 small">{error}</div>}

      <div className="row g-2 mb-3">
        <div className="col-md-5">
          <input type="text" className="form-control form-control-sm" placeholder="Search destinations..." maxLength={120} value={query} onChange={(e) => setQuery(e.target.value)} />
        </div>
        <div className="col-md-3">
          <select className="form-select form-select-sm" value={regionFilter} onChange={(e) => setRegionFilter(e.target.value)}>
            <option value="all">All Regions</option>
            {regions.map((r) => <option key={r.id} value={r.id}>{r.name}</option>)}
          </select>
        </div>
      </div>

      <div className="et-card p-3">
        <div className="table-responsive">
          <table className="table align-middle small mb-0">
            <thead>
              <tr className="text-muted">
                <th>Destination</th>
                <th>Region</th>
                <th>Categories</th>
                <th>Entry Fee</th>
                <th>Status</th>
                <th className="text-end">Actions</th>
              </tr>
            </thead>
            <tbody>
              {filtered.map((d) => (
                <tr key={d.id}>
                  <td>
                    <div className="d-flex align-items-center gap-2">
                      <img src={d.imageUrl} alt={d.name} className="rounded-2 object-fit-cover" style={{ width: 40, height: 30 }} />
                      <div>
                        <div className="fw-semibold">{d.name}</div>
                        {d.code && <div className="text-muted" style={{ fontSize: '0.72rem' }}>{d.code}</div>}
                      </div>
                    </div>
                  </td>
                  <td>{regions.find((r) => r.id === d.regionId)?.name || d.region}</td>
                  <td>{d.categories.slice(0, 2).join(', ')}</td>
                  <td>{d.ticketPriceRaw}</td>
                  <td>
                    <button
                      type="button"
                      onClick={() => handleTogglePublish(d)}
                      className={`btn btn-sm py-0 px-2 ${d.isPublished ? 'btn-outline-success' : 'btn-outline-secondary'}`}
                    >
                      {d.isPublished ? <><Eye size={12} className="me-1" />Published</> : <><EyeOff size={12} className="me-1" />Hidden</>}
                    </button>
                  </td>
                  <td className="text-end">
                    <div className="d-inline-flex gap-1">
                      <button type="button" onClick={() => handleOpenEdit(d)} className="btn btn-outline-ink btn-sm py-1 px-2" aria-label="Edit">
                        <Edit2 size={13} />
                      </button>
                      <button
                        type="button"
                        onClick={() => handleDelete(d)}
                        className="btn btn-outline-danger btn-sm py-1 px-2"
                        aria-label="Delete"
                      >
                        <Trash2 size={13} />
                      </button>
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
                <h5 className="modal-title font-display fw-bold d-flex align-items-center gap-2">
                  <span>{editing.isNew ? 'Add Destination' : `Edit ${editing.name}`}</span>
                  {!editing.isNew && editing.code && (
                    <span className="badge bg-light text-dark border" style={{ fontSize: '0.72rem' }}>{editing.code}</span>
                  )}
                </h5>
                <button type="button" className="btn-close" onClick={() => setEditing(null)} />
              </div>
              <div className="modal-body d-flex flex-column gap-3">
                {error && <div className="alert alert-danger py-2 small mb-0">{error}</div>}
                <div className="row g-3">
                  <div className="col-md-7">
                    <label className="form-label small fw-semibold">Name</label>
                    <input type="text" className="form-control" value={editing.name} onChange={(e) => setEditing({ ...editing, name: e.target.value })} maxLength={180} required />
                  </div>
                  <div className="col-md-5">
                    <label className="form-label small fw-semibold">Region</label>
                    <select className="form-select" value={editing.regionId} onChange={(e) => setEditing({ ...editing, regionId: e.target.value })}>
                      {regions.map((r) => <option key={r.id} value={r.id}>{r.name}</option>)}
                    </select>
                  </div>
                </div>
                <div>
                  <label className="form-label small fw-semibold">Categories</label>
                  <div className="d-flex flex-wrap gap-2">
                    {ALL_CATEGORIES.map((cat) => (
                      <button
                        key={cat}
                        type="button"
                        onClick={() => toggleCategory(cat)}
                        className={`btn btn-sm ${editing.categories.includes(cat) ? 'btn-forest' : 'btn-outline-ink'}`}
                      >
                        {cat}
                      </button>
                    ))}
                  </div>
                </div>
                <div className="row g-3 align-items-end">
                  <div className="col-md-5">
                    <label className="form-label small fw-semibold">Ticket Price Label</label>
                    <input type="text" className="form-control" value={editing.ticketPriceRaw || ''} onChange={(e) => setEditing({ ...editing, ticketPriceRaw: e.target.value })} />
                  </div>
                  <div className="col-md-7">
                    <ImageUploadField
                      label="Destination Image"
                      value={editing.imageUrl}
                      hint={editing.name}
                      onUploaded={(url) => setEditing((prev) => ({
                        ...prev,
                        imageUrl: url,
                        gallery: [url, ...(prev.gallery || []).filter((g) => g !== prev.imageUrl && g !== url)],
                      }))}
                      onUploadError={setError}
                      disabled={saving}
                    />
                  </div>
                </div>
                <GalleryUploadField
                  urls={editing.gallery || []}
                  onChange={(gallery) => setEditing((prev) => ({ ...prev, gallery }))}
                  onUploadError={setError}
                  disabled={saving}
                />
                <div>
                  <label className="form-label small fw-semibold">Short Summary</label>
                  <input type="text" className="form-control" value={editing.shortSummary || ''} onChange={(e) => setEditing({ ...editing, shortSummary: e.target.value })} maxLength={500} required />
                </div>
                <div>
                  <label className="form-label small fw-semibold">Background &amp; History</label>
                  <textarea className="form-control" rows={3} value={editing.backgroundHistory || ''} onChange={(e) => setEditing({ ...editing, backgroundHistory: e.target.value })} required />
                </div>
                <div>
                  <label className="form-label small fw-semibold">Cultural Note</label>
                  <textarea className="form-control" rows={2} value={editing.culturalNote || ''} onChange={(e) => setEditing({ ...editing, culturalNote: e.target.value })} />
                </div>
                <div>
                  <label className="form-label small fw-semibold">Safety Guideline</label>
                  <textarea className="form-control" rows={2} value={editing.safetyGuideline || ''} onChange={(e) => setEditing({ ...editing, safetyGuideline: e.target.value })} />
                </div>
                <div className="d-flex gap-4">
                  <div className="form-check">
                    <input className="form-check-input" type="checkbox" checked={editing.isPublished} onChange={(e) => setEditing({ ...editing, isPublished: e.target.checked })} id="destPub" />
                    <label className="form-check-label small" htmlFor="destPub">Published</label>
                  </div>
                  <div className="form-check">
                    <input className="form-check-input" type="checkbox" checked={editing.isUnesco} onChange={(e) => setEditing({ ...editing, isUnesco: e.target.checked })} id="destUnesco" />
                    <label className="form-check-label small" htmlFor="destUnesco">UNESCO Site</label>
                  </div>
                </div>
              </div>
              <div className="modal-footer">
                <button type="button" className="btn btn-outline-ink btn-sm" onClick={() => setEditing(null)}>Cancel</button>
                <button type="submit" disabled={saving} className="btn btn-forest btn-sm px-4">
                  {saving ? 'Saving...' : 'Save Destination'}
                </button>
              </div>
            </form>
          </div>
        </div>
      )}
    </div>
  );
}
