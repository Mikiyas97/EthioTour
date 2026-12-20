import { useState, useEffect } from 'react';
import { useParams, Link, useNavigate } from 'react-router-dom';
import {
  ChevronLeft,
  Heart,
  MapPin,
  Clock,
  Ticket,
  Info,
  Landmark,
  ShieldAlert,
  Building2,
  Compass,
  Image as ImageIcon,
  Map as MapIcon,
  CalendarPlus,
  Award,
} from 'lucide-react';
import { useAppData } from '../../context/AppDataContext';
import { useAuth } from '../../context/AuthContext';
import { AddToTripModal, EmptyState } from '../../components/common/CommonUI';
import DestinationMap from '../../components/common/DestinationMap';
import ReviewsSection from '../../components/common/ReviewsSection';
import { DestinationCard, HotelCard, TourCard, ExperienceCard } from '../../components/cards/EntityCards';

const TABS = [
  { key: 'overview', label: 'Overview', icon: Info },
  { key: 'culture', label: 'Culture & History', icon: Landmark },
  { key: 'safety', label: 'Safety & Info', icon: ShieldAlert },
  { key: 'hotels', label: 'Hotels', icon: Building2 },
  { key: 'tours', label: 'Tours & Exp.', icon: Compass },
  { key: 'photos', label: 'Photos', icon: ImageIcon },
  { key: 'map', label: 'Map', icon: MapIcon },
];

