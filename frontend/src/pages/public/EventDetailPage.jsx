import { useState, useEffect } from 'react';
import { useParams, Link } from 'react-router-dom';
import { ChevronLeft, Calendar, MapPin } from 'lucide-react';
import { useAppData } from '../../context/AppDataContext';
import { EmptyState } from '../../components/common/CommonUI';

export default function EventDetailPage() {
  const { id } = useParams();
  const { events, fetchEventDetail } = useAppData();
  const [loading, setLoading] = useState(false);

  const event = events.find((e) => e.id === id || e.slug === id);

  useEffect(() => {
    if (event) return;
    setLoading(true);
    fetchEventDetail(id).catch(() => {}).finally(() => setLoading(false));
  }, [id, event, fetchEventDetail]);

  if (!event && loading) {
    return (
      <div className="container py-5 text-center">
        <div className="spinner-border text-success" role="status" aria-label="Loading event" />
      </div>
    );
  }

  if (!event) {
    return (
      <div className="container py-5">
        <EmptyState title="Event not found" action={<Link to="/events" className="btn btn-forest btn-sm px-4">All Events</Link>} />
      </div>
    );
  }

  return (
    <div className="container py-4 py-md-5 bg-white" style={{ maxWidth: 920 }}>
      <Link to="/events" className="btn btn-outline-ink btn-sm mb-3 d-inline-flex align-items-center gap-1">
        <ChevronLeft size={16} /> Events &amp; Festivals
      </Link>

      <div className="et-card overflow-hidden mb-4">
        <div style={{ maxHeight: 380, overflow: 'hidden' }}>
          <img src={event.imageUrl} alt={event.name} className="w-100 object-fit-cover" style={{ maxHeight: 380 }} />
        </div>
        <div className="p-4">
          <div className="d-flex flex-wrap gap-2 mb-2">
            <span className="badge rounded-pill px-3 py-1" style={{ backgroundColor: 'var(--et-accent)', color: '#ffffff' }}>
              {event.eventMonth}
            </span>
            <span className="badge rounded-pill bg-light text-dark border px-3 py-1">{event.category}</span>
            <span className="badge rounded-pill bg-light text-dark border px-3 py-1">{event.region}</span>
          </div>
          <h1 className="font-display fw-bold h2 mb-2">{event.name}</h1>
          <div className="d-flex flex-wrap gap-3 small text-muted">
            <span className="d-inline-flex align-items-center gap-1"><MapPin size={14} style={{ color: 'var(--et-accent)' }} /> {event.location}</span>
            {event.eventDate && <span className="d-inline-flex align-items-center gap-1"><Calendar size={14} /> {event.eventDate}</span>}
          </div>
        </div>
      </div>

      <div className="et-card p-4">
        <h4 className="font-display fw-bold h5 mb-2">About This Celebration</h4>
        <p className="text-muted lh-lg mb-0">{event.description}</p>
      </div>
    </div>
  );
}
