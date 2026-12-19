import { useState, useMemo } from 'react';
import { useSearchParams } from 'react-router-dom';
import { Compass, Landmark, Mountain, Trees, Waves, Sparkles, Building2, Award } from 'lucide-react';
import { useAppData } from '../../context/AppDataContext';
import { SearchActionBar, FilterPills, EmptyState } from '../../components/common/CommonUI';
import { DestinationCard } from '../../components/cards/EntityCards';

const CATEGORY_OPTIONS = [
  { value: 'all', label: 'All Categories', icon: Compass },
  { value: 'Historical & Heritage', label: 'Historical', icon: Landmark },
  { value: 'Nature & Mountains', label: 'Mountains & Nature', icon: Mountain },
  { value: 'Wildlife & Parks', label: 'Wildlife', icon: Trees },
  { value: 'Lakes & Falls', label: 'Lakes & Falls', icon: Waves },
  { value: 'Sacred Sites', label: 'Sacred Sites', icon: Sparkles },
  { value: 'Cities & Culture', label: 'Cities & Culture', icon: Building2 },
];

export default function DestinationsPage() {
  const { destinations, regions } = useAppData();
  const [searchParams] = useSearchParams();
  const [query, setQuery] = useState(searchParams.get('q') || '');
  const [regionFilter, setRegionFilter] = useState(searchParams.get('region') || 'all');
  const [categoryFilter, setCategoryFilter] = useState('all');
  const [unescoOnly, setUnescoOnly] = useState(false);

  const filtered = useMemo(() => {
    const q = query.trim().toLowerCase();
    return destinations.filter((d) => {
      if (!d.isPublished) return false;
      if (regionFilter !== 'all' && d.regionId !== regionFilter) return false;
      if (categoryFilter !== 'all' && !d.categories.includes(categoryFilter)) return false;
      if (unescoOnly && !d.isUnesco) return false;
      if (
        q &&
        !d.name.toLowerCase().includes(q) &&
        !d.shortSummary.toLowerCase().includes(q) &&
        !d.backgroundHistory.toLowerCase().includes(q)
      ) {
        return false;
      }
      return true;
    });
  }, [destinations, query, regionFilter, categoryFilter, unescoOnly]);

  const clearAll = () => {
    setQuery('');
    setRegionFilter('all');
    setCategoryFilter('all');
    setUnescoOnly(false);
  };

  return (
    <div className="container py-4 py-md-5 bg-white">
      <div className="mb-4">
        <h1 className="font-display fw-bold h2 mb-1">Explore Destinations</h1>
        <p className="text-muted small mb-0">
          Browse {destinations.filter((d) => d.isPublished).length} Ethiopian landmarks, national parks, and historic regions.
        </p>
      </div>

      <div className="row g-3 align-items-center mb-3">
        <div className="col-12 col-lg-7">
          <SearchActionBar
            value={query}
            onChange={setQuery}
            placeholder="Search by destination name, history, or attraction..."
          />
        </div>
        <div className="col-7 col-lg-3">
          <select
            className="form-select py-2.5 rounded-3"
            value={regionFilter}
            onChange={(e) => setRegionFilter(e.target.value)}
            aria-label="Filter by region"
          >
            <option value="all">All Regions</option>
            {regions.map((r) => (
              <option key={r.id} value={r.id}>{r.name}</option>
            ))}
          </select>
        </div>
        <div className="col-5 col-lg-2">
          <button
            type="button"
            onClick={() => setUnescoOnly((v) => !v)}
            className={`btn w-100 py-2.5 d-inline-flex align-items-center justify-content-center gap-1 ${
              unescoOnly ? 'btn-forest' : 'btn-outline-ink'
            }`}
          >
            <Award size={15} /> UNESCO
          </button>
        </div>
      </div>

      <div className="mb-4">
        <FilterPills options={CATEGORY_OPTIONS} active={categoryFilter} onChange={setCategoryFilter} />
      </div>

      <div className="d-flex justify-content-between align-items-center mb-3">
        <span className="small text-muted">{filtered.length} destination{filtered.length === 1 ? '' : 's'}</span>
        {(query || regionFilter !== 'all' || categoryFilter !== 'all' || unescoOnly) && (
          <button type="button" onClick={clearAll} className="btn btn-link btn-sm text-decoration-none p-0" style={{ color: 'var(--et-accent)' }}>
            Reset filters
          </button>
        )}
      </div>

      {filtered.length > 0 ? (
        <div className="row g-4">
          {filtered.map((dest) => (
            <div key={dest.id} className="col-12 col-sm-6 col-lg-4">
              <DestinationCard destination={dest} />
            </div>
          ))}
        </div>
      ) : (
        <EmptyState
          icon={Compass}
          title="No destinations match your filters"
          description="Try clearing a region or category filter to view more places."
          action={<button type="button" onClick={clearAll} className="btn btn-forest btn-sm px-4">Reset Filters</button>}
        />
      )}
    </div>
  );
}
