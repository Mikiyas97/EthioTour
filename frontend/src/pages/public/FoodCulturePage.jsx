import { useState, useMemo } from 'react';
import { Link } from 'react-router-dom';
import { ArrowRight, MapPin, Utensils } from 'lucide-react';
import { useAppData } from '../../context/AppDataContext';
import { SearchActionBar, FilterPills, EmptyState } from '../../components/common/CommonUI';

export default function FoodCulturePage() {
  const { foodCulture, loading } = useAppData();
  const [query, setQuery] = useState('');
  const [category, setCategory] = useState('all');

  const options = useMemo(() => {
    const cats = Array.from(new Set(foodCulture.map((f) => f.category).filter(Boolean))).sort();
    return [
      { value: 'all', label: 'All Highlights' },
      ...cats.map((c) => ({ value: c, label: c })),
    ];
  }, [foodCulture]);

  const filtered = useMemo(() => {
    const q = query.trim().toLowerCase();
    return foodCulture.filter((item) => {
      if (category !== 'all' && item.category !== category) return false;
      if (
        q &&
        !item.name.toLowerCase().includes(q) &&
        !item.summary.toLowerCase().includes(q) &&
        !item.region.toLowerCase().includes(q)
      ) {
        return false;
      }
      return true;
    });
  }, [foodCulture, query, category]);

  return (
    <div className="container py-4 py-md-5 bg-white">
      <div className="mb-4">
        <h1 className="font-display fw-bold h2 mb-1">Ethiopian Food &amp; Culture</h1>
        <p className="text-muted small mb-0">
          Signature dishes, traditional beverages, coffee rituals, and living regional customs.
        </p>
      </div>

      <div className="mb-3" style={{ maxWidth: 620 }}>
        <SearchActionBar value={query} onChange={setQuery} placeholder="Search dish, drink, or tradition..." />
      </div>

      <div className="mb-4">
        <FilterPills options={options} active={category} onChange={setCategory} />
      </div>

      {loading && foodCulture.length === 0 ? (
        <div className="py-5 text-center">
          <div className="spinner-border text-success" role="status" aria-label="Loading food and culture" />
        </div>
      ) : filtered.length > 0 ? (
        <div className="row g-4">
          {filtered.map((item) => (
            <div key={item.id} className="col-12 col-md-6 col-lg-4">
              <Link to={`/food-culture/${item.id}`} className="et-card et-card-hover d-flex flex-column text-decoration-none text-dark h-100">
                <div className="et-card-media">
                  <img src={item.imageUrl} alt={item.name} loading="lazy" />
                  <div className="et-media-scrim" />
                  <span
                    className="position-absolute top-0 start-0 m-3 badge rounded-pill px-2.5 py-1 fw-semibold d-inline-flex align-items-center gap-1"
                    style={{ backgroundColor: 'var(--et-accent)', color: '#ffffff', fontSize: '0.72rem' }}
                  >
                    <Utensils size={11} />
                    {item.category}
                  </span>
                  <span className="position-absolute top-0 end-0 m-3 badge rounded-pill bg-white text-dark fw-semibold px-2.5 py-1" style={{ fontSize: '0.72rem' }}>
                    {item.itemType}
                  </span>
                </div>
                <div className="p-3 p-md-4 d-flex flex-column flex-grow-1">
                  <div className="d-flex align-items-center gap-1 text-muted small mb-1">
                    <MapPin size={13} style={{ color: 'var(--et-accent)' }} />
                    <span>{item.region}</span>
                  </div>
                  <h5 className="font-display fw-bold mb-2">{item.name}</h5>
                  <p className="text-muted small mb-3" style={{ display: '-webkit-box', WebkitLineClamp: 2, WebkitBoxOrient: 'vertical', overflow: 'hidden' }}>
                    {item.summary}
                  </p>
                  <div className="d-flex align-items-center justify-content-between small border-top pt-2 mt-auto">
                    <span className="text-muted">{item.itemType}</span>
                    <span className="btn btn-outline-ink btn-sm px-2.5 py-1 d-inline-flex align-items-center gap-1" style={{ fontSize: '0.76rem' }}>
                      <Utensils size={13} style={{ color: 'var(--et-accent)' }} />
                      Culinary Guide <ArrowRight size={13} />
                    </span>
                  </div>
                </div>
              </Link>
            </div>
          ))}
        </div>
      ) : (
        <EmptyState icon={Utensils} title="No food or culture items found" description="Try another category or keyword." />
      )}
    </div>
  );
}
