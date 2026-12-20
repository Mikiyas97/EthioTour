import { useState, useEffect } from 'react';
import { useParams, Link, useNavigate } from 'react-router-dom';
import { ChevronLeft, MapPin, Check, Heart, CalendarPlus } from 'lucide-react';
import { useAppData } from '../../context/AppDataContext';
import { useAuth } from '../../context/AuthContext';
import { HotelBookingWidget } from '../../components/booking/BookingWidgets';
import { AddToTripModal, EmptyState, RatingStars } from '../../components/common/CommonUI';
import ReviewsSection from '../../components/common/ReviewsSection';

export default function HotelDetailPage() {
  const { id } = useParams();
  const navigate = useNavigate();
  const { hotels, destinations, fetchHotelDetail } = useAppData();
  const { currentUser, isFavorite, toggleFavorite } = useAuth();
  const [selectedRoomId, setSelectedRoomId] = useState(null);
  const [tripOpen, setTripOpen] = useState(false);
  const [loading, setLoading] = useState(false);

  const hotel = hotels.find((h) => h.id === id || h.slug === id);

  useEffect(() => {
    if (hotel) return;
    setLoading(true);
    fetchHotelDetail(id).catch(() => {}).finally(() => setLoading(false));
  }, [id, hotel, fetchHotelDetail]);

  if (!hotel && loading) {
    return (
      <div className="container py-5 text-center">
        <div className="spinner-border text-success" role="status" aria-label="Loading hotel" />
      </div>
    );
  }

  if (!hotel) {
    return (
      <div className="container py-5">
        <EmptyState title="Accommodation not found" action={<Link to="/hotels" className="btn btn-forest btn-sm px-4">All Hotels</Link>} />
      </div>
    );
  }

  const nearbyDests = hotel.destinationIds
    .map((dId) => destinations.find((d) => d.id === dId))
    .filter(Boolean);
  const activeRoomId = selectedRoomId || hotel.rooms[0]?.id;
  const saved = isFavorite('hotels', hotel.id);

  const handleSave = () => {
    if (!currentUser) {
      navigate('/login');
      return;
    }
    toggleFavorite('hotels', hotel.id);
  };

  return (
    <div className="container py-4 py-md-5 bg-white">
      <Link to="/hotels" className="btn btn-outline-ink btn-sm mb-3 d-inline-flex align-items-center gap-1">
        <ChevronLeft size={16} /> All Hotels
      </Link>

      <div className="row g-4">
        <div className="col-lg-8">
          {/* Gallery */}
          <div className="row g-2 mb-4">
            <div className="col-12 col-md-8">
              <div className="et-card overflow-hidden" style={{ height: 300 }}>
                <img src={hotel.gallery[0] || hotel.imageUrl} alt={hotel.name} className="w-100 h-100 object-fit-cover" />
              </div>
            </div>
            <div className="col-12 col-md-4">
              <div className="et-card overflow-hidden" style={{ height: 300 }}>
                <img src={hotel.gallery[1] || hotel.imageUrl} alt={hotel.name} className="w-100 h-100 object-fit-cover" />
              </div>
            </div>
          </div>

          <div className="et-card p-4 mb-4">
            <div className="d-flex flex-wrap justify-content-between align-items-start gap-3 mb-3">
              <div>
                <div className="d-flex align-items-center gap-2 mb-1">
                  <RatingStars rating={hotel.rating} />
                  <span className="text-muted small">· Listed price range: {hotel.priceRangeDisplay}</span>
                </div>
                <h1 className="font-display fw-bold h2 mb-1">{hotel.name}</h1>
                <div className="d-flex flex-wrap gap-2 mt-2">
                  {nearbyDests.map((d) => (
                    <Link key={d.id} to={`/destinations/${d.id}`} className="badge rounded-pill bg-light text-dark border text-decoration-none px-2.5 py-1.5">
                      <MapPin size={12} className="me-1" style={{ color: 'var(--et-accent)' }} /> Near {d.name}
                    </Link>
                  ))}
                </div>
              </div>
              <div className="d-flex gap-2">
                <button type="button" onClick={() => setTripOpen(true)} className="btn btn-outline-ink btn-sm px-3 d-inline-flex align-items-center gap-1">
                  <CalendarPlus size={15} /> Trip
                </button>
                <button type="button" onClick={handleSave} className="btn btn-outline-ink btn-sm px-3">
                  <Heart size={15} fill={saved ? '#174D3A' : 'none'} color={saved ? '#174D3A' : '#111113'} />
                </button>
              </div>
            </div>
            <p className="text-muted mb-0">{hotel.description}</p>
          </div>

          {hotel.amenities.length > 0 && (
            <div className="et-card p-4 mb-4">
              <h4 className="font-display fw-bold h5 mb-3">Amenities</h4>
              <div className="row g-2 small">
                {hotel.amenities.map((a) => (
                  <div key={a} className="col-6 col-md-4 d-flex align-items-center gap-2">
                    <Check size={15} className="text-success" />
                    <span>{a}</span>
                  </div>
                ))}
              </div>
            </div>
          )}

          {hotel.rooms.length > 0 && (
            <div className="et-card p-4">
              <h4 className="font-display fw-bold h5 mb-3">Room Options</h4>
              <div className="d-flex flex-column gap-3">
                {hotel.rooms.map((room) => {
                  const selected = room.id === activeRoomId;
                  return (
                    <div
                      key={room.id}
                      className="p-3 rounded-3 border d-flex flex-column flex-sm-row justify-content-between align-items-sm-center gap-3"
                      style={{ borderColor: selected ? 'var(--et-accent)' : 'var(--et-border)', backgroundColor: selected ? 'var(--et-accent-soft)' : '#ffffff' }}
                    >
                      <div>
                        <h6 className="font-display fw-bold mb-1">{room.name}</h6>
                        <span className="small text-muted">Up to {room.capacity} guests · {room.availableCount} rooms</span>
                      </div>
                      <div className="d-flex align-items-center gap-3">
                        <span className="font-display fw-bold" style={{ color: 'var(--et-accent)' }}>
                          {room.pricePerNightEtb.toLocaleString()} ETB/night
                        </span>
                        <button
                          type="button"
                          onClick={() => setSelectedRoomId(room.id)}
                          className={`btn btn-sm ${selected ? 'btn-forest' : 'btn-outline-ink'}`}
                        >
                          {selected ? 'Selected' : 'Select'}
                        </button>
                      </div>
                    </div>
                  );
                })}
              </div>
            </div>
          )}

          <ReviewsSection contentType="ACCOMMODATION" contentId={hotel.id} title="Guest Reviews" />
        </div>

        <div className="col-lg-4">
          <div className="sticky-top" style={{ top: 88 }}>
            <HotelBookingWidget hotel={hotel} selectedRoomId={activeRoomId} onSelectRoom={setSelectedRoomId} />
          </div>
        </div>
      </div>

      <AddToTripModal isOpen={tripOpen} onClose={() => setTripOpen(false)} kind="hotel" itemId={hotel.id} itemTitle={hotel.name} />
    </div>
  );
}
