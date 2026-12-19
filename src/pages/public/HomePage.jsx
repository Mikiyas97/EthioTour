import { useState, useEffect, useMemo } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { ArrowRight, ArrowUpRight, MapPin, Compass, ShieldCheck, Search, Pause, Play, Heart } from 'lucide-react';
import { useAppData } from '../../context/AppDataContext';
import { useAuth } from '../../context/AuthContext';
import { ExperienceCard, TourCard, HotelCard } from '../../components/cards/EntityCards';

const HERO_SPOTLIGHT_IDS = ['lalibela', 'bluenile', 'gondar', 'simienmountains', 'laketana'];

export default function HomePage() {
  const { destinations, experiences, tours, hotels, regions, siteContent } = useAppData();
  const { currentUser, isFavorite, toggleFavorite } = useAuth();
  const [search, setSearch] = useState('');
  const [activeIdx, setActiveIdx] = useState(2);
  const [isPlaying, setIsPlaying] = useState(true);
  const navigate = useNavigate();

  const publishedDests = useMemo(() => destinations.filter((d) => d.isPublished), [destinations]);

  const spotlightDests = useMemo(() => {
    const picked = HERO_SPOTLIGHT_IDS
      .map((id) => publishedDests.find((d) => d.id === id))
      .filter(Boolean);
    return picked.length === 5 ? picked : publishedDests.slice(0, 5);
  }, [publishedDests]);

  useEffect(() => {
    if (!isPlaying || spotlightDests.length <= 1) return undefined;
    const timer = setInterval(() => {
      setActiveIdx((prev) => (prev + 1) % spotlightDests.length);
    }, 5000);
    return () => clearInterval(timer);
  }, [isPlaying, spotlightDests.length]);

  const activeSpot = spotlightDests[activeIdx] || spotlightDests[0];
  const activeRegionName = regions.find((r) => r.id === activeSpot?.regionId)?.name || 'Ethiopia';

  // Arrange fan order so the active card sits centered at slot 2
  const orderedFan = useMemo(() => {
    if (spotlightDests.length < 5) return spotlightDests.map((d, i) => ({ dest: d, origIdx: i, isCenter: i === activeIdx }));
    const slots = [];
    for (let offset = -2; offset <= 2; offset += 1) {
      const idx = (activeIdx + offset + spotlightDests.length) % spotlightDests.length;
      slots.push({ dest: spotlightDests[idx], origIdx: idx, isCenter: offset === 0 });
    }
    return slots;
  }, [spotlightDests, activeIdx]);

  const featuredDests = siteContent.featuredDestinationIds
    .map((id) => publishedDests.find((d) => d.id === id))
    .filter(Boolean);
  const displayedDests = useMemo(() => {
    const combined = [...featuredDests];
    for (const d of publishedDests) {
      if (combined.length >= 6) break;
      if (!combined.some((x) => x.id === d.id)) combined.push(d);
    }
    return combined.slice(0, 6);
  }, [featuredDests, publishedDests]);

  const handleToggleDestFavorite = (e, destId) => {
    e.preventDefault();
    e.stopPropagation();
    if (!currentUser) {
      navigate('/login');
      return;
    }
    toggleFavorite('destinations', destId);
  };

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
      {/* Editorial Hero with Centered Search & 5-Card Staggered Showcase */}
      <section className="container pt-3 pb-5">
        <div className="et-home-hero">
          <img
            src={activeSpot?.imageUrl || siteContent.heroImageUrl}
            alt={activeSpot?.name || 'Ethiopia'}
            className="et-home-hero-bg"
          />
          <div className="et-home-hero-scrim" />

          <div className="position-relative z-1 w-100 d-flex flex-column align-items-center">
            <span className="et-hero-eyebrow mb-2">Land of Origins</span>

            <h1 className="font-display fw-bold text-white display-4 mb-3" style={{ maxWidth: 740 }}>
              Discover Ethiopia.
            </h1>

            <p className="small mb-4 d-none d-md-block" style={{ maxWidth: 560, color: 'rgba(255,255,255,0.85)' }}>
              {siteContent.heroSubtitle}
            </p>

            <form onSubmit={handleHeroSearch} className="et-hero-search">
              <Search size={18} className="text-muted flex-shrink-0 me-2" />
              <input
                type="text"
                className="form-control px-1 py-1"
                placeholder="Search destinations or regions..."
                value={search}
                onChange={(e) => setSearch(e.target.value)}
              />
              <button type="submit" className="btn btn-coral btn-sm px-3 py-2 d-inline-flex align-items-center gap-1 flex-shrink-0">
                Search <ArrowRight size={14} />
              </button>
            </form>

            {/* 5-Card Staggered Showcase */}
            <div className="et-hero-fan" role="list" aria-label="Featured Ethiopian destinations">
              {orderedFan.map(({ dest, origIdx, isCenter }) => (
                <button
                  key={dest.id}
                  type="button"
                  onClick={() => (isCenter ? navigate(`/destinations/${dest.id}`) : setActiveIdx(origIdx))}
                  className={`et-fan-card ${isCenter ? 'active' : ''}`}
                  title={isCenter ? `Open ${dest.name}` : `Preview ${dest.name}`}
                >
                  <img src={dest.imageUrl} alt={dest.name} />
                </button>
              ))}
            </div>

            {/* Bottom Caption + Slideshow Toggle */}
            {activeSpot && (
              <div className="d-flex align-items-center justify-content-center gap-3 mt-3 pt-1">
                <Link
                  to={`/destinations/${activeSpot.id}`}
                  className="text-decoration-none text-white small d-inline-flex align-items-center gap-2"
                >
                  <span className="fw-semibold">{activeSpot.name}</span>
                  <span style={{ color: 'rgba(255,255,255,0.68)' }}>· {activeRegionName} Region</span>
                  <ArrowUpRight size={14} style={{ color: 'var(--et-accent)' }} />
                </Link>
                <button
                  type="button"
                  onClick={() => setIsPlaying((p) => !p)}
                  aria-label={isPlaying ? 'Pause showcase' : 'Play showcase'}
                  className="rounded-circle border d-inline-flex align-items-center justify-content-center"
                  style={{
                    width: 28,
                    height: 28,
                    backgroundColor: 'rgba(17,17,19,0.55)',
                    borderColor: 'rgba(255,255,255,0.35)',
                    color: '#ffffff',
                  }}
                >
                  {isPlaying ? <Pause size={12} /> : <Play size={12} />}
                </button>
              </div>
            )}
          </div>
        </div>
      </section>

      {/* Featured Destinations (6-card Bento Editorial Grid) */}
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
        <div className="et-bento-grid">
          {displayedDests.map((dest, idx) => {
            const regionName = regions.find((r) => r.id === dest.regionId)?.name || dest.regionId;
            const saved = isFavorite('destinations', dest.id);
            const isWide = idx === 0 || idx === 5;
            return (
              <Link
                key={dest.id}
                to={`/destinations/${dest.id}`}
                className={`et-bento-tile ${isWide ? 'span-2' : ''}`}
              >
                <img src={dest.imageUrl} alt={dest.name} loading="lazy" />
                <div className="et-bento-scrim" />
                <button
                  type="button"
                  onClick={(e) => handleToggleDestFavorite(e, dest.id)}
                  aria-label={`Save ${dest.name}`}
                  className="position-absolute top-0 end-0 m-3 border-0 rounded-circle d-flex align-items-center justify-content-center"
                  style={{ width: 34, height: 34, backgroundColor: 'rgba(255,255,255,0.9)' }}
                >
                  <Heart size={16} fill={saved ? '#f26a4c' : 'none'} color={saved ? '#f26a4c' : '#111113'} />
                </button>
                <div className="position-absolute bottom-0 start-0 end-0 p-3 p-md-4 text-white">
                  <div
                    className="text-uppercase fw-semibold mb-1"
                    style={{ fontSize: '0.72rem', letterSpacing: '0.1em', color: '#f7bc5a' }}
                  >
                    {regionName}
                  </div>
                  <h3 className="font-display fw-bold h4 text-white mb-1">{dest.name}</h3>
                  <span
                    className="text-uppercase fw-semibold d-inline-flex align-items-center gap-1"
                    style={{ fontSize: '0.72rem', letterSpacing: '0.08em', color: 'rgba(255,255,255,0.88)' }}
                  >
                    Explore <ArrowRight size={13} />
                  </span>
                </div>
              </Link>
            );
          })}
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
