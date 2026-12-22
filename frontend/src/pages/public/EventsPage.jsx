import { useState, useMemo } from 'react';
import { Link } from 'react-router-dom';
import { ArrowRight, Calendar, MapPin } from 'lucide-react';
import { useAppData } from '../../context/AppDataContext';
import { SearchActionBar, FilterPills, EmptyState } from '../../components/common/CommonUI';

export default function EventsPage() {
  const { events, regions, loading } = useAppData();
  const [query, setQuery] = useState('');
  const [monthFilter, setMonthFilter] = useState('all');
  const [regionFilter, setRegionFilter] = useState('all');

  const monthOptions = useMemo(() => {
    const months = Array.from(new Set(events.map((e) => e.eventMonth).filter(Boolean)));
    return [
      { value: 'all', label: 'All Months' },
      ...months.map((m) => ({ value: m, label: m })),
    ];
  }, [events]);

  const filtered = useMemo(() => {
    const q = query.trim().toLowerCase();
    return events.filter((ev) => {
      if (monthFilter !== 'all' && ev.eventMonth !== monthFilter) return false;
      if (regionFilter !== 'all' && ev.regionId !== regionFilter && ev.region.toLowerCase() !== regionFilter.toLowerCase()) {
        return false;
      }
      if (
        q &&
        !ev.name.toLowerCase().includes(q) &&
        !ev.summary.toLowerCase().includes(q) &&
        !ev.location.toLowerCase().includes(q)
      ) {
        return false;
      }
      return true;
    });
  }, [events, query, monthFilter, regionFilter]);

  return (
    <div className="container py-4 py-md-5 bg-white">
      <div className="mb-4">
        <h1 className="font-display fw-bold h2 mb-1">Events &amp; Festivals</h1>
        <p className="text-muted small mb-0">
          Explore Ethiopia’s seasonal celebrations, UNESCO-listed processions, and cultural gatherings.
        </p>
      </div>

      <div className="row g-3 align-items-center mb-3">
        <div className="col-12 col-md-8">
          <SearchActionBar value={query} onChange={setQuery} placeholder="Search festival, city, or region..." />
        </div>
        <div className="col-12 col-md-4">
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
      </div>

      <div className="mb-4">
        <FilterPills options={monthOptions} active={monthFilter} onChange={setMonthFilter} />
      </div>

      {loading && events.length === 0 ? (
        <div className="py-5 text-center">
          <div className="spinner-border text-success" role="status" aria-label="Loading events" />
        </div>
      ) : filtered.length > 0 ? (
        <div className="row g-4">
          {filtered.map((ev) => (
            <div key={ev.id} className="col-12 col-md-6 col-lg-4">
              <Link to={`/events/${ev.id}`} className="et-card et-card-hover d-flex flex-column text-decoration-none text-dark h-100">
                <div className="et-card-media">
                  <img src={ev.imageUrl} alt={ev.name} loading="lazy" />
                  <div className="et-media-scrim" />
                  <span
                    className="position-absolute top-0 start-0 m-3 badge rounded-pill px-2.5 py-1 fw-semibold d-inline-flex align-items-center gap-1"
                    style={{ backgroundColor: 'var(--et-accent)', color: '#ffffff', fontSize: '0.72rem' }}
                  >
                    <Calendar size={11} />
                    {ev.eventMonth}
                  </span>
                  <span className="position-absolute top-0 end-0 m-3 badge rounded-pill bg-white text-dark fw-semibold px-2.5 py-1" style={{ fontSize: '0.72rem' }}>
                    {ev.category}
                  </span>
                </div>
                <div className="p-3 p-md-4 d-flex flex-column flex-grow-1">
                  <div className="d-flex align-items-center gap-2 text-muted small mb-1">
                    <MapPin size={13} style={{ color: 'var(--et-accent)' }} />
                    <span className="text-truncate">{ev.location}</span>
                  </div>
                  <h5 className="font-display fw-bold mb-2">{ev.name}</h5>
                  <p className="text-muted small mb-3" style={{ display: '-webkit-box', WebkitLineClamp: 2, WebkitBoxOrient: 'vertical', overflow: 'hidden' }}>
                    {ev.summary}
                  </p>
                  <div className="d-flex align-items-center justify-content-between small border-top pt-2 mt-auto">
                    <span className="d-inline-flex align-items-center gap-1 text-muted">
                      <Calendar size={13} />
                      {ev.eventDate || ev.eventMonth}
                    </span>
                    <span className="btn btn-outline-ink btn-sm px-2.5 py-1 d-inline-flex align-items-center gap-1" style={{ fontSize: '0.76rem' }}>
                      <Calendar size={13} style={{ color: 'var(--et-accent)' }} />
                      Event Guide <ArrowRight size={13} />
                    </span>
                  </div>
                </div>
              </Link>
            </div>
          ))}
        </div>
      ) : (
        <EmptyState icon={Calendar} title="No events match your filters" description="Try another month or region." />
      )}
    </div>
  );
}
