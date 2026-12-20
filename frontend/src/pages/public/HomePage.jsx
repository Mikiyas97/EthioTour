import { useState, useEffect, useMemo } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { ArrowRight, ArrowUpRight, MapPin, Compass, ShieldCheck, Search, Pause, Play, Heart } from 'lucide-react';
import { useAppData } from '../../context/AppDataContext';
import { useAuth } from '../../context/AuthContext';
import { ExperienceCard, TourCard, HotelCard } from '../../components/cards/EntityCards';

const HERO_SPOTLIGHT_SLUGS = [
  'lalibela-rock-hewn-churches',
  'blue-nile-falls-tis-abay',
  'gondar-fasil-ghebbi',
  'bale-mountains-national-park',
  'lake-tana-monasteries',
  'simien-mountains-national-park',
  'erta-ale-volcano',
  'harar-jugol-walled-city',
  'danakil-depression-dallol',
];

function getArcDiff(idx, centerIdx, total) {
  let diff = (idx - centerIdx + total) % total;
  if (diff > Math.floor(total / 2)) diff -= total;
  return Math.max(-4, Math.min(4, diff));
}

export default function HomePage() {
  const { destinations, experiences, tours, hotels, regions, siteContent } = useAppData();
  const { currentUser, isFavorite, toggleFavorite } = useAuth();
  const [search, setSearch] = useState('');
  const [reel, setReel] = useState({ activeIdx: 0, prevIdx: null });
  const [isPlaying, setIsPlaying] = useState(true);
  const navigate = useNavigate();

  const publishedDests = useMemo(() => destinations.filter((d) => d.isPublished), [destinations]);

  const spotlightDests = useMemo(() => {
    const picked = HERO_SPOTLIGHT_SLUGS
      .map((slug) => publishedDests.find((d) => d.slug === slug))
      .filter(Boolean);
    if (picked.length >= 5) return picked;
    const featured = publishedDests.filter((d) => d.isFeatured);
    return (featured.length >= 5 ? featured : publishedDests).slice(0, 9);
  }, [publishedDests]);

  const stepTo = (nextIndex) => {
    setReel((current) => {
      if (nextIndex === current.activeIdx) return current;
      return { activeIdx: nextIndex, prevIdx: current.activeIdx };
    });
  };

  useEffect(() => {
    if (!isPlaying || spotlightDests.length <= 1) return undefined;
    const timer = setInterval(() => {
      setReel((current) => ({
        activeIdx: (current.activeIdx + 1) % spotlightDests.length,
        prevIdx: current.activeIdx,
      }));
    }, 4200);
    return () => clearInterval(timer);
  }, [isPlaying, spotlightDests.length]);

  const { activeIdx, prevIdx } = reel;

  const activeSpot = spotlightDests[activeIdx] || spotlightDests[0];
  const activeRegionName = regions.find((r) => r.id === activeSpot?.regionId)?.name || activeSpot?.region || 'Ethiopia';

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

  const featuredExps = useMemo(() => {
    const picked = siteContent.featuredExperienceIds
      .map((id) => experiences.find((e) => e.id === id && e.isPublished))
      .filter(Boolean);
    if (picked.length > 0) return picked.slice(0, 3);
    return experiences.filter((e) => e.isPublished).slice(0, 3);
  }, [siteContent.featuredExperienceIds, experiences]);

  const featuredTours = useMemo(() => {
    const picked = siteContent.featuredTourIds
      .map((id) => tours.find((t) => t.id === id && t.isPublished))
      .filter(Boolean);
    if (picked.length > 0) return picked.slice(0, 3);
    return tours.filter((t) => t.isPublished).slice(0, 3);
  }, [siteContent.featuredTourIds, tours]);

  const featuredHotels = useMemo(() => {
    const picked = siteContent.featuredHotelIds
      .map((id) => hotels.find((h) => h.id === id && h.isPublished))
      .filter(Boolean);
    if (picked.length > 0) return picked.slice(0, 4);
    return hotels.filter((h) => h.isPublished).slice(0, 4);
  }, [siteContent.featuredHotelIds, hotels]);

  const handleHeroSearch = (e) => {
    e.preventDefault();
    navigate(search.trim() ? `/destinations?q=${encodeURIComponent(search.trim())}` : '/destinations');
  };

  const handleToggleDestFavorite = (e, destId) => {
    e.preventDefault();
    e.stopPropagation();
    if (!currentUser) {
      navigate('/login');
      return;
    }
    toggleFavorite('destinations', destId);
  };

  return (
    <div className="bg-white">
      {/* Full-Screen Editorial Hero with Crossfading Ken Burns Reel & 3D Rotating Arc */}
      <section className="et-home-hero" aria-label="Featured Ethiopia showcase">
        <div className={`et-hero-reel ${isPlaying ? '' : 'is-paused'}`} aria-hidden="true">
          {spotlightDests.map((slide, idx) => {
            const isActive = idx === activeIdx;
            const isLeaving = idx === prevIdx && prevIdx !== activeIdx;
            const motionClass = `motion-${idx % 4}`;
            return (
              <div
                key={slide.id}
                className={`et-hero-slide ${motionClass} ${isActive ? 'is-active' : ''} ${isLeaving ? 'is-leaving' : ''}`}
              >
                <img src={slide.imageUrl} alt={slide.name} className="et-hero-slide-img" />
              </div>
            );
          })}
        </div>

        <div className="et-home-hero-scrim" aria-hidden="true" />

        <div className="container et-hero-foreground d-flex flex-column align-items-center my-auto pt-4">
          <span className="et-hero-eyebrow mb-3">Land of Origins</span>

          <h1 className="font-display fw-bold text-white display-3 mb-4" style={{ maxWidth: 760 }}>
            {siteContent.heroTitle || 'Discover Ethiopia.'}
          </h1>

          <form onSubmit={handleHeroSearch} className="et-hero-search">
            <Search size={18} className="text-muted flex-shrink-0 me-2" />
            <input
              type="text"
              className="form-control px-1 py-1"
              placeholder="Search destinations or regions..."
              value={search}
              onChange={(e) => setSearch(e.target.value)}
            />
            <button type="submit" className="btn btn-forest btn-sm px-3 py-2 d-inline-flex align-items-center gap-1 flex-shrink-0">
              Search <ArrowRight size={14} />
            </button>
          </form>
        </div>

        {/* Bottom 3D Perspective Rotating Arc + Active Caption */}
        <div className="container et-hero-foreground d-flex flex-column align-items-center w-100 mt-auto">
          <div
            className="et-hero-arc"
            role="group"
            aria-label="Rotating Ethiopia landmarks"
            onMouseEnter={() => setIsPlaying(false)}
            onMouseLeave={() => setIsPlaying(true)}
          >
            {spotlightDests.map((dest, idx) => {
              const total = spotlightDests.length;
              const clampedDiff = getArcDiff(idx, activeIdx, total);
              const prevDiff = prevIdx === null ? clampedDiff : getArcDiff(idx, prevIdx, total);
              const wrapped = Math.abs(clampedDiff - prevDiff) > 2;

              return (
                <button
                  key={dest.id}
                  type="button"
                  onClick={() => (clampedDiff === 0 ? navigate(`/destinations/${dest.id}`) : stepTo(idx))}
                  className={`et-hero-arc-card is-pos-${clampedDiff} ${wrapped ? 'no-transition' : ''}`}
                  aria-current={clampedDiff === 0 ? 'true' : 'false'}
                  tabIndex={Math.abs(clampedDiff) <= 2 ? 0 : -1}
                  title={clampedDiff === 0 ? `Open ${dest.name}` : `Show ${dest.name}`}
                >
                  <img src={dest.imageUrl} alt={dest.name} />
                </button>
              );
            })}
          </div>

          {activeSpot && (
            <div className="d-flex align-items-center justify-content-center gap-3 mt-2">
              <Link
                to={`/destinations/${activeSpot.id}`}
                className="text-decoration-none text-white small d-inline-flex align-items-center gap-2"
              >
                <span className="fw-semibold fs-6">{activeSpot.name}</span>
                <span style={{ color: 'rgba(255,255,255,0.72)' }}>· {activeRegionName} Region</span>
                <ArrowUpRight size={15} style={{ color: 'var(--et-accent)' }} />
              </Link>
              <button
                type="button"
                onClick={() => setIsPlaying((p) => !p)}
                aria-label={isPlaying ? 'Pause showcase' : 'Play showcase'}
                className="rounded-circle border d-inline-flex align-items-center justify-content-center"
                style={{
                  width: 32,
                  height: 32,
                  backgroundColor: 'rgba(17,17,19,0.58)',
                  borderColor: 'rgba(255,255,255,0.35)',
                  color: '#ffffff',
                }}
              >
                {isPlaying ? <Pause size={13} /> : <Play size={13} />}
              </button>
            </div>
          )}
        </div>
      </section>

      {/* Featured Destinations (6-card Bento Editorial Grid) */}
      <section className="container py-5">
        <div className="d-flex justify-content-between align-items-end mb-4">
          <div>
            <h2 className="font-display fw-bold h3 mb-1">Featured Destinations</h2>
            <p className="text-muted small mb-0">Iconic landmarks, highlands, and sacred sites from across Ethiopia.</p>
          </div>
          <Link to="/destinations" className="text-decoration-none fw-semibold small d-inline-flex align-items-center gap-1" style={{ color: 'var(--et-accent)' }}>
            All {publishedDests.length} places <ArrowRight size={15} />
          </Link>
        </div>
        <div className="et-bento-grid">
          {displayedDests.map((dest, idx) => {
            const regionName = regions.find((r) => r.id === dest.regionId)?.name || dest.region;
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
                  <Heart size={16} fill={saved ? '#174D3A' : 'none'} color={saved ? '#174D3A' : '#111113'} />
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
          <div
            className="p-4 p-md-5 d-flex flex-column flex-md-row align-items-md-center justify-content-between gap-4 rounded-4"
            style={{ backgroundColor: 'var(--et-accent)', color: '#ffffff', boxShadow: '0 14px 32px rgba(23, 77, 58, 0.18)' }}
          >
            <div style={{ maxWidth: 620 }}>
              <div className="d-flex align-items-center gap-2 small fw-semibold mb-2" style={{ color: '#f7bc5a' }}>
                <Compass size={16} /> Practical Planning
              </div>
              <h3 className="font-display fw-bold h4 text-white mb-2">{siteContent.promoBanner.title}</h3>
              <p className="small mb-0" style={{ color: 'rgba(255, 255, 255, 0.85)' }}>
                {siteContent.promoBanner.subtitle}
              </p>
            </div>
            <div className="d-flex flex-wrap gap-2 flex-shrink-0">
              <button
                type="button"
                onClick={() => window.dispatchEvent(new CustomEvent('ethiotour:open-guide-chat'))}
                className="btn px-4 py-2.5 d-inline-flex align-items-center gap-2 fw-semibold"
                style={{ borderRadius: 12, border: '1px solid rgba(255, 255, 255, 0.35)', color: '#ffffff', backgroundColor: 'rgba(255, 255, 255, 0.08)' }}
              >
                <ShieldCheck size={16} /> Ask Selam AI
              </button>
              <Link
                to={siteContent.promoBanner.targetUrl || '/tours'}
                className="btn px-4 py-2.5 d-inline-flex align-items-center gap-2 fw-semibold"
                style={{ borderRadius: 12, backgroundColor: '#ffffff', color: 'var(--et-accent)' }}
              >
                <MapPin size={16} /> Browse Circuits
              </Link>
            </div>
          </div>
        </section>
      )}
    </div>
  );
}
