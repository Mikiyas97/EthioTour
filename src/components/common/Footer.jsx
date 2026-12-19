import { Link } from 'react-router-dom';
import { Compass, MapPin } from 'lucide-react';

export default function Footer() {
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
              Editorial Ethiopian tourism discovery and demonstration booking platform connecting travelers with historic landmarks, nature parks, cultural experiences, and local stays.
            </p>
          </div>

          <div className="col-6 col-lg-2">
            <h6 className="font-display fw-semibold small text-uppercase text-muted mb-3">Explore</h6>
            <ul className="list-unstyled small d-flex flex-column gap-2">
              <li><Link to="/destinations" className="text-decoration-none text-muted">Destinations</Link></li>
              <li><Link to="/experiences" className="text-decoration-none text-muted">Experiences</Link></li>
              <li><Link to="/tours" className="text-decoration-none text-muted">Tour Packages</Link></li>
              <li><Link to="/hotels" className="text-decoration-none text-muted">Hotels</Link></li>
            </ul>
          </div>

          <div className="col-6 col-lg-3">
            <h6 className="font-display fw-semibold small text-uppercase text-muted mb-3">Plan &amp; Account</h6>
            <ul className="list-unstyled small d-flex flex-column gap-2">
              <li><Link to="/guide" className="text-decoration-none text-muted">Ethiopia Travel Guide</Link></li>
              <li><Link to="/account/trips" className="text-decoration-none text-muted">Trip Itineraries</Link></li>
              <li><Link to="/account/bookings" className="text-decoration-none text-muted">My Bookings</Link></li>
              <li><Link to="/login" className="text-decoration-none text-muted">Sign In</Link></li>
            </ul>
          </div>

          <div className="col-lg-3">
            <h6 className="font-display fw-semibold small text-uppercase text-muted mb-3">Demo Notice</h6>
            <p className="text-muted small mb-2">
              Prices, room counts, and bookings on this platform are simulated for demonstration purposes only.
            </p>
            <div className="d-flex align-items-center gap-1 small text-muted">
              <MapPin size={14} style={{ color: 'var(--et-accent)' }} />
              <span>Addis Ababa, Ethiopia</span>
            </div>
          </div>
        </div>

        <div className="border-top pt-3 d-flex flex-column flex-sm-row align-items-center justify-content-between gap-2 small text-muted">
          <span>© 2026 EthioTour. Demonstration platform.</span>
          <span>50 destinations sourced from regional tourism records.</span>
        </div>
      </div>
    </footer>
  );
}
