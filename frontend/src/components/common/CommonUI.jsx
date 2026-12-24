import { useState } from 'react';
import { Search, Star, Plus, Check, Upload, X } from 'lucide-react';
import { useAuth } from '../../context/AuthContext';
import { useNavigate } from 'react-router-dom';
import { api } from '../../services/api';
import { resolveImageUrl } from '../../services/mappers';
import { validateImageFile, validateText } from '../../services/validation';

const STATUS_STYLES = {
  pending: { bg: '#fff7ed', color: '#c2410c', label: 'Pending' },
  confirmed: { bg: '#ecfdf5', color: '#15803d', label: 'Confirmed' },
  cancelled: { bg: '#f3f4f6', color: '#4b5563', label: 'Cancelled' },
  rejected: { bg: '#fef2f2', color: '#b91c1c', label: 'Rejected' },
  completed: { bg: '#eff6ff', color: '#1d4ed8', label: 'Completed' },
};

export function StatusBadge({ status }) {
  const cfg = STATUS_STYLES[status] || STATUS_STYLES.pending;
  return (
    <span
      className="badge rounded-pill fw-semibold px-3 py-1"
      style={{ backgroundColor: cfg.bg, color: cfg.color, fontSize: '0.75rem' }}
    >
      {cfg.label}
    </span>
  );
}

export function EmptyState({ icon: Icon, title, description, action }) {
  return (
    <div className="et-card p-5 text-center">
      {Icon && <Icon size={36} className="mx-auto mb-3 text-muted opacity-50" />}
      <h5 className="font-display fw-semibold mb-1">{title}</h5>
      {description && <p className="text-muted small mb-3">{description}</p>}
      {action}
    </div>
  );
}

export function SearchActionBar({ value, onChange, placeholder, rightAction }) {
  return (
    <div className="et-search-bar w-100">
      <div className="d-flex align-items-center flex-grow-1 px-3 py-2">
        <Search size={18} className="text-muted me-2 flex-shrink-0" />
        <input
          type="text"
          className="form-control px-1 py-1"
          placeholder={placeholder}
          maxLength={120}
          value={value}
          onChange={(e) => onChange(e.target.value)}
        />
      </div>
      {rightAction && (
        <>
          <div style={{ width: 1, height: 28, backgroundColor: 'var(--et-border)' }} />
          <div className="px-2">{rightAction}</div>
        </>
      )}
    </div>
  );
}

export function FilterPills({ options, active, onChange }) {
  return (
    <div className="et-pills-scroll">
      {options.map((opt) => (
        <button
          key={opt.value}
          type="button"
          onClick={() => onChange(opt.value)}
          className={`et-filter-pill ${active === opt.value ? 'active' : ''}`}
        >
          {opt.icon && <opt.icon size={15} />}
          <span>{opt.label}</span>
        </button>
      ))}
    </div>
  );
}

export function RatingStars({ rating }) {
  return (
    <span className="d-inline-flex align-items-center gap-1 small fw-semibold">
      <Star size={14} fill="#f5a623" color="#f5a623" />
      <span>{Number(rating || 0).toFixed(1)}</span>
    </span>
  );
}

export function AddToTripModal({ isOpen, onClose, kind, itemId, itemTitle }) {
  const { currentUser, userTrips, createTrip, addItemToTrip } = useAuth();
  const [newTitle, setNewTitle] = useState('');
  const [addedTripId, setAddedTripId] = useState(null);
  const [busy, setBusy] = useState(false);
  const [error, setError] = useState('');
  const navigate = useNavigate();

  if (!isOpen) return null;

  if (!currentUser) {
    return (
      <div className="modal d-block" style={{ backgroundColor: 'rgba(17,17,19,0.5)' }} onClick={onClose}>
        <div className="modal-dialog modal-dialog-centered" onClick={(e) => e.stopPropagation()}>
          <div className="modal-content rounded-4 border p-4 bg-white">
            <h5 className="font-display fw-bold mb-2">Sign in to plan trips</h5>
            <p className="text-muted small mb-4">
              Create an account or sign in to save <strong>{itemTitle}</strong> to your travel itinerary.
            </p>
            <div className="d-flex gap-2 justify-content-end">
              <button type="button" className="btn btn-outline-ink btn-sm px-3" onClick={onClose}>Cancel</button>
              <button type="button" className="btn btn-forest btn-sm px-4" onClick={() => navigate('/login')}>Sign In</button>
            </div>
          </div>
        </div>
      </div>
    );
  }

  const handleAdd = async (tripId) => {
    setError('');
    setBusy(true);
    try {
      await addItemToTrip(tripId, kind, itemId, 1);
      setAddedTripId(tripId);
    } catch (err) {
      setError(err.message || 'Failed to add stop.');
    } finally {
      setBusy(false);
    }
  };

  const handleCreateAndAdd = async (e) => {
    e.preventDefault();
    setError('');
    const validationError = validateText(newTitle, 'Trip title', { max: 200 });
    if (validationError) {
      setError(validationError);
      return;
    }
    setBusy(true);
    try {
      const trip = await createTrip({ title: newTitle });
      if (trip) {
        await addItemToTrip(trip.id, kind, itemId, 1);
        setAddedTripId(trip.id);
        setNewTitle('');
      }
    } catch (err) {
      setError(err.message || 'Failed to create trip.');
    } finally {
      setBusy(false);
    }
  };

  return (
    <div className="modal d-block" style={{ backgroundColor: 'rgba(17,17,19,0.5)' }} onClick={onClose}>
      <div className="modal-dialog modal-dialog-centered" onClick={(e) => e.stopPropagation()}>
        <div className="modal-content rounded-4 border p-4 bg-white">
          <div className="d-flex justify-content-between align-items-center mb-3">
            <h5 className="font-display fw-bold mb-0">Save to Trip Itinerary</h5>
            <button type="button" className="btn-close" onClick={onClose} aria-label="Close" />
          </div>
          <p className="small text-muted mb-3">Adding: <strong>{itemTitle}</strong></p>

          {error && <div className="alert alert-danger py-2 small">{error}</div>}

          {userTrips.length > 0 && (
            <div className="d-flex flex-column gap-2 mb-3">
              {userTrips.map((t) => {
                const already = t.items.some((i) => i.kind === kind && i.itemId === itemId) || addedTripId === t.id;
                return (
                  <button
                    key={t.id}
                    type="button"
                    onClick={() => handleAdd(t.id)}
                    disabled={already || busy}
                    className="btn btn-outline-ink d-flex align-items-center justify-content-between text-start py-2 px-3"
                  >
                    <span>
                      <span className="fw-semibold d-block small">{t.title}</span>
                      <span className="text-muted" style={{ fontSize: '0.75rem' }}>{t.items.length} stops</span>
                    </span>
                    {already ? <Check size={16} className="text-success" /> : <Plus size={16} />}
                  </button>
                );
              })}
            </div>
          )}

          <form onSubmit={handleCreateAndAdd} noValidate className="border-top pt-3">
            <label className="form-label small fw-semibold">Or create a new trip</label>
            <div className="input-group">
              <input
                type="text"
                className="form-control form-control-sm"
                placeholder="e.g., Northern Heritage Loop"
                maxLength={200}
                value={newTitle}
                onChange={(e) => setNewTitle(e.target.value)}
                disabled={busy}
              />
              <button type="submit" disabled={busy} className="btn btn-forest btn-sm px-3">Create &amp; Add</button>
            </div>
          </form>
        </div>
      </div>
    </div>
  );
}

