import { Link, useNavigate } from 'react-router-dom';
import { Heart, MapPin, Clock, Award, Building2, Compass } from 'lucide-react';
import { useAuth } from '../../context/AuthContext';
import { useAppData } from '../../context/AppDataContext';
import { formatMoney } from '../../services/mappers';
import { RatingStars } from '../common/CommonUI';

function useFavoriteHandler(kind, itemId) {
  const { currentUser, isFavorite, toggleFavorite } = useAuth();
  const navigate = useNavigate();
  const saved = isFavorite(kind, itemId);

  const handleToggle = (e) => {
    e.preventDefault();
    e.stopPropagation();
    if (!currentUser) {
      navigate('/login');
      return;
    }
    toggleFavorite(kind, itemId).catch(() => {});
  };

  return { saved, handleToggle };
}

export function DestinationCard({ destination }) {
  const { regions } = useAppData();
  const regionName = regions.find((r) => r.id === destination.regionId)?.name || destination.region || destination.regionId;
  const { saved, handleToggle } = useFavoriteHandler('destinations', destination.id);

  return (
    <Link to={`/destinations/${destination.id}`} className="et-card et-card-hover d-block text-decoration-none text-dark h-100">
      <div className="et-card-media">
        <img src={destination.imageUrl} alt={destination.name} loading="lazy" />
        <div className="et-media-scrim" />

        <div className="position-absolute top-0 start-0 p-3 d-flex flex-wrap gap-1">
          <span className="badge rounded-pill bg-white text-dark fw-semibold px-2.5 py-1" style={{ fontSize: '0.72rem' }}>
            {regionName}
          </span>
          {destination.isUnesco && (
            <span className="badge rounded-pill fw-semibold px-2.5 py-1 d-inline-flex align-items-center gap-1" style={{ backgroundColor: 'var(--et-gold)', color: '#111113', fontSize: '0.72rem' }}>
              <Award size={11} /> UNESCO
            </span>
          )}
        </div>

        <button
          type="button"
          onClick={handleToggle}
          aria-label="Save destination"
          className="position-absolute top-0 end-0 m-3 border-0 rounded-circle d-flex align-items-center justify-content-center"
          style={{ width: 34, height: 34, backgroundColor: 'rgba(255,255,255,0.9)' }}
        >
          <Heart size={16} fill={saved ? '#174D3A' : 'none'} color={saved ? '#174D3A' : '#111113'} />
        </button>

        {destination.entryFeeEtb !== null && (
          <span
            className="position-absolute bottom-0 end-0 m-3 badge rounded-pill px-2.5 py-1 fw-semibold"
            style={{ backgroundColor: 'rgba(17,17,19,0.78)', color: '#ffffff', fontSize: '0.72rem' }}
          >
            {destination.entryFeeEtb.toLocaleString()} ETB
          </span>
        )}
      </div>

      <div className="p-3 p-md-4">
        <h5 className="font-display fw-bold mb-1 text-truncate">{destination.name}</h5>
        <p className="text-muted small mb-3" style={{ display: '-webkit-box', WebkitLineClamp: 2, WebkitBoxOrient: 'vertical', overflow: 'hidden' }}>
          {destination.shortSummary}
        </p>
        <div className="d-flex flex-wrap gap-1">
          {destination.categories.slice(0, 2).map((cat) => (
            <span key={cat} className="badge rounded-pill fw-medium border text-muted" style={{ backgroundColor: 'var(--et-surface-subtle)', fontSize: '0.7rem' }}>
              {cat}
            </span>
          ))}
        </div>
      </div>
    </Link>
  );
}

export function ExperienceCard({ experience }) {
  const { saved, handleToggle } = useFavoriteHandler('experiences', experience.id);

  return (
    <Link to={`/experiences/${experience.id}`} className="et-card et-card-hover d-block text-decoration-none text-dark h-100">
      <div className="et-card-media">
        <img src={experience.imageUrl} alt={experience.title} loading="lazy" />
        <div className="et-media-scrim" />
        <span
          className="position-absolute top-0 start-0 m-3 badge rounded-pill px-2.5 py-1 fw-semibold"
          style={{ backgroundColor: 'var(--et-accent)', color: '#ffffff', fontSize: '0.72rem' }}
        >
          {experience.category}
        </span>
        <button
          type="button"
          onClick={handleToggle}
          aria-label="Save experience"
          className="position-absolute top-0 end-0 m-3 border-0 rounded-circle d-flex align-items-center justify-content-center"
          style={{ width: 34, height: 34, backgroundColor: 'rgba(255,255,255,0.9)' }}
        >
          <Heart size={16} fill={saved ? '#174D3A' : 'none'} color={saved ? '#174D3A' : '#111113'} />
        </button>
      </div>
      <div className="p-3 p-md-4">
        <div className="d-flex align-items-center gap-2 text-muted small mb-1">
          <MapPin size={13} style={{ color: 'var(--et-accent)' }} />
          <span className="text-truncate">{experience.locationLabel}</span>
        </div>
        <h5 className="font-display fw-bold mb-2">{experience.title}</h5>
        <p className="text-muted small mb-2" style={{ display: '-webkit-box', WebkitLineClamp: 2, WebkitBoxOrient: 'vertical', overflow: 'hidden' }}>
          {experience.summary}
        </p>
        <div className="d-flex align-items-center gap-1 small text-muted">
          <Clock size={13} />
          <span>{experience.duration}</span>
        </div>
      </div>
    </Link>
  );
}

