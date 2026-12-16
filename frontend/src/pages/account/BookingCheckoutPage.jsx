import { useState } from 'react';
import { useParams, Link } from 'react-router-dom';
import { ChevronLeft } from 'lucide-react';
import { useAppData } from '../../context/AppDataContext';
import { TourBookingWidget, HotelBookingWidget } from '../../components/booking/BookingWidgets';
import { EmptyState } from '../../components/common/CommonUI';

export default function BookingCheckoutPage({ mode }) {
  const { id } = useParams();
  const { tours, hotels } = useAppData();
  const [selectedRoomId, setSelectedRoomId] = useState(null);

  if (mode === 'tour') {
    const tour = tours.find((t) => t.id === id || t.slug === id);
    if (!tour) return <div className="container py-5"><EmptyState title="Tour not found" /></div>;
    return (
      <div className="container py-4 py-md-5" style={{ maxWidth: 680 }}>
        <Link to={`/tours/${tour.id}`} className="btn btn-outline-ink btn-sm mb-3 d-inline-flex align-items-center gap-1">
          <ChevronLeft size={16} /> Back to {tour.title}
        </Link>
        <h1 className="font-display fw-bold h3 mb-3">Book Tour: {tour.title}</h1>
        <TourBookingWidget tour={tour} />
      </div>
    );
  }

  const hotel = hotels.find((h) => h.id === id || h.slug === id);
  if (!hotel) return <div className="container py-5"><EmptyState title="Hotel not found" /></div>;
  return (
    <div className="container py-4 py-md-5" style={{ maxWidth: 680 }}>
      <Link to={`/hotels/${hotel.id}`} className="btn btn-outline-ink btn-sm mb-3 d-inline-flex align-items-center gap-1">
        <ChevronLeft size={16} /> Back to {hotel.name}
      </Link>
      <h1 className="font-display fw-bold h3 mb-3">Book Stay: {hotel.name}</h1>
      <HotelBookingWidget hotel={hotel} selectedRoomId={selectedRoomId || hotel.rooms[0]?.id} onSelectRoom={setSelectedRoomId} />
    </div>
  );
}
