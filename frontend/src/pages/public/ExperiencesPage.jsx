import { useState, useMemo } from 'react';
import { Sparkles } from 'lucide-react';
import { useAppData } from '../../context/AppDataContext';
import { experienceCategories } from '../../data/demoSeed';
import { SearchActionBar, FilterPills, EmptyState } from '../../components/common/CommonUI';
import { ExperienceCard } from '../../components/cards/EntityCards';

export default function ExperiencesPage() {
  const { experiences } = useAppData();
  const [query, setQuery] = useState('');
  const [category, setCategory] = useState('all');

  const options = [
    { value: 'all', label: 'All Experiences' },
    ...experienceCategories.map((c) => ({ value: c, label: c })),
  ];

  const filtered = useMemo(() => {
    const q = query.trim().toLowerCase();
    return experiences.filter((e) => {
      if (!e.isPublished) return false;
      if (category !== 'all' && e.category !== category) return false;
      if (q && !e.title.toLowerCase().includes(q) && !e.locationLabel.toLowerCase().includes(q)) return false;
      return true;
    });
  }, [experiences, query, category]);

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

      {filtered.length > 0 ? (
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