export function TourCard({ tour }) {
  const { currentUser } = useAuth();
  const { saved, handleToggle } = useFavoriteHandler('tours', tour.id);
  const currency = currentUser?.preferredCurrency || 'ETB';

  return (
    <Link to={`/tours/${tour.id}`} className="et-card et-card-hover d-block text-decoration-none text-dark h-100">
      <div className="et-card-media">
        <img src={tour.imageUrl} alt={tour.title} loading="lazy" />
        <div className="et-media-scrim" />
        <span className="position-absolute top-0 start-0 m-3 badge rounded-pill bg-white text-dark fw-semibold px-2.5 py-1" style={{ fontSize: '0.72rem' }}>
          {tour.durationLabel}
        </span>
        <button
          type="button"
          onClick={handleToggle}
          aria-label="Save tour"
          className="position-absolute top-0 end-0 m-3 border-0 rounded-circle d-flex align-items-center justify-content-center"
          style={{ width: 34, height: 34, backgroundColor: 'rgba(255,255,255,0.9)' }}
        >
          <Heart size={16} fill={saved ? '#174D3A' : 'none'} color={saved ? '#174D3A' : '#111113'} />
        </button>
        <span
          className="position-absolute bottom-0 end-0 m-3 badge rounded-pill px-3 py-1 fw-semibold"
          style={{ backgroundColor: 'var(--et-accent)', color: '#ffffff', fontSize: '0.78rem' }}
        >
          {formatMoney(tour.pricePerPersonEtb, currency)}
        </span>
      </div>
      <div className="p-3 p-md-4">
        <h5 className="font-display fw-bold mb-1">{tour.title}</h5>
        <p className="text-muted small mb-3" style={{ display: '-webkit-box', WebkitLineClamp: 2, WebkitBoxOrient: 'vertical', overflow: 'hidden' }}>
          {tour.summary}
        </p>
        <div className="d-flex align-items-center justify-content-between small text-muted border-top pt-2">
          <span className="d-inline-flex align-items-center gap-1">
            <Compass size={13} style={{ color: 'var(--et-accent)' }} />
            {tour.destinationIds.length} stops
          </span>
          <span>{tour.difficulty}</span>
        </div>
      </div>
    </Link>
  );
}

export function HotelCard({ hotel }) {
  const { currentUser } = useAuth();
  const { destinations } = useAppData();
  const primaryDest = destinations.find((d) => d.id === hotel.destinationIds[0])?.name || hotel.region || hotel.regionId;
  const { saved, handleToggle } = useFavoriteHandler('hotels', hotel.id);
  const currency = currentUser?.preferredCurrency || 'ETB';

  return (
    <Link to={`/hotels/${hotel.id}`} className="et-card et-card-hover d-block text-decoration-none text-dark h-100">
      <div className="et-card-media">
        <img src={hotel.imageUrl} alt={hotel.name} loading="lazy" />
        <div className="et-media-scrim" />
        <span className="position-absolute top-0 start-0 m-3 badge rounded-pill bg-white text-dark fw-semibold px-2.5 py-1 d-inline-flex align-items-center gap-1" style={{ fontSize: '0.72rem' }}>
          <Building2 size={11} /> Near {primaryDest}
        </span>
        <button
          type="button"
          onClick={handleToggle}
          aria-label="Save hotel"
          className="position-absolute top-0 end-0 m-3 border-0 rounded-circle d-flex align-items-center justify-content-center"
          style={{ width: 34, height: 34, backgroundColor: 'rgba(255,255,255,0.9)' }}
        >
          <Heart size={16} fill={saved ? '#174D3A' : 'none'} color={saved ? '#174D3A' : '#111113'} />
        </button>
        <span
          className="position-absolute bottom-0 end-0 m-3 badge rounded-pill px-2.5 py-1 fw-semibold"
          style={{ backgroundColor: 'rgba(17,17,19,0.78)', color: '#ffffff', fontSize: '0.72rem' }}
        >
          {currency === 'USD' ? `${formatMoney(hotel.minPriceEtb, 'USD')}/n` : hotel.priceRangeDisplay}
        </span>
      </div>
      <div className="p-3 p-md-4">
        <div className="d-flex justify-content-between align-items-start gap-2 mb-1">
          <h5 className="font-display fw-bold mb-0 text-truncate">{hotel.name}</h5>
          <RatingStars rating={hotel.rating} />
        </div>
        <p className="text-muted small mb-2 text-truncate">{hotel.amenities.slice(0, 3).join(' · ')}</p>
        <div className="small fw-semibold" style={{ color: 'var(--et-accent)' }}>
          {hotel.rooms.length} room options
        </div>
      </div>
    </Link>
  );
}
