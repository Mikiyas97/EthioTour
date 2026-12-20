import { Link } from 'react-router-dom';
import { MapPin, ArrowRight } from 'lucide-react';
import { useAppData } from '../../context/AppDataContext';

export default function RegionsPage() {
  const { regions, destinations, tours, hotels } = useAppData();

  return (
    <div className="container py-4 py-md-5 bg-white">
      <div className="mb-4">
        <h1 className="font-display fw-bold h2 mb-1">Explore Ethiopian Regions</h1>
        <p className="text-muted small mb-0">
          Discover historic circuits, highlands, Rift Valley lakes, and eastern walled cities across {regions.length} regions.
        </p>
      </div>

      <div className="row g-4">
        {regions.map((region) => {
          const match = (item) =>
            item.isPublished !== false &&
            (item.regionId === region.id || (item.region || '').toLowerCase() === region.name.toLowerCase());
          const destCount = destinations.filter(match).length;
          const tourCount = tours.filter(match).length;
          const hotelCount = hotels.filter(match).length;

          return (
            <div key={region.id} className="col-12 col-md-6 col-lg-4">
              <Link
                to={`/destinations?region=${encodeURIComponent(region.id)}`}
                className="et-card et-card-hover p-4 d-flex flex-column justify-content-between text-decoration-none text-dark h-100"
              >
                <div>
                  <div className="d-flex align-items-center justify-content-between mb-2">
                    <span
                      className="d-inline-flex align-items-center justify-content-center rounded-3"
                      style={{ width: 36, height: 36, backgroundColor: 'var(--et-accent-soft)', color: 'var(--et-accent)' }}
                    >
                      <MapPin size={18} />
                    </span>
                    <span className="badge rounded-pill bg-light text-dark border" style={{ fontSize: '0.72rem' }}>
                      {destCount} places
                    </span>
                  </div>
                  <h5 className="font-display fw-bold mb-2">{region.name}</h5>
                  <p className="text-muted small mb-3">{region.description}</p>
                </div>

                <div className="d-flex align-items-center justify-content-between border-top pt-3 small">
                  <span className="text-muted">
                    {tourCount} tour{tourCount === 1 ? '' : 's'} · {hotelCount} stay{hotelCount === 1 ? '' : 's'}
                  </span>
                  <span className="fw-semibold d-inline-flex align-items-center gap-1" style={{ color: 'var(--et-accent)' }}>
                    Explore <ArrowRight size={14} />
                  </span>
                </div>
              </Link>
            </div>
          );
        })}
      </div>
    </div>
  );
}
