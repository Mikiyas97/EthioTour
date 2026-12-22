import { useState, useEffect } from 'react';
import { useParams, Link } from 'react-router-dom';
import { ChevronLeft, MapPin } from 'lucide-react';
import { useAppData } from '../../context/AppDataContext';
import { EmptyState } from '../../components/common/CommonUI';

export default function FoodCultureDetailPage() {
  const { id } = useParams();
  const { foodCulture, fetchFoodCultureDetail } = useAppData();
  const [loading, setLoading] = useState(false);

  const item = foodCulture.find((f) => f.id === id || f.slug === id);

  useEffect(() => {
    if (item) return;
    setLoading(true);
    fetchFoodCultureDetail(id).catch(() => {}).finally(() => setLoading(false));
  }, [id, item, fetchFoodCultureDetail]);

  if (!item && loading) {
    return (
      <div className="container py-5 text-center">
        <div className="spinner-border text-success" role="status" aria-label="Loading item" />
      </div>
    );
  }

  if (!item) {
    return (
      <div className="container py-5">
        <EmptyState title="Item not found" action={<Link to="/food-culture" className="btn btn-forest btn-sm px-4">Food &amp; Culture</Link>} />
      </div>
    );
  }

  return (
    <div className="container py-4 py-md-5 bg-white" style={{ maxWidth: 920 }}>
      <Link to="/food-culture" className="btn btn-outline-ink btn-sm mb-3 d-inline-flex align-items-center gap-1">
        <ChevronLeft size={16} /> Food &amp; Culture
      </Link>

      <div className="et-card overflow-hidden mb-4">
        <div style={{ maxHeight: 380, overflow: 'hidden' }}>
          <img src={item.imageUrl} alt={item.name} className="w-100 object-fit-cover" style={{ maxHeight: 380 }} />
        </div>
        <div className="p-4">
          <div className="d-flex flex-wrap gap-2 mb-2">
            <span className="badge rounded-pill px-3 py-1" style={{ backgroundColor: 'var(--et-accent)', color: '#ffffff' }}>
              {item.category}
            </span>
            <span className="badge rounded-pill bg-light text-dark border px-3 py-1">{item.itemType}</span>
          </div>
          <h1 className="font-display fw-bold h2 mb-2">{item.name}</h1>
          <div className="d-inline-flex align-items-center gap-1 small text-muted">
            <MapPin size={14} style={{ color: 'var(--et-accent)' }} /> {item.region}
          </div>
        </div>
      </div>

      <div className="et-card p-4">
        <h4 className="font-display fw-bold h5 mb-2">Culinary &amp; Cultural Story</h4>
        <p className="text-muted lh-lg mb-0">{item.description}</p>
      </div>
    </div>
  );
}
