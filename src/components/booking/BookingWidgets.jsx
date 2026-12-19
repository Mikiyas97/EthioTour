import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { CheckCircle2, Calendar, Users } from 'lucide-react';
import { useAuth } from '../../context/AuthContext';
import { useAppData } from '../../context/AppDataContext';
import { DemoNoticeBanner } from '../common/CommonUI';

export function TourBookingWidget({ tour }) {
  const { currentUser } = useAuth();
  const { createBooking } = useAppData();
  const navigate = useNavigate();

  const [travelDate, setTravelDate] = useState('2027-02-15');
  const [travelers, setTravelers] = useState(2);
  const [contactName, setContactName] = useState(currentUser?.name || '');
  const [contactEmail, setContactEmail] = useState(currentUser?.email || '');
  const [contactPhone, setContactPhone] = useState(currentUser?.phone || '');
  const [notes, setNotes] = useState('');
  const [step, setStep] = useState('form'); // form | review | confirmed
  const [createdBooking, setCreatedBooking] = useState(null);

  const total = tour.pricePerPersonEtb * travelers;

  const handleReview = (e) => {
    e.preventDefault();
    if (!currentUser) {
      navigate(`/login?redirect=/tours/${tour.id}`);
      return;
    }
    setStep('review');
  };

  const handleConfirm = () => {
    const booking = createBooking({
      type: 'tour',
      userId: currentUser.id,
      itemId: tour.id,
      itemTitle: tour.title,
      totalPriceEtb: total,
      contactInfo: {
        name: contactName || currentUser.name,
        email: contactEmail || currentUser.email,
        phone: contactPhone || currentUser.phone || 'Not provided',
      },
      tourDetails: { travelDate, travelers, notes },
    });
    setCreatedBooking(booking);
    setStep('confirmed');
  };

  if (step === 'confirmed' && createdBooking) {
    return (
      <div className="et-card p-4">
        <div className="text-center mb-3">
          <CheckCircle2 size={42} className="text-success mx-auto mb-2" />
          <h5 className="font-display fw-bold mb-1">Booking Request Submitted</h5>
          <div className="badge rounded-pill bg-light text-dark border px-3 py-1">
            Ref: {createdBooking.referenceCode}
          </div>
        </div>
        <p className="small text-muted text-center mb-3">
          Your simulated tour booking is currently <strong>Pending</strong> review in the Admin Dashboard.
        </p>
        <div className="d-flex flex-column gap-2">
          <button type="button" onClick={() => navigate('/account/bookings')} className="btn btn-coral w-100">
            View My Bookings
          </button>
          <button type="button" onClick={() => setStep('form')} className="btn btn-outline-ink btn-sm w-100">
            Book Another Date
          </button>
        </div>
      </div>
    );
  }

  return (
    <div className="et-card p-4">
      <div className="d-flex justify-content-between align-items-baseline mb-3">
        <div>
          <span className="font-display fw-bold fs-4" style={{ color: 'var(--et-accent)' }}>
            {tour.pricePerPersonEtb.toLocaleString()} ETB
          </span>
          <span className="small text-muted"> / person</span>
        </div>
        <span className="badge bg-light text-dark border">{tour.durationLabel}</span>
      </div>

      <DemoNoticeBanner compact />

      {step === 'form' ? (
        <form onSubmit={handleReview} className="mt-3 d-flex flex-column gap-3">
          <div>
            <label className="form-label small fw-semibold d-flex align-items-center gap-1">
              <Calendar size={14} /> Preferred Travel Date
            </label>
            <input
              type="date"
              className="form-control"
              value={travelDate}
              min="2026-12-20"
              onChange={(e) => setTravelDate(e.target.value)}
              required
            />
          </div>
          <div>
            <label className="form-label small fw-semibold d-flex align-items-center gap-1">
              <Users size={14} /> Travelers
            </label>
            <input
              type="number"
              className="form-control"
              min={1}
              max={15}
              value={travelers}
              onChange={(e) => setTravelers(Math.max(1, Number(e.target.value)))}
              required
            />
          </div>

          {currentUser && (
            <>
              <div>
                <label className="form-label small fw-semibold">Contact Name</label>
                <input type="text" className="form-control form-control-sm" value={contactName} onChange={(e) => setContactName(e.target.value)} required />
              </div>
              <div>
                <label className="form-label small fw-semibold">Phone</label>
                <input type="text" className="form-control form-control-sm" value={contactPhone} onChange={(e) => setContactPhone(e.target.value)} placeholder="+251 9..." />
              </div>
            </>
          )}

          <div>
            <label className="form-label small fw-semibold">Notes (Optional)</label>
            <textarea className="form-control form-control-sm" rows={2} value={notes} onChange={(e) => setNotes(e.target.value)} placeholder="Dietary or language preferences..." />
          </div>

          <div className="border-top pt-3 d-flex justify-content-between align-items-center">
            <span className="small text-muted">Estimated Total ({travelers}x)</span>
            <span className="font-display fw-bold fs-5">{total.toLocaleString()} ETB</span>
          </div>

          <button type="submit" className="btn btn-coral w-100 py-2.5">
            {currentUser ? 'Review Booking' : 'Sign In to Book Tour'}
          </button>
        </form>
      ) : (
        <div className="mt-3 d-flex flex-column gap-2 small">
          <h6 className="font-display fw-bold mb-1">Review Booking Details</h6>
          <div className="d-flex justify-content-between"><span className="text-muted">Package</span><strong>{tour.title}</strong></div>
          <div className="d-flex justify-content-between"><span className="text-muted">Date</span><span>{travelDate}</span></div>
          <div className="d-flex justify-content-between"><span className="text-muted">Travelers</span><span>{travelers}</span></div>
          <div className="d-flex justify-content-between"><span className="text-muted">Contact</span><span>{contactName || currentUser.name}</span></div>
          <div className="border-top pt-2 mt-1 d-flex justify-content-between fs-6">
            <strong>Simulated Total</strong>
            <strong style={{ color: 'var(--et-accent)' }}>{total.toLocaleString()} ETB</strong>
          </div>
          <div className="d-flex gap-2 mt-2">
            <button type="button" onClick={() => setStep('form')} className="btn btn-outline-ink btn-sm flex-grow-1">Edit</button>
            <button type="button" onClick={handleConfirm} className="btn btn-coral btn-sm flex-grow-1">Confirm Request</button>
          </div>
        </div>
      )}
    </div>
  );
}

