import { useState, useEffect } from 'react';
import { useParams, Link, useNavigate } from 'react-router-dom';
import { ChevronLeft, Check, X, Heart, CalendarPlus, MapPin, Clock } from 'lucide-react';
import { useAppData } from '../../context/AppDataContext';
import { useAuth } from '../../context/AuthContext';
import { TourBookingWidget } from '../../components/booking/BookingWidgets';
import { AddToTripModal, EmptyState } from '../../components/common/CommonUI';
import ReviewsSection from '../../components/common/ReviewsSection';

export default function TourDetailPage() {
  const { id } = useParams();
  const navigate = useNavigate();
  const { tours, destinations, regions, fetchTourDetail } = useAppData();
  const { currentUser, isFavorite, toggleFavorite } = useAuth();
  const [tripOpen, setTripOpen] = useState(false);
  const [loading, setLoading] = useState(false);

  const tour = tours.find((t) => t.id === id || t.slug === id);

  useEffect(() => {
    if (tour) return;
    setLoading(true);
    fetchTourDetail(id).catch(() => {}).finally(() => setLoading(false));
  }, [id, tour, fetchTourDetail]);

  if (!tour && loading) {
    return (
      <div className="container py-5 text-center">
        <div className="spinner-border text-success" role="status" aria-label="Loading tour" />
      </div>
    );
  }

  if (!tour) {
    return (
      <div className="container py-5">
        <EmptyState title="Tour package not found" action={<Link to="/tours" className="btn btn-forest btn-sm px-4">All Tours</Link>} />
      </div>
    );
  }

  const coveredDestinations = tour.destinationIds
    .map((dId) => destinations.find((d) => d.id === dId))
    .filter(Boolean);
  const saved = isFavorite('tours', tour.id);

  const handleSave = () => {
    if (!currentUser) {
      navigate('/login');
      return;
    }
    toggleFavorite('tours', tour.id);
  };

  return (
    <div className="container py-4 py-md-5 bg-white">
      <Link to="/tours" className="btn btn-outline-ink btn-sm mb-3 d-inline-flex align-items-center gap-1">
        <ChevronLeft size={16} /> All Tours
      </Link>

      <div className="row g-4">
        <div className="col-lg-8">
          <div className="et-card overflow-hidden mb-4">
            <div style={{ maxHeight: 380, overflow: 'hidden' }}>
              <img src={tour.imageUrl} alt={tour.title} className="w-100 object-fit-cover" style={{ maxHeight: 380 }} />
            </div>
            <div className="p-4">
              <div className="d-flex flex-wrap justify-content-between align-items-start gap-3">
                <div>
                  <div className="d-flex flex-wrap gap-2 mb-2">
                    <span className="badge rounded-pill px-3 py-1" style={{ backgroundColor: 'var(--et-accent)', color: '#ffffff' }}>
                      <Clock size={12} className="me-1" /> {tour.durationLabel}
                    </span>
                    <span className="badge rounded-pill bg-light text-dark border px-3 py-1">{tour.difficulty}</span>
                  </div>
                  <h1 className="font-display fw-bold h2 mb-2">{tour.title}</h1>
                  <p className="text-muted mb-0">{tour.summary}</p>
                </div>
                <div className="d-flex gap-2">
                  <button type="button" onClick={() => setTripOpen(true)} className="btn btn-outline-ink btn-sm px-3 d-inline-flex align-items-center gap-1">
                    <CalendarPlus size={15} /> Trip
                  </button>
                  <button type="button" onClick={handleSave} className="btn btn-outline-ink btn-sm px-3 d-inline-flex align-items-center gap-1">
                    <Heart size={15} fill={saved ? '#dc2626' : 'none'} color={saved ? '#dc2626' : '#111113'} />
                  </button>
                </div>
              </div>
            </div>
          </div>

          {coveredDestinations.length > 0 && (
            <div className="et-card p-4 mb-4">
              <h3 className="font-display fw-bold h5 mb-3">Destinations Covered</h3>
              <div className="row g-3">
                {coveredDestinations.map((dest) => {
                  const regionName = regions.find((r) => r.id === dest.regionId)?.name || dest.region;
                  return (
                    <div key={dest.id} className="col-6 col-md-4">
                      <Link
                        to={`/destinations/${dest.id}`}
                        className="et-card et-card-hover d-block text-decoration-none text-dark h-100"
                      >
                        <div className="et-card-media" style={{ aspectRatio: '16 / 10' }}>
                          <img src={dest.imageUrl} alt={dest.name} loading="lazy" />
                          <div className="et-media-scrim" />
                          {regionName && (
                            <span
                              className="position-absolute top-0 start-0 m-2 badge rounded-pill bg-white text-dark fw-semibold px-2 py-1"
                              style={{ fontSize: '0.66rem' }}
                            >
                              {regionName}
                            </span>
                          )}
                        </div>
                        <div className="p-2 p-sm-3">
                          <div className="font-display fw-bold small text-truncate mb-1">{dest.name}</div>
                          <div className="d-flex align-items-center gap-1 text-muted" style={{ fontSize: '0.72rem' }}>
                            <MapPin size={11} style={{ color: 'var(--et-accent)' }} />
                            <span className="text-truncate">{dest.categories?.[0] || regionName}</span>
                          </div>
                        </div>
                      </Link>
                    </div>
                  );
                })}
              </div>
            </div>
          )}

          {tour.itinerary.length > 0 && (
            <div className="et-card p-4 mb-4">
              <h3 className="font-display fw-bold h5 mb-3">Day-by-Day Itinerary</h3>
              <div className="d-flex flex-column gap-3">
                {tour.itinerary.map((stop) => (
                  <div key={stop.day} className="d-flex gap-3 pb-3 border-bottom">
                    <span
                      className="badge rounded-pill d-inline-flex align-items-center justify-content-center flex-shrink-0"
                      style={{ width: 58, height: 28, backgroundColor: 'var(--et-accent-soft)', color: 'var(--et-accent)' }}
                    >
                      Day {stop.day}
                    </span>
                    <div>
                      <h6 className="font-display fw-semibold mb-1">{stop.title}</h6>
                      <p className="text-muted small mb-0">{stop.description}</p>
                    </div>
                  </div>
                ))}
              </div>
            </div>
          )}

          {(tour.inclusions.length > 0 || tour.exclusions.length > 0) && (
            <div className="row g-3">
              <div className="col-md-6">
                <div className="et-card p-4 h-100">
                  <h5 className="font-display fw-bold h6 mb-3">Included Services</h5>
                  <ul className="list-unstyled small d-flex flex-column gap-2 mb-0">
                    {tour.inclusions.map((inc, idx) => (
                      <li key={idx} className="d-flex align-items-start gap-2">
                        <Check size={15} className="text-success flex-shrink-0 mt-0.5" />
                        <span>{inc}</span>
                      </li>
                    ))}
                  </ul>
                </div>
              </div>
              <div className="col-md-6">
                <div className="et-card p-4 h-100">
                  <h5 className="font-display fw-bold h6 mb-3">Excluded</h5>
                  <ul className="list-unstyled small d-flex flex-column gap-2 mb-0 text-muted">
                    {tour.exclusions.map((exc, idx) => (
                      <li key={idx} className="d-flex align-items-start gap-2">
                        <X size={15} className="text-danger flex-shrink-0 mt-0.5" />
                        <span>{exc}</span>
                      </li>
                    ))}
                  </ul>
                </div>
              </div>
            </div>
          )}

          <ReviewsSection contentType="TOUR_PACKAGE" contentId={tour.id} />
        </div>

        <div className="col-lg-4">
          <div className="sticky-top" style={{ top: 88 }}>
            <TourBookingWidget tour={tour} />
          </div>
        </div>
      </div>

      <AddToTripModal isOpen={tripOpen} onClose={() => setTripOpen(false)} kind="tour" itemId={tour.id} itemTitle={tour.title} />
    </div>
  );
}
