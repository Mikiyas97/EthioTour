import { useState, useEffect } from 'react';
import { Check } from 'lucide-react';
import { useAppData } from '../../context/AppDataContext';
import { ImageUploadField } from '../../components/common/CommonUI';
import { validateText, firstError } from '../../services/validation';

export default function AdminContentPage() {
  const { siteContent, updateSiteContent, destinations, tours, hotels, experiences } = useAppData();
  const [form, setForm] = useState(siteContent);
  const [saving, setSaving] = useState(false);
  const [saved, setSaved] = useState(false);
  const [error, setError] = useState('');

  useEffect(() => {
    setForm(siteContent);
  }, [siteContent]);

  const toggleId = (key, id, limit) => {
    setForm((prev) => {
      const current = prev[key] || [];
      if (current.includes(id)) return { ...prev, [key]: current.filter((x) => x !== id) };
      if (current.length >= limit) return { ...prev, [key]: [...current.slice(1), id] };
      return { ...prev, [key]: [...current, id] };
    });
  };

  const handleSave = async (e) => {
    e.preventDefault();
    setError('');
    const validationError = firstError([
      validateText(form.heroTitle, 'Hero headline', { max: 255 }),
      validateText(form.heroSubtitle, 'Hero subtitle', { max: 500 }),
      form.promoBanner?.enabled ? validateText(form.promoBanner?.title, 'Promo banner title', { max: 200 }) : '',
    ]);
    if (validationError) {
      setError(validationError);
      return;
    }
    setSaving(true);
    try {
      await updateSiteContent(form);
      setSaved(true);
      setTimeout(() => setSaved(false), 2000);
    } catch (err) {
      setError(err.message || 'Could not save homepage content.');
    } finally {
      setSaving(false);
    }
  };

  return (
    <div>
      <div className="mb-4">
        <h1 className="font-display fw-bold h3 mb-1">Homepage Content Management</h1>
        <p className="text-muted small mb-0">Control hero messaging, featured selections, and promotional banner shown on Home.</p>
      </div>

      {error && <div className="alert alert-danger py-2 small">{error}</div>}

      <form onSubmit={handleSave} noValidate className="d-flex flex-column gap-4">
        <div className="et-card p-4">
          <h5 className="font-display fw-bold h6 mb-3">Hero &amp; Promotional Banner</h5>
          <div className="row g-3">
            <div className="col-12">
              <label className="form-label small fw-semibold">Hero Headline</label>
              <input type="text" className="form-control" value={form.heroTitle || ''} onChange={(e) => setForm({ ...form, heroTitle: e.target.value })} maxLength={255} required />
            </div>
            <div className="col-12">
              <label className="form-label small fw-semibold">Hero Subtitle</label>
              <textarea className="form-control" rows={2} value={form.heroSubtitle || ''} onChange={(e) => setForm({ ...form, heroSubtitle: e.target.value })} maxLength={500} required />
            </div>
            <div className="col-12">
              <ImageUploadField
                label="Hero Background Image"
                value={form.heroImageUrl}
                hint="hero"
                onUploaded={(url) => setForm((prev) => ({ ...prev, heroImageUrl: url }))}
                onUploadError={setError}
                disabled={saving}
              />
            </div>
            <div className="col-md-6">
              <label className="form-label small fw-semibold">Promo Banner Title</label>
              <input type="text" className="form-control" value={form.promoBanner?.title || ''} onChange={(e) => setForm({ ...form, promoBanner: { ...form.promoBanner, title: e.target.value } })} />
            </div>
            <div className="col-md-6">
              <label className="form-label small fw-semibold">Promo Banner Subtitle</label>
              <input type="text" className="form-control" value={form.promoBanner?.subtitle || ''} onChange={(e) => setForm({ ...form, promoBanner: { ...form.promoBanner, subtitle: e.target.value } })} />
            </div>
            <div className="col-12 form-check ms-2">
              <input className="form-check-input" type="checkbox" id="promoOn" checked={Boolean(form.promoBanner?.enabled)} onChange={(e) => setForm({ ...form, promoBanner: { ...form.promoBanner, enabled: e.target.checked } })} />
              <label className="form-check-label small" htmlFor="promoOn">Show promotional planning banner on Homepage</label>
            </div>
          </div>
        </div>

        <div className="et-card p-4">
          <h5 className="font-display fw-bold h6 mb-2">Featured Destinations (Max 6)</h5>
          <div className="d-flex flex-wrap gap-2">
            {destinations.filter((d) => d.isPublished).map((d) => (
              <button
                key={d.id}
                type="button"
                onClick={() => toggleId('featuredDestinationIds', d.id, 6)}
                className={`btn btn-sm ${form.featuredDestinationIds?.includes(d.id) ? 'btn-forest' : 'btn-outline-ink'}`}
              >
                {d.name}
              </button>
            ))}
          </div>
        </div>

        <div className="et-card p-4">
          <h5 className="font-display fw-bold h6 mb-2">Featured Tour Packages (Max 3)</h5>
          <div className="d-flex flex-wrap gap-2">
            {tours.filter((t) => t.isPublished).map((t) => (
              <button
                key={t.id}
                type="button"
                onClick={() => toggleId('featuredTourIds', t.id, 3)}
                className={`btn btn-sm ${form.featuredTourIds?.includes(t.id) ? 'btn-forest' : 'btn-outline-ink'}`}
              >
                {t.title}
              </button>
            ))}
          </div>
        </div>

        <div className="et-card p-4">
          <h5 className="font-display fw-bold h6 mb-2">Featured Experiences (Max 3) &amp; Hotels (Max 4)</h5>
          <div className="mb-3 d-flex flex-wrap gap-2">
            {experiences.map((exp) => (
              <button
                key={exp.id}
                type="button"
                onClick={() => toggleId('featuredExperienceIds', exp.id, 3)}
                className={`btn btn-sm ${form.featuredExperienceIds?.includes(exp.id) ? 'btn-forest' : 'btn-outline-ink'}`}
              >
                {exp.title}
              </button>
            ))}
          </div>
          <div className="d-flex flex-wrap gap-2">
            {hotels.slice(0, 20).map((h) => (
              <button
                key={h.id}
                type="button"
                onClick={() => toggleId('featuredHotelIds', h.id, 4)}
                className={`btn btn-sm ${form.featuredHotelIds?.includes(h.id) ? 'btn-forest' : 'btn-outline-ink'}`}
              >
                {h.name}
              </button>
            ))}
          </div>
        </div>

        <div className="d-flex align-items-center gap-3">
          <button type="submit" disabled={saving} className="btn btn-forest px-4">
            {saving ? 'Publishing...' : 'Publish Content Changes'}
          </button>
          {saved && <span className="small text-success d-inline-flex align-items-center gap-1"><Check size={15} /> Updated Homepage</span>}
        </div>
      </form>
    </div>
  );
}