export function HotelBookingWidget({ hotel, selectedRoomId, onSelectRoom }) {
  const { currentUser } = useAuth();
  const { createBooking } = useAppData();
  const navigate = useNavigate();

  const activeRoom = hotel.rooms.find((r) => r.id === selectedRoomId) || hotel.rooms[0];
  const [checkIn, setCheckIn] = useState('2027-02-10');
  const [checkOut, setCheckOut] = useState('2027-02-13');
  const [guests, setGuests] = useState(2);
  const [guestName, setGuestName] = useState(currentUser?.name || '');
  const [guestPhone, setGuestPhone] = useState(currentUser?.phone || '');
  const [step, setStep] = useState('form');
  const [createdBooking, setCreatedBooking] = useState(null);

  const nights = Math.max(
    1,
    Math.round((new Date(checkOut) - new Date(checkIn)) / (1000 * 60 * 60 * 24)) || 1
  );
  const dateValid = new Date(checkOut) > new Date(checkIn);
  const total = (activeRoom?.pricePerNightEtb || 0) * nights;

  const handleReview = (e) => {
    e.preventDefault();
    if (!dateValid) return;
    if (!currentUser) {
      navigate(`/login?redirect=/hotels/${hotel.id}`);
      return;
    }
    setStep('review');
  };

  const handleConfirm = () => {
    const booking = createBooking({
      type: 'hotel',
      userId: currentUser.id,
      itemId: hotel.id,
      itemTitle: hotel.name,
      totalPriceEtb: total,
      contactInfo: {
        name: guestName || currentUser.name,
        email: currentUser.email,
        phone: guestPhone || currentUser.phone || 'Not provided',
      },
      hotelDetails: {
        checkIn,
        checkOut,
        nights,
        guests,
        roomId: activeRoom.id,
        roomName: activeRoom.name,
      },
    });
    setCreatedBooking(booking);
    setStep('confirmed');
  };

  if (step === 'confirmed' && createdBooking) {
    return (
      <div className="et-card p-4">
        <div className="text-center mb-3">
          <CheckCircle2 size={42} className="text-success mx-auto mb-2" />
          <h5 className="font-display fw-bold mb-1">Stay Request Submitted</h5>
          <div className="badge rounded-pill bg-light text-dark border px-3 py-1">
            Ref: {createdBooking.referenceCode}
          </div>
        </div>
        <p className="small text-muted text-center mb-3">
          Simulated booking for <strong>{activeRoom.name}</strong> ({nights} nights) is <strong>Pending</strong>.
        </p>
        <div className="d-flex flex-column gap-2">
          <button type="button" onClick={() => navigate('/account/bookings')} className="btn btn-coral w-100">
            View My Bookings
          </button>
          <button type="button" onClick={() => setStep('form')} className="btn btn-outline-ink btn-sm w-100">
            Make Another Request
          </button>
        </div>
      </div>
    );
  }

  return (
    <div className="et-card p-4">
      <div className="mb-3">
        <span className="font-display fw-bold fs-4" style={{ color: 'var(--et-accent)' }}>
          {activeRoom?.pricePerNightEtb.toLocaleString()} ETB
        </span>
        <span className="small text-muted"> / night (sample rate)</span>
      </div>

      <DemoNoticeBanner compact />

      {step === 'form' ? (
        <form onSubmit={handleReview} className="mt-3 d-flex flex-column gap-3">
          <div>
            <label className="form-label small fw-semibold">Room Type</label>
            <select
              className="form-select form-select-sm"
              value={activeRoom?.id}
              onChange={(e) => onSelectRoom(e.target.value)}
            >
              {hotel.rooms.map((room) => (
                <option key={room.id} value={room.id}>
                  {room.name} — {room.pricePerNightEtb.toLocaleString()} ETB/night
                </option>
              ))}
            </select>
          </div>
          <div className="row g-2">
            <div className="col-6">
              <label className="form-label small fw-semibold">Check-in</label>
              <input type="date" className="form-control form-control-sm" value={checkIn} onChange={(e) => setCheckIn(e.target.value)} required />
            </div>
            <div className="col-6">
              <label className="form-label small fw-semibold">Check-out</label>
              <input type="date" className="form-control form-control-sm" value={checkOut} onChange={(e) => setCheckOut(e.target.value)} required />
            </div>
          </div>
          {!dateValid && <div className="text-danger small">Check-out date must be after check-in.</div>}

          <div>
            <label className="form-label small fw-semibold">Guests</label>
            <input type="number" className="form-control form-control-sm" min={1} max={8} value={guests} onChange={(e) => setGuests(Math.max(1, Number(e.target.value)))} required />
          </div>

          {currentUser && (
            <div>
              <label className="form-label small fw-semibold">Primary Guest Name</label>
              <input type="text" className="form-control form-control-sm" value={guestName} onChange={(e) => setGuestName(e.target.value)} required />
            </div>
          )}

          <div className="border-top pt-3 d-flex justify-content-between align-items-center">
            <span className="small text-muted">Total ({nights} night{nights > 1 ? 's' : ''})</span>
            <span className="font-display fw-bold fs-5">{total.toLocaleString()} ETB</span>
          </div>

          <button type="submit" disabled={!dateValid} className="btn btn-coral w-100 py-2.5">
            {currentUser ? 'Review Stay' : 'Sign In to Book Stay'}
          </button>
        </form>
      ) : (
        <div className="mt-3 d-flex flex-column gap-2 small">
          <h6 className="font-display fw-bold mb-1">Review Stay Summary</h6>
          <div className="d-flex justify-content-between"><span className="text-muted">Property</span><strong>{hotel.name}</strong></div>
          <div className="d-flex justify-content-between"><span className="text-muted">Room</span><span>{activeRoom.name}</span></div>
          <div className="d-flex justify-content-between"><span className="text-muted">Dates</span><span>{checkIn} → {checkOut} ({nights}n)</span></div>
          <div className="d-flex justify-content-between"><span className="text-muted">Guests</span><span>{guests}</span></div>
          <div className="border-top pt-2 mt-1 d-flex justify-content-between fs-6">
            <strong>Simulated Total</strong>
            <strong style={{ color: 'var(--et-accent)' }}>{total.toLocaleString()} ETB</strong>
          </div>
          <div className="d-flex gap-2 mt-2">
            <button type="button" onClick={() => setStep('form')} className="btn btn-outline-ink btn-sm flex-grow-1">Edit</button>
            <button type="button" onClick={handleConfirm} className="btn btn-coral btn-sm flex-grow-1">Confirm Stay</button>
          </div>
        </div>
      )}
    </div>
  );
}
