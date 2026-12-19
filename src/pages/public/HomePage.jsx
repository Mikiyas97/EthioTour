import { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { ArrowRight, MapPin, Compass, ShieldCheck } from 'lucide-react';
import { useAppData } from '../../context/AppDataContext';
import { SearchActionBar } from '../../components/common/CommonUI';
import { DestinationCard, ExperienceCard, TourCard, HotelCard } from '../../components/cards/EntityCards';

export default function HomePage() {
  const { destinations, experiences, tours, hotels, regions, siteContent } = useAppData();
  const [search, setSearch] = useState('');
  const navigate = useNavigate();

  const publishedDests = destinations.filter((d) => d.isPublished);
  const featuredDests = siteContent.featuredDestinationIds
    .map((id) => publishedDests.find((d) => d.id === id))
    .filter(Boolean);
  const displayedDests = (featuredDests.length ? featuredDests : publishedDests).slice(0, 4);

  const featuredExps = siteContent.featuredExperienceIds
    .map((id) => experiences.find((e) => e.id === id && e.isPublished))
    .filter(Boolean)
    .slice(0, 3);

  const featuredTours = siteContent.featuredTourIds
    .map((id) => tours.find((t) => t.id === id && t.isPublished))
    .filter(Boolean)
    .slice(0, 3);

  const featuredHotels = siteContent.featuredHotelIds
    .map((id) => hotels.find((h) => h.id === id && h.isPublished))
    .filter(Boolean)
    .slice(0, 4);

  const handleHeroSearch = (e) => {
    e.preventDefault();
    navigate(search.trim() ? `/destinations?q=${encodeURIComponent(search.trim())}` : '/destinations');
  };

  return (
    <div className="bg-white">
      {/* Editorial Hero */}
      <section className="container pt-4 pb-5">
        <div className="et-home-hero">
          <img src={siteContent.heroImageUrl} alt="Simien Mountains, Ethiopia" />
          <div className="et-home-hero-scrim" />
          <div className="position-relative z-1 p-4 p-md-5 w-100" style={{ maxWidth: 780 }}>
            <span className="badge rounded-pill px-3 py-2 mb-3 fw-semibold" style={{ backgroundColor: 'var(--et-accent)', color: '#ffffff' }}>
              50 Destinations Across {regions.length} Regions
            </span>
            <h1 className="font-display fw-bold text-white display-5 mb-3">
              {siteContent.heroTitle}
            </h1>
            <p className="mb-4 fs-6" style={{ maxWidth: 600, color: 'rgba(255, 255, 255, 0.88)' }}>
              {siteContent.heroSubtitle}
            </p>
            <form onSubmit={handleHeroSearch} style={{ maxWidth: 560 }}>
              <SearchActionBar
                value={search}
                onChange={setSearch}
                placeholder="Search Lalibela, Simien, Danakil, Harar..."
                rightAction={
                  <button type="submit" className="btn btn-coral btn-sm px-3 py-2">
                    Explore
                  </button>
                }
              />
            </form>
          </div>
        </div>
      </section>

      {/* Featured Destinations */}
      <section className="container py-4">
        <div className="d-flex justify-content-between align-items-end mb-4">
          <div>
            <h2 className="font-display fw-bold h3 mb-1">Featured Destinations</h2>
            <p className="text-muted small mb-0">Iconic landmarks, highlands, and sacred sites from across Ethiopia.</p>
          </div>
          <Link to="/destinations" className="text-decoration-none fw-semibold small d-inline-flex align-items-center gap-1" style={{ color: 'var(--et-accent)' }}>
            All 50 places <ArrowRight size={15} />
          </Link>
        </div>
        <div className="row g-4">
          {displayedDests.map((dest) => (
            <div key={dest.id} className="col-12 col-sm-6 col-lg-3">
              <DestinationCard destination={dest} />
            </div>
          ))}
        </div>
      </section>

      {/* Selected Experiences */}
      <section className="container py-5">
        <div className="d-flex justify-content-between align-items-end mb-4">
          <div>
            <h2 className="font-display fw-bold h3 mb-1">Selected Experiences</h2>
            <p className="text-muted small mb-0">Coffee rituals, highland treks, and living heritage.</p>
          </div>
          <Link to="/experiences" className="text-decoration-none fw-semibold small d-inline-flex align-items-center gap-1" style={{ color: 'var(--et-accent)' }}>
            Explore experiences <ArrowRight size={15} />
          </Link>
        </div>
        <div className="row g-4">
          {featuredExps.map((exp) => (
            <div key={exp.id} className="col-12 col-md-4">
              <ExperienceCard experience={exp} />
            </div>
          ))}
        </div>
      </section>

      {/* Featured Tour Packages */}
      <section className="container py-4">
        <div className="d-flex justify-content-between align-items-end mb-4">
          <div>
            <h2 className="font-display fw-bold h3 mb-1">Curated Tour Packages</h2>
            <p className="text-muted small mb-0">Multi-day routes linking Ethiopia’s natural and historical regions.</p>
          </div>
          <Link to="/tours" className="text-decoration-none fw-semibold small d-inline-flex align-items-center gap-1" style={{ color: 'var(--et-accent)' }}>
            View all tours <ArrowRight size={15} />
          </Link>
        </div>
        <div className="row g-4">
          {featuredTours.map((tour) => (
            <div key={tour.id} className="col-12 col-md-4">
              <TourCard tour={tour} />
            </div>
          ))}
        </div>
      </section>

      {/* Selected Accommodations */}
      <section className="container py-5">
        <div className="d-flex justify-content-between align-items-end mb-4">
          <div>
            <h2 className="font-display fw-bold h3 mb-1">Selected Accommodations</h2>
            <p className="text-muted small mb-0">Eco-lodges and regional hotels near major parks and heritage towns.</p>
          </div>
          <Link to="/hotels" className="text-decoration-none fw-semibold small d-inline-flex align-items-center gap-1" style={{ color: 'var(--et-accent)' }}>
            Browse stays <ArrowRight size={15} />
          </Link>
        </div>
        <div className="row g-4">
          {featuredHotels.map((hotel) => (
            <div key={hotel.id} className="col-12 col-sm-6 col-lg-3">
              <HotelCard hotel={hotel} />
            </div>
          ))}
        </div>
      </section>

      {/* Concise Editorial Travel Guide Strip */}
      {siteContent.promoBanner?.enabled && (
        <section className="container pb-5">
          <div className="et-card p-4 p-md-5 d-flex flex-column flex-md-row align-items-md-center justify-content-between gap-4">
            <div style={{ maxWidth: 620 }}>
              <div className="d-flex align-items-center gap-2 small fw-semibold mb-2" style={{ color: 'var(--et-accent)' }}>
                <Compass size={16} /> Practical Planning
              </div>
              <h3 className="font-display fw-bold h4 mb-2">{siteContent.promoBanner.title}</h3>
              <p className="text-muted small mb-0">{siteContent.promoBanner.subtitle}</p>
            </div>
            <div className="d-flex flex-wrap gap-2 flex-shrink-0">
              <Link to="/guide" className="btn btn-outline-ink px-4 py-2.5 d-inline-flex align-items-center gap-2">
                <ShieldCheck size={16} /> Travel Guide
              </Link>
              <Link to={siteContent.promoBanner.targetUrl || '/tours'} className="btn btn-coral px-4 py-2.5 d-inline-flex align-items-center gap-2">
                <MapPin size={16} /> Browse Circuits
              </Link>
            </div>
          </div>
        </section>
      )}
    </div>
  );
}
