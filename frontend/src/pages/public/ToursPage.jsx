import { useState, useMemo } from 'react';
import { Briefcase } from 'lucide-react';
import { useAppData } from '../../context/AppDataContext';
import { SearchActionBar, FilterPills, EmptyState } from '../../components/common/CommonUI';
import { TourCard } from '../../components/cards/EntityCards';

const DURATION_FILTERS = [
  { value: 'all', label: 'All Durations' },
  { value: 'short', label: '2–3 Days' },
  { value: 'medium', label: '4–5 Days' },
  { value: 'long', label: '6+ Days' },
];

export default function ToursPage() {
  const { tours, destinations, loading } = useAppData();
  const [query, setQuery] = useState('');
  const [durationFilter, setDurationFilter] = useState('all');

  const filtered = useMemo(() => {
    const q = query.trim().toLowerCase();
    return tours.filter((t) => {
      if (!t.isPublished) return false;
      if (durationFilter === 'short' && t.durationDays > 3) return false;
      if (durationFilter === 'medium' && (t.durationDays < 4 || t.durationDays > 5)) return false;
      if (durationFilter === 'long' && t.durationDays < 6) return false;
      if (q) {
        const destMatch = t.destinationIds.some((id) =>
          destinations.find((d) => d.id === id)?.name.toLowerCase().includes(q)
        );
        if (!t.title.toLowerCase().includes(q) && !t.summary.toLowerCase().includes(q) && !destMatch) {
          return false;
        }
      }
      return true;
    });
  }, [tours, destinations, query, durationFilter]);

  return (
    <div className="container py-4 py-md-5 bg-white">
      <div className="mb-4">
        <h1 className="font-display fw-bold h2 mb-1">Curated Tour Packages</h1>
        <p className="text-muted small mb-0">
          Multi-day itineraries connecting Ethiopia’s top cultural, historical, and natural circuits.
        </p>
      </div>

      <div className="mb-3" style={{ maxWidth: 620 }}>
        <SearchActionBar value={query} onChange={setQuery} placeholder="Search tour name or destination..." />
      </div>

      <div className="mb-4">
        <FilterPills options={DURATION_FILTERS} active={durationFilter} onChange={setDurationFilter} />
      </div>

      {loading && tours.length === 0 ? (
        <div className="py-5 text-center">
          <div className="spinner-border text-success" role="status" aria-label="Loading tours" />
        </div>
      ) : filtered.length > 0 ? (
        <div className="row g-4">
          {filtered.map((tour) => (
            <div key={tour.id} className="col-12 col-md-6 col-lg-4">
              <TourCard tour={tour} />
            </div>
          ))}
        </div>
      ) : (
        <EmptyState icon={Briefcase} title="No tour packages found" description="Try adjusting your duration filter or search term." />
      )}
    </div>
  );
}