export default function DestinationDetailPage() {
  const { id } = useParams();
  const navigate = useNavigate();
  const { destinations, regions, hotels, tours, experiences, fetchDestinationDetail } = useAppData();
  const { currentUser, isFavorite, toggleFavorite } = useAuth();
  const [activeTab, setActiveTab] = useState('overview');
  const [tripModalOpen, setTripModalOpen] = useState(false);
  const [lightboxUrl, setLightboxUrl] = useState(null);
  const [detailLoading, setDetailLoading] = useState(true);

  const destination = destinations.find((d) => d.id === id || d.slug === id);

  useEffect(() => {
    let active = true;
    setDetailLoading(true);
    fetchDestinationDetail(id)
      .catch(() => { })
      .finally(() => {
        if (active) setDetailLoading(false);
      });
    return () => {
      active = false;
    };
  }, [id, fetchDestinationDetail]);

  if (!destination && detailLoading) {
    return (
      <div className="container py-5 text-center">
        <div className="spinner-border text-success" role="status" aria-label="Loading destination" />
      </div>
    );
  }

  if (!destination) {
    return (
      <div className="container py-5">
        <EmptyState
          icon={MapPin}
          title="Destination not found"
          description="This place may have been removed or unpublished."
          action={<Link to="/destinations" className="btn btn-forest btn-sm px-4">Browse Destinations</Link>}
        />
      </div>
    );
  }

  const region = regions.find((r) => r.id === destination.regionId || r.name === destination.region);
  const nearbyHotels = hotels.filter((h) => h.isPublished && h.destinationIds.includes(destination.id));
  const relatedTours = tours.filter((t) => t.isPublished && t.destinationIds.includes(destination.id));
  const relatedExperiences = experiences.filter((e) => e.isPublished && e.destinationId === destination.id);
  const relatedDestinations = destinations
    .filter((d) => d.isPublished && d.id !== destination.id && d.regionId === destination.regionId)
    .slice(0, 3);

  const regionName = region?.name || destination.region;
  const saved = isFavorite('destinations', destination.id);

  const handleFavorite = () => {
    if (!currentUser) {
      navigate('/login');
      return;
    }
    toggleFavorite('destinations', destination.id);
  };

  return (
    <div className="bg-white pb-5">
      {/* Full-bleed Cover Hero */}
      <div className="et-detail-hero">
        <img src={destination.imageUrl} alt={destination.name} />
        <div className="et-detail-scrim" />
        <div className="et-detail-fade" />

        <div className="position-absolute top-0 start-0 end-0 px-3 px-md-4 z-1" style={{ paddingTop: '88px' }}>
          <div className="mx-auto" style={{ maxWidth: 960 }}>
            <Link to="/destinations" className="et-hero-glass-btn rounded-circle p-0" style={{ width: 42, height: 42 }} aria-label="Back to destinations">
              <ChevronLeft size={20} />
            </Link>
          </div>
        </div>

        <div className="position-absolute bottom-0 start-0 end-0 px-3 px-md-4 z-1" style={{ paddingBottom: '76px' }}>
          <div className="mx-auto d-flex flex-column flex-md-row align-items-md-end justify-content-between gap-3" style={{ maxWidth: 960 }}>
            <div>
              <div className="d-flex flex-wrap gap-2 mb-2">
                {(region || destination.region) && (
                  <span className="badge rounded-pill px-3 py-1.5 fw-semibold" style={{ backgroundColor: 'var(--et-accent)', color: '#ffffff' }}>
                    {region?.name || destination.region}
                  </span>
                )}
                {destination.categories.map((cat) => (
                  <span key={cat} className="badge rounded-pill px-3 py-1.5 fw-medium" style={{ backgroundColor: 'rgba(255,255,255,0.18)', color: '#ffffff', backdropFilter: 'blur(6px)' }}>
                    {cat}
                  </span>
                ))}
                {destination.isUnesco && (
                  <span className="badge rounded-pill px-3 py-1.5 fw-semibold d-inline-flex align-items-center gap-1" style={{ backgroundColor: 'var(--et-gold)', color: '#111113' }}>
                    <Award size={12} /> UNESCO Heritage
                  </span>
                )}
              </div>

              <h1 className="font-display fw-bold text-white display-6 mb-2">{destination.name}</h1>

              {(destination.ticketPriceRaw || destination.openingHoursDisplay) && (
                <div className="d-flex flex-wrap align-items-center gap-3 small text-white">
                  {destination.ticketPriceRaw && (
                    <span className="d-inline-flex align-items-center gap-1">
                      <Ticket size={14} style={{ color: 'var(--et-gold)' }} />
                      {destination.ticketPriceRaw}
                    </span>
                  )}
                  {destination.openingHoursDisplay && (
                    <span className="d-inline-flex align-items-center gap-1 text-white-50">
                      <Clock size={14} />
                      {destination.openingHoursDisplay}
                    </span>
                  )}
                </div>
              )}
            </div>

            <div className="d-flex align-items-center gap-2 flex-shrink-0">
              <button
                type="button"
                onClick={() => setTripModalOpen(true)}
                className="btn btn-forest px-4 d-inline-flex align-items-center gap-2"
                style={{ height: 44 }}
              >
                <CalendarPlus size={16} />
                Add to Trip
              </button>
              <button
                type="button"
                onClick={handleFavorite}
                className="et-hero-glass-btn p-0"
                style={{ width: 44 }}
                aria-label="Toggle favorite"
              >
                <Heart size={18} fill={saved ? '#dc2626' : 'none'} color={saved ? '#dc2626' : '#ffffff'} />
              </button>
            </div>
          </div>
        </div>
      </div>

      {/* Main Content Container */}
      <div className="mx-auto px-3 px-md-4 position-relative z-2" style={{ maxWidth: 960, marginTop: '-56px' }}>
        <div className="row g-2 mb-4">
          <div className="col-12 col-sm-6">
            <button
              type="button"
              onClick={() => setActiveTab('tours')}
              className="btn btn-forest w-100 py-2.5 d-inline-flex align-items-center justify-content-center gap-2"
            >
              <Compass size={16} />
              Explore Tours ({relatedTours.length})
            </button>
          </div>
          <div className="col-12 col-sm-6">
            <button
              type="button"
              onClick={() => setActiveTab('hotels')}
              className="btn btn-outline-ink w-100 py-2.5 d-inline-flex align-items-center justify-content-center gap-2"
            >
              <Building2 size={16} />
              Nearby Hotels ({nearbyHotels.length})
            </button>
          </div>
        </div>

        <div className="et-tab-track mb-4">
          {TABS.map((tab) => {
            const count =
              tab.key === 'hotels'
                ? nearbyHotels.length
                : tab.key === 'tours'
                  ? relatedTours.length + relatedExperiences.length
                  : null;
            return (
              <button
                key={tab.key}
                type="button"
                onClick={() => setActiveTab(tab.key)}
                className={`et-tab-btn ${activeTab === tab.key ? 'active' : ''}`}
              >
                <tab.icon size={15} />
                <span>{tab.label}</span>
                {count !== null && (
                  <span
                    className="badge rounded-pill"
                    style={{
                      backgroundColor: activeTab === tab.key ? 'rgba(255,255,255,0.22)' : '#e6e7eb',
                      color: activeTab === tab.key ? '#ffffff' : '#111113',
                      fontSize: '0.7rem',
                    }}
                  >
                    {count}
                  </span>
                )}
              </button>
            );
          })}
        </div>

        {activeTab === 'overview' && (
          <div className="d-flex flex-column gap-3">
            <div className="et-card p-4">
              <h3 className="font-display fw-bold h5 mb-2">About {destination.name}</h3>
              <p className="text-muted mb-0 lh-lg">{destination.backgroundHistory}</p>
            </div>

            <div className="et-card p-4">
              <h3 className="font-display fw-bold h5 mb-3">Visitor Quick Facts</h3>
              <div className="row g-3 small">
                <div className="col-sm-6">
                  <div className="text-muted">Region</div>
                  <div className="fw-semibold">{region?.name || destination.region}</div>
                </div>
                <div className="col-sm-6">
                  <div className="text-muted">Best Time to Visit</div>
                  <div className="fw-semibold">{destination.bestSeason}</div>
                </div>
                {destination.openingHoursDisplay && (
                  <div className="col-sm-6">
                    <div className="text-muted">Opening Hours</div>
                    <div className="fw-semibold">{destination.openingHoursDisplay}</div>
                  </div>
                )}
                {destination.ticketPriceRaw && (
                  <div className="col-sm-6">
                    <div className="text-muted">Entry Fee</div>
                    <div className="fw-semibold">{destination.ticketPriceRaw}</div>
                  </div>
                )}
              </div>
            </div>

            {destination.culturalNote && (
              <div className="et-card p-4">
                <h3 className="font-display fw-bold h5 mb-2">Cultural Highlights</h3>
                <p className="text-muted mb-0 lh-lg">{destination.culturalNote}</p>
              </div>
            )}
          </div>
        )}

        {activeTab === 'culture' && (
          <div className="d-flex flex-column gap-3">
            <div className="et-card p-4">
              <h3 className="font-display fw-bold h5 mb-2">Historical Background</h3>
              <p className="text-muted mb-0 lh-lg">{destination.backgroundHistory}</p>
            </div>
            <div className="et-card p-4">
              <h3 className="font-display fw-bold h5 mb-2">Local Traditions &amp; Heritage</h3>
              <p className="text-muted mb-0 lh-lg">
                {destination.culturalNote || 'Respect local traditions, religious dress codes, and community customs when visiting.'}
              </p>
            </div>
          </div>
        )}

        {activeTab === 'safety' && (
          <div className="d-flex flex-column gap-3">
            <div className="et-card p-4">
              <h3 className="font-display fw-bold h5 mb-2">Safety Guidelines</h3>
              <p className="text-muted mb-0 lh-lg">
                {destination.safetyGuideline || 'Follow guidance from licensed park rangers or local cultural guides and stay hydrated.'}
              </p>
            </div>
            <div className="et-card p-4">
              <h3 className="font-display fw-bold h5 mb-3">Practical Visitor Information</h3>
              <ul className="list-unstyled mb-0 d-flex flex-column gap-2 small">
                {destination.openingHoursDisplay && (
                  <li><strong>Opening Schedule:</strong> {destination.openingHoursDisplay}</li>
                )}
                {destination.ticketPriceRaw && (
                  <li><strong>Ticket Guidance:</strong> {destination.ticketPriceRaw}</li>
                )}
                <li><strong>Recommended Season:</strong> {destination.bestSeason}</li>
              </ul>
            </div>
          </div>
        )}

        {activeTab === 'hotels' && (
          <div className="row g-4">
            {nearbyHotels.length > 0 ? (
              nearbyHotels.map((hotel) => (
                <div key={hotel.id} className="col-12 col-md-6">
                  <HotelCard hotel={hotel} />
                </div>
              ))
            ) : (
              <div className="col-12">
                <EmptyState icon={Building2} title="No hotels listed yet" description="Browse all regional stays in the Hotels directory." />
              </div>
            )}
          </div>
        )}

        {activeTab === 'tours' && (
          <div className="d-flex flex-column gap-4">
            {relatedTours.length > 0 && (
              <div>
                <h4 className="font-display fw-bold h5 mb-3">Tour Packages Covering {destination.name}</h4>
                <div className="row g-4">
                  {relatedTours.map((tour) => (
                    <div key={tour.id} className="col-12 col-md-6">
                      <TourCard tour={tour} />
                    </div>
                  ))}
                </div>
              </div>
            )}
            {relatedExperiences.length > 0 && (
              <div>
                <h4 className="font-display fw-bold h5 mb-3">Local Experiences</h4>
                <div className="row g-4">
                  {relatedExperiences.map((exp) => (
                    <div key={exp.id} className="col-12 col-md-6">
                      <ExperienceCard experience={exp} />
                    </div>
                  ))}
                </div>
              </div>
            )}
            {relatedTours.length === 0 && relatedExperiences.length === 0 && (
              <EmptyState
                icon={Compass}
                title="No curated packages directly linked yet"
                description="Explore all multi-day Ethiopian tour circuits or create your own itinerary."
                action={<Link to="/tours" className="btn btn-forest btn-sm px-4">Browse All Tours</Link>}
              />
            )}
          </div>
        )}

        {activeTab === 'photos' && (
          <div className="row g-3">
            {destination.gallery.map((url, idx) => (
              <div key={idx} className="col-6 col-md-4">
                <button
                  type="button"
                  onClick={() => setLightboxUrl(url)}
                  className="et-card p-0 border-0 w-100 overflow-hidden"
                  style={{ aspectRatio: '4 / 3' }}
                >
                  <img src={url} alt={`${destination.name} ${idx + 1}`} className="w-100 h-100 object-fit-cover" />
                </button>
              </div>
            ))}
          </div>
        )}

        {activeTab === 'map' && (
          <DestinationMap destination={destination} regionName={regionName} />
        )}

        <ReviewsSection contentType="DESTINATION" contentId={destination.id} />

        {relatedDestinations.length > 0 && (
          <section className="mt-5 pt-4 border-top">
            <h3 className="font-display fw-bold h4 mb-3">More in {region?.name || destination.region}</h3>
            <div className="row g-4">
              {relatedDestinations.map((d) => (
                <div key={d.id} className="col-12 col-md-4">
                  <DestinationCard destination={d} />
                </div>
              ))}
            </div>
          </section>
        )}
      </div>

      <AddToTripModal
        isOpen={tripModalOpen}
        onClose={() => setTripModalOpen(false)}
        kind="destination"
        itemId={destination.id}
        itemTitle={destination.name}
      />

      {lightboxUrl && (
        <div
          className="modal d-block"
          style={{ backgroundColor: 'rgba(17,17,19,0.85)' }}
          onClick={() => setLightboxUrl(null)}
        >
          <div className="modal-dialog modal-dialog-centered modal-lg" onClick={(e) => e.stopPropagation()}>
            <div className="modal-content bg-transparent border-0 text-center">
              <img src={lightboxUrl} alt={destination.name} className="img-fluid rounded-4" />
            </div>
          </div>
        </div>
      )}
    </div>
  );
}
