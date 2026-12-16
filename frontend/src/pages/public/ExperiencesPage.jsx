import { useState, useMemo } from 'react';
import { Sparkles } from 'lucide-react';
import { useAppData } from '../../context/AppDataContext';
import { SearchActionBar, FilterPills, EmptyState } from '../../components/common/CommonUI';
import { ExperienceCard } from '../../components/cards/EntityCards';

export default function ExperiencesPage() {
  const { experiences, loading } = useAppData();
  const [query, setQuery] = useState('');
  const [category, setCategory] = useState('all');

  const published = useMemo(() => experiences.filter((e) => e.isPublished), [experiences]);

  const options = useMemo(() => {
    const categories = Array.from(new Set(published.map((e) => e.category).filter(Boolean))).sort();
    return [
      { value: 'all', label: 'All Experiences' },
      ...categories.map((c) => ({ value: c, label: c })),
    ];
  }, [published]);

  const filtered = useMemo(() => {
    const q = query.trim().toLowerCase();
    return published.filter((e) => {
      if (category !== 'all' && e.category !== category) return false;
      if (q && !e.title.toLowerCase().includes(q) && !e.locationLabel.toLowerCase().includes(q) && !e.summary.toLowerCase().includes(q)) {
        return false;
      }
      return true;
    });
  }, [published, query, category]);

  return (
    <div className="container py-4 py-md-5 bg-white">
      <div className="mb-4">
        <h1 className="font-display fw-bold h2 mb-1">Cultural &amp; Nature Experiences</h1>
        <p className="text-muted small mb-0">Coffee ceremonies, seasonal festivals, highland treks, and local traditions.</p>
      </div>

      <div className="mb-3" style={{ maxWidth: 620 }}>
        <SearchActionBar value={query} onChange={setQuery} placeholder="Search experiences or locations..." />
      </div>

      <div className="mb-4">
        <FilterPills options={options} active={category} onChange={setCategory} />
      </div>

      {loading && experiences.length === 0 ? (
        <div className="py-5 text-center">
          <div className="spinner-border text-success" role="status" aria-label="Loading experiences" />
        </div>
      ) : filtered.length > 0 ? (
        <div className="row g-4">
          {filtered.map((exp) => (
            <div key={exp.id} className="col-12 col-md-6 col-lg-4">
              <ExperienceCard experience={exp} />
            </div>
          ))}
        </div>
      ) : (
        <EmptyState icon={Sparkles} title="No experiences found" description="Try another category or keyword." />
      )}
    </div>
  );
}
