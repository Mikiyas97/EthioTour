import { Link } from 'react-router-dom';
import { Calendar, Clock, Car, ShieldCheck } from 'lucide-react';
import { useAppData } from '../../context/AppDataContext';

const ICONS = {
  seasons: Calendar,
  'time-calendar': Clock,
  transport: Car,
  'culture-etiquette': ShieldCheck,
};

export default function TravelGuidePage() {
  const { travelGuideSections } = useAppData();

  return (
    <div className="container py-4 py-md-5 bg-white" style={{ maxWidth: 920 }}>
      <div className="mb-4">
        <h1 className="font-display fw-bold h2 mb-1">Ethiopia Travel Guide</h1>
        <p className="text-muted small mb-0">
          Essential seasonal, cultural, transportation, and local-time guidance for planning your route.
        </p>
      </div>

      <div className="d-flex flex-column gap-4">
        {travelGuideSections.map((sec) => {
          const Icon = ICONS[sec.id] || ShieldCheck;
          return (
            <section key={sec.id} className="et-card p-4">
              <div className="d-flex align-items-center gap-2 mb-2">
                <span
                  className="d-inline-flex align-items-center justify-content-center rounded-3"
                  style={{ width: 34, height: 34, backgroundColor: 'var(--et-accent-soft)', color: 'var(--et-accent)' }}
                >
                  <Icon size={18} />
                </span>
                <h2 className="font-display fw-bold h5 mb-0">{sec.title}</h2>
              </div>
              <p className="text-muted small mb-3">{sec.summary}</p>
              <ul className="mb-0 small d-flex flex-column gap-2 text-dark">
                {sec.points.map((pt, idx) => (
                  <li key={idx}>{pt}</li>
                ))}
              </ul>
            </section>
          );
        })}
      </div>

      <div className="et-card p-4 mt-4 d-flex flex-column flex-sm-row align-items-sm-center justify-content-between gap-3">
        <div>
          <h5 className="font-display fw-bold mb-1">Ready to explore specific regions?</h5>
          <p className="text-muted small mb-0">Filter all 50 destinations by region, category, or safety guidance.</p>
        </div>
        <Link to="/destinations" className="btn btn-forest px-4 flex-shrink-0">Browse Destinations</Link>
      </div>
    </div>
  );
}
