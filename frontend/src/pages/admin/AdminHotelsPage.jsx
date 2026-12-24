import { useState } from 'react';
import { Plus, Edit2, Trash2, Eye, EyeOff } from 'lucide-react';
import { useAppData } from '../../context/AppDataContext';
import { slugify } from '../../services/mappers';
import { ImageUploadField, GalleryUploadField } from '../../components/common/CommonUI';
import { validatePositiveNumber, validateSlug, validateText, firstError } from '../../services/validation';

const BLANK_HOTEL = {
  id: '',
  slug: '',
  name: '',
  regionId: 'amhara',
  category: 'Boutique',
  accommodationType: 'HOTEL',
  priceTier: 'MIDRANGE',
  destinationIds: [],
  summary: '',
  description: '',
  priceRangeDisplay: '3500 birr',
  minPriceEtb: 3500,
  maxPriceEtb: 5000,
  rating: 4.5,
  amenitiesText: 'Breakfast Included, Wi-Fi, 24h Reception',
  imageUrl: '/images/ethiopian-lodge.jpg',
  rooms: [{ id: null, name: 'Standard Room', capacity: 2, pricePerNightEtb: 3500, availableCount: 5 }],
  isPublished: true,
};

export default function AdminHotelsPage() {
  const { hotels, regions, destinations, saveHotel, toggleHotelPublish, deleteHotel } = useAppData();
  const [query, setQuery] = useState('');
  const [editing, setEditing] = useState(null);
  const [saving, setSaving] = useState(false);
  const [error, setError] = useState('');

  const filtered = hotels.filter((h) => !query.trim() || h.name.toLowerCase().includes(query.toLowerCase()));

  const openEdit = (h) => {
    setError('');
    setEditing({ ...h, amenitiesText: (h.amenities || []).join(', ') });
  };

  const handleSave = async (e) => {
    e.preventDefault();
    setError('');
    const computedSlug = editing.slug || slugify(editing.name);
    const roomErrors = (editing.rooms || []).map((rm, idx) =>
      firstError([
        validateText(rm.name, `Room ${idx + 1} name`),
        validatePositiveNumber(rm.pricePerNightEtb, `Room ${idx + 1} nightly rate`, { min: 1 }),
        validatePositiveNumber(rm.capacity, `Room ${idx + 1} capacity`, { min: 1, integer: true }),
        validatePositiveNumber(rm.availableCount, `Room ${idx + 1} units`, { min: 0, integer: true }),
      ])
    );
    const validationError = firstError([
      validateText(editing.name, 'Hotel name', { max: 180 }),
      validateSlug(computedSlug),
      validateText(editing.category, 'Category', { max: 80 }),
      validateText(editing.description, 'Description'),
      ...roomErrors,
    ]);
    if (validationError) {
      setError(validationError);
      return;
    }
    setSaving(true);
    try {
      const prices = editing.rooms.map((r) => Number(r.pricePerNightEtb) || 0);
      const minRate = prices.length ? Math.min(...prices) : 0;
      const maxRate = prices.length ? Math.max(...prices) : 0;
      await saveHotel({
        ...editing,
        id: editing.id || null,
        slug: computedSlug,
        minPriceEtb: minRate,
        maxPriceEtb: maxRate,
        priceRangeDisplay: editing.priceRangeDisplay || `${minRate} birr`,
        amenities: editing.amenitiesText.split(',').map((s) => s.trim()).filter(Boolean),
        gallery: editing.gallery?.length ? editing.gallery : [editing.imageUrl],
        rooms: editing.rooms.map((r) => ({
          id: r.id || null,
          name: r.name,
          capacity: Number(r.capacity),
          pricePerNightEtb: Number(r.pricePerNightEtb),
          availableCount: Number(r.availableCount),
        })),
      });
      setEditing(null);
    } catch (err) {
      setError(err.message || 'Could not save accommodation.');
    } finally {
      setSaving(false);
    }
  };

  const handleTogglePublish = async (h) => {
    setError('');
    try {
      await toggleHotelPublish(h.id, !h.isPublished);
    } catch (err) {
      setError(err.message || 'Could not update visibility.');
    }
  };

  const handleDelete = async (h) => {
    if (!window.confirm(`Delete ${h.name}?`)) return;
    setError('');
    try {
      await deleteHotel(h.id);
    } catch (err) {
      setError(err.message || 'Could not delete accommodation.');
    }
  };

  const addRoom = () => {
    setEditing((prev) => ({
      ...prev,
      rooms: [...prev.rooms, { id: null, name: 'New Room Type', capacity: 2, pricePerNightEtb: 4000, availableCount: 3 }],
    }));
  };

  const updateRoom = (idx, field, val) => {
    setEditing((prev) => ({
      ...prev,
      rooms: prev.rooms.map((r, i) => (i === idx ? { ...r, [field]: val } : r)),
    }));
  };

  return (
    <div>
      <div className="d-flex justify-content-between align-items-center mb-4">
        <div>
          <h1 className="font-display fw-bold h3 mb-1">Hotel &amp; Room Management</h1>
          <p className="text-muted small mb-0">{hotels.length} accommodations with room tiers and amenities.</p>
        </div>
        <button
          type="button"
          onClick={() => {
            setError('');
            setEditing({
              ...BLANK_HOTEL,
              regionId: regions[0]?.id || 'amhara',
              destinationIds: destinations[0] ? [destinations[0].id] : [],
            });
          }}
          className="btn btn-forest btn-sm px-3 d-inline-flex align-items-center gap-1"
        >
          <Plus size={16} /> Add Hotel
        </button>
      </div>

      {error && <div className="alert alert-danger py-2 small">{error}</div>}

      <div className="mb-3" style={{ maxWidth: 380 }}>
        <input type="text" className="form-control form-control-sm" placeholder="Search hotels..." maxLength={120} value={query} onChange={(e) => setQuery(e.target.value)} />
      </div>

      <div className="et-card p-3">
        <div className="table-responsive">
          <table className="table align-middle small mb-0">
            <thead>
              <tr className="text-muted">
                <th>Hotel</th>
                <th>Region</th>
                <th>Price Range</th>
                <th>Rooms</th>
                <th>Status</th>
                <th className="text-end">Actions</th>
              </tr>
            </thead>
            <tbody>
              {filtered.map((h) => (
                <tr key={h.id}>
                  <td className="fw-semibold">{h.name}</td>
                  <td>{regions.find((r) => r.id === h.regionId)?.name || h.region}</td>
                  <td>{h.priceRangeDisplay}</td>
                  <td>{h.rooms.length} tiers</td>
                  <td>
                    <button
                      type="button"
                      onClick={() => handleTogglePublish(h)}
                      className={`btn btn-sm py-0 px-2 ${h.isPublished ? 'btn-outline-success' : 'btn-outline-secondary'}`}
                    >
                      {h.isPublished ? <><Eye size={12} className="me-1" />Published</> : <><EyeOff size={12} className="me-1" />Hidden</>}
                    </button>
                  </td>
                  <td className="text-end">
                    <div className="d-inline-flex gap-1">
                      <button type="button" onClick={() => openEdit(h)} className="btn btn-outline-ink btn-sm py-1 px-2"><Edit2 size={13} /></button>
                      <button type="button" onClick={() => handleDelete(h)} className="btn btn-outline-danger btn-sm py-1 px-2"><Trash2 size={13} /></button>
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
                <h5 className="modal-title font-display fw-bold">{editing.id ? `Edit ${editing.name}` : 'Add Hotel'}</h5>
                <button type="button" className="btn-close" onClick={() => setEditing(null)} />
              </div>
              <div className="modal-body d-flex flex-column gap-3">
                {error && <div className="alert alert-danger py-2 small mb-0">{error}</div>}
                <div className="row g-3">
                  <div className="col-md-6">
                    <label className="form-label small fw-semibold">Hotel Name</label>
                    <input type="text" className="form-control" value={editing.name} onChange={(e) => setEditing({ ...editing, name: e.target.value })} maxLength={180} required />
                  </div>
                  <div className="col-md-3">
                    <label className="form-label small fw-semibold">Region</label>
                    <select className="form-select" value={editing.regionId} onChange={(e) => setEditing({ ...editing, regionId: e.target.value })}>
                      {regions.map((r) => <option key={r.id} value={r.id}>{r.name}</option>)}
                    </select>
                  </div>
                  <div className="col-md-3">
                    <label className="form-label small fw-semibold">Primary Destination</label>
                    <select className="form-select" value={editing.destinationIds[0] || ''} onChange={(e) => setEditing({ ...editing, destinationIds: e.target.value ? [e.target.value] : [] })}>
                      <option value="">None</option>
                      {destinations.map((d) => <option key={d.id} value={d.id}>{d.name}</option>)}
                    </select>
                  </div>
                </div>
                <div className="row g-3">
                  <div className="col-md-4">
                    <label className="form-label small fw-semibold">Type</label>
                    <select className="form-select" value={editing.accommodationType} onChange={(e) => setEditing({ ...editing, accommodationType: e.target.value })}>
                      <option value="HOTEL">Hotel</option>
                      <option value="ECO_LODGE">Eco-Lodge</option>
                      <option value="LODGE">Lodge</option>
                      <option value="GUESTHOUSE">Guesthouse</option>
                    </select>
                  </div>
                  <div className="col-md-4">
                    <label className="form-label small fw-semibold">Price Tier</label>
                    <select className="form-select" value={editing.priceTier} onChange={(e) => setEditing({ ...editing, priceTier: e.target.value })}>
                      <option value="BUDGET">Budget</option>
                      <option value="MIDRANGE">Midrange</option>
                      <option value="LUXURY">Luxury</option>
                    </select>
                  </div>
                  <div className="col-md-4">
                    <label className="form-label small fw-semibold">Category</label>
                    <input type="text" className="form-control" value={editing.category} onChange={(e) => setEditing({ ...editing, category: e.target.value })} maxLength={80} required />
                  </div>
                </div>
                <div>
                  <label className="form-label small fw-semibold">Description</label>
                  <textarea className="form-control" rows={2} value={editing.description} onChange={(e) => setEditing({ ...editing, description: e.target.value })} required />
                </div>
                <div>
                  <label className="form-label small fw-semibold">Amenities (comma-separated)</label>
                  <input type="text" className="form-control" value={editing.amenitiesText} onChange={(e) => setEditing({ ...editing, amenitiesText: e.target.value })} />
                </div>
                <ImageUploadField
                  label="Hotel Cover Image"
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
                <GalleryUploadField
                  urls={editing.gallery || []}
                  onChange={(gallery) => setEditing((prev) => ({ ...prev, gallery }))}
                  onUploadError={setError}
                  disabled={saving}
                />
                <div>
                  <div className="d-flex justify-content-between align-items-center mb-2">
                    <label className="form-label small fw-semibold mb-0">Room Types &amp; Nightly Pricing (ETB)</label>
                    <button type="button" onClick={addRoom} className="btn btn-outline-ink btn-sm">+ Add Room</button>
                  </div>
                  <div className="d-flex flex-column gap-2">
                    {editing.rooms.map((rm, idx) => (
                      <div key={rm.id || `new-${idx}`} className="row g-2 align-items-center border rounded-3 p-2">
                        <div className="col-md-5"><input type="text" className="form-control form-control-sm" value={rm.name} onChange={(e) => updateRoom(idx, 'name', e.target.value)} placeholder="Room type" required /></div>
                        <div className="col-4 col-md-3"><input type="number" className="form-control form-control-sm" min={1} value={rm.pricePerNightEtb} onChange={(e) => updateRoom(idx, 'pricePerNightEtb', e.target.value)} placeholder="Rate ETB" required /></div>
                        <div className="col-4 col-md-2"><input type="number" className="form-control form-control-sm" min={1} step={1} value={rm.capacity} onChange={(e) => updateRoom(idx, 'capacity', e.target.value)} placeholder="Guests" required /></div>
                        <div className="col-4 col-md-2"><input type="number" className="form-control form-control-sm" min={0} step={1} value={rm.availableCount} onChange={(e) => updateRoom(idx, 'availableCount', e.target.value)} placeholder="Units" required /></div>
                      </div>
                    ))}
                  </div>
                </div>
              </div>
              <div className="modal-footer">
                <button type="button" className="btn btn-outline-ink btn-sm" onClick={() => setEditing(null)}>Cancel</button>
                <button type="submit" disabled={saving} className="btn btn-forest btn-sm px-4">
                  {saving ? 'Saving...' : 'Save Hotel'}
                </button>
              </div>
            </form>
          </div>
        </div>
      )}
    </div>
  );
}