export function ImageUploadField({ label = 'Image', value, hint = '', onUploaded, onUploadError, disabled = false }) {
  const [uploading, setUploading] = useState(false);

  const handleFile = async (e) => {
    const file = e.target.files?.[0];
    if (!file) return;
    const fileError = validateImageFile(file);
    if (fileError) {
      onUploadError?.(fileError);
      e.target.value = '';
      return;
    }
    setUploading(true);
    try {
      const res = await api.uploadImage(file);
      if (res?.url) onUploaded(res.url);
    } catch (err) {
      onUploadError?.(err.message || 'Could not upload image.');
    } finally {
      setUploading(false);
      e.target.value = '';
    }
  };

  return (
    <div>
      <label className="form-label small fw-semibold d-flex align-items-center gap-1">
        <Upload size={14} /> {label}
      </label>
      <div className="d-flex align-items-center gap-3">
        <img
          src={resolveImageUrl(value, hint)}
          alt={hint || label}
          className="rounded-3 border object-fit-cover flex-shrink-0"
          style={{ width: 64, height: 48 }}
        />
        <div className="flex-grow-1">
          <input
            type="file"
            className="form-control form-control-sm"
            accept="image/jpeg,image/png,image/webp,image/gif"
            onChange={handleFile}
            disabled={disabled || uploading}
          />
          <div className="form-text">
            {uploading ? 'Uploading image...' : 'Upload JPEG, PNG, WEBP, or GIF (max 5 MB).'}
          </div>
        </div>
      </div>
    </div>
  );
}

export function GalleryUploadField({ label = 'Gallery Photos', urls = [], onChange, onUploadError, disabled = false }) {
  const [uploading, setUploading] = useState(false);

  const handleAddFiles = async (e) => {
    const files = Array.from(e.target.files || []);
    if (files.length === 0) return;
    const invalidMsg = files.map(validateImageFile).find(Boolean);
    if (invalidMsg) {
      onUploadError?.(invalidMsg);
      e.target.value = '';
      return;
    }
    setUploading(true);
    try {
      const uploaded = [];
      for (const file of files) {
        const res = await api.uploadImage(file);
        if (res?.url) uploaded.push(res.url);
      }
      if (uploaded.length > 0) {
        onChange([...urls, ...uploaded.filter((u) => !urls.includes(u))]);
      }
    } catch (err) {
      onUploadError?.(err.message || 'Could not upload gallery photo.');
    } finally {
      setUploading(false);
      e.target.value = '';
    }
  };

  return (
    <div>
      <label className="form-label small fw-semibold">{label}</label>
      <div className="d-flex flex-wrap gap-2 mb-2">
        {urls.map((u, idx) => (
          <div key={`${u}-${idx}`} className="position-relative">
            <img
              src={resolveImageUrl(u)}
              alt={`Gallery ${idx + 1}`}
              className="rounded-3 border object-fit-cover"
              style={{ width: 72, height: 54 }}
            />
            <button
              type="button"
              onClick={() => onChange(urls.filter((_, i) => i !== idx))}
              className="btn btn-danger btn-sm rounded-circle p-0 position-absolute top-0 end-0 d-flex align-items-center justify-content-center"
              style={{ width: 18, height: 18, transform: 'translate(25%, -25%)' }}
              aria-label="Remove photo"
            >
              <X size={11} />
            </button>
          </div>
        ))}
      </div>
      <input
        type="file"
        multiple
        className="form-control form-control-sm"
        accept="image/jpeg,image/png,image/webp,image/gif"
        onChange={handleAddFiles}
        disabled={disabled || uploading}
      />
      <div className="form-text">{uploading ? 'Uploading photos...' : 'Add one or more gallery photos.'}</div>
    </div>
  );
}
