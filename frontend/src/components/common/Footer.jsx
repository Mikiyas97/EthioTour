import { Link } from 'react-router-dom';
import { Compass, MapPin } from 'lucide-react';
import { useAppData } from '../../context/AppDataContext';

export default function Footer() {
  const { destinations } = useAppData();
  const destCount = destinations.filter((d) => d.isPublished).length;

  return (
    <footer className="border-top bg-white pt-5 pb-5 pb-md-4 mt-5">
      <div className="container">
        <div className="row g-4 pb-4">
          <div className="col-lg-4">
            <Link to="/" className="d-inline-flex align-items-center gap-2 text-decoration-none mb-3">
              <span
                className="d-inline-flex align-items-center justify-content-center rounded-3"
                style={{ width: 34, height: 34, backgroundColor: 'var(--et-accent)', color: '#ffffff' }}
              >
                <Compass size={18} />
              </span>
              <span className="font-display fw-bold fs-5 text-dark">
                Ethio<span style={{ color: 'var(--et-accent)' }}>Tour</span>
              </span>
            </Link>
            <p className="text-muted small mb-0" style={{ maxWidth: 320 }}>
              Ethiopian tourism discovery and planning platform connecting travelers with historic landmarks, national parks, festivals, cuisine, and stays.
            </p>
          </div>

          <div className="col-6 col-lg-2">
            <h6 className="font-display fw-semibold small text-uppercase text-muted mb-3">Explore</h6>
            <ul className="list-unstyled small d-flex flex-column gap-2">
              <li><Link to="/destinations" className="text-decoration-none text-muted">Destinations</Link></li>
              <li><Link to="/regions" className="text-decoration-none text-muted">Regions</Link></li>
              <li><Link to="/events" className="text-decoration-none text-muted">Events &amp; Festivals</Link></li>
              <li><Link to="/food-culture" className="text-decoration-none text-muted">Food &amp; Culture</Link></li>
            </ul>
          </div>

          <div className="col-6 col-lg-3">
            <h6 className="font-display fw-semibold small text-uppercase text-muted mb-3">Plan &amp; Stay</h6>
            <ul className="list-unstyled small d-flex flex-column gap-2">
              <li><Link to="/tours" className="text-decoration-none text-muted">Tour Packages</Link></li>
              <li><Link to="/hotels" className="text-decoration-none text-muted">Hotels &amp; Lodges</Link></li>
              <li><Link to="/guide" className="text-decoration-none text-muted">Ethiopia Travel Guide</Link></li>
              <li><Link to="/account/trips" className="text-decoration-none text-muted">Trip Itineraries</Link></li>
            </ul>
          </div>

          <div className="col-lg-3">
            <h6 className="font-display fw-semibold small text-uppercase text-muted mb-3">Ethiopia</h6>
            <p className="text-muted small mb-2">
              Curated regional heritage, natural parks, and seasonal cultural circuits across the Land of Origins.
            </p>
            <div className="d-flex align-items-center gap-1 small text-muted">
              <MapPin size={14} style={{ color: 'var(--et-accent)' }} />
              <span>Addis Ababa, Ethiopia</span>
            </div>
          </div>
        </div>

        <div className="border-top pt-3 d-flex flex-column flex-sm-row align-items-center justify-content-between gap-2 small text-muted">
          <span>© 2026 EthioTour.</span>
          <span>{destCount} published destinations across Ethiopia.</span>
        </div>
      </div>
    </footer>
  );
}
