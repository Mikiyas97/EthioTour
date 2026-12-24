import { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { CheckCircle2, Calendar, Users } from 'lucide-react';
import { useAuth } from '../../context/AuthContext';
import { useAppData } from '../../context/AppDataContext';
import { formatMoney } from '../../services/mappers';
import { todayIso, validateDateRange, validatePhone, validatePositiveNumber, validateText, firstError } from '../../services/validation';

export function TourBookingWidget({ tour }) {
  const { currentUser } = useAuth();
  const { createBooking } = useAppData();
  const navigate = useNavigate();

  const today = todayIso();
  const [travelDate, setTravelDate] = useState('2027-02-15');
  const [travelers, setTravelers] = useState(2);
  const [contactName, setContactName] = useState(currentUser?.name || '');
  const [contactPhone, setContactPhone] = useState(currentUser?.phone || '');
  const [notes, setNotes] = useState('');
  const [step, setStep] = useState('form'); // form | review | confirmed
  const [createdBooking, setCreatedBooking] = useState(null);
  const [submitting, setSubmitting] = useState(false);
  const [error, setError] = useState('');
  const [currency, setCurrency] = useState(currentUser?.preferredCurrency || 'ETB');

  useEffect(() => {
    if (currentUser) {
      setContactName((prev) => prev || currentUser.name || '');
      setContactPhone((prev) => prev || currentUser.phone || '');
    }
  }, [currentUser]);

  const total = tour.pricePerPersonEtb * (Number(travelers) || 0);

  const handleReview = (e) => {
    e.preventDefault();
    setError('');
    const validationError = firstError([
      !travelDate ? 'Preferred travel date is required.' : '',
      travelDate && travelDate < today ? 'Travel date cannot be in the past.' : '',
      validatePositiveNumber(travelers, 'Travelers', { min: 1, max: 15, integer: true }),
      currentUser ? validateText(contactName, 'Contact name', { min: 2, max: 150 }) : '',
      currentUser ? validatePhone(contactPhone) : '',
      validateText(notes, 'Notes', { required: false, max: 1000 }),
    ]);
    if (validationError) {
      setError(validationError);
      return;
    }
    if (!currentUser) {
      navigate(`/login?redirect=/tours/${tour.id}`);
      return;
    }
    setStep('review');
  };

  const handleConfirm = async () => {
    setError('');
    setSubmitting(true);
    try {
      const booking = await createBooking({
        type: 'tour',
        itemId: tour.id,
        contactInfo: {
          name: contactName || currentUser.name,
          email: currentUser.email,
          phone: contactPhone || currentUser.phone || '',
        },
        tourDetails: { travelDate, travelers, notes },
      });
      setCreatedBooking(booking);
      setStep('confirmed');
    } catch (err) {
      setError(err.message || 'Could not submit booking.');
    } finally {
      setSubmitting(false);
    }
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
          <button type="button" onClick={() => navigate('/account/bookings')} className="btn btn-forest w-100">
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
            {formatMoney(tour.pricePerPersonEtb, currency)}
          </span>
          <span className="small text-muted"> / person</span>
        </div>
        <div className="d-flex align-items-center gap-1">
          <button
            type="button"
            onClick={() => setCurrency((c) => (c === 'ETB' ? 'USD' : 'ETB'))}
            className="btn btn-outline-ink btn-sm py-0 px-2"
            style={{ fontSize: '0.72rem' }}
          >
            {currency}
          </button>
          <span className="badge bg-light text-dark border">{tour.durationLabel}</span>
        </div>
      </div>

      {error && <div className="alert alert-danger py-2 small mt-3 mb-0">{error}</div>}

      {step === 'form' ? (
        <form onSubmit={handleReview} noValidate className="mt-3 d-flex flex-column gap-3">
          <div>
            <label className="form-label small fw-semibold d-flex align-items-center gap-1">
              <Calendar size={14} /> Preferred Travel Date
            </label>
            <input
              type="date"
              className="form-control"
              value={travelDate}
              min={today}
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
              step={1}
              value={travelers}
              onChange={(e) => setTravelers(e.target.value)}
              required
            />
          </div>

          {currentUser && (
            <>
              <div>
                <label className="form-label small fw-semibold">Contact Name</label>
                <input type="text" className="form-control form-control-sm" value={contactName} onChange={(e) => setContactName(e.target.value)} minLength={2} maxLength={150} required />
              </div>
              <div>
                <label className="form-label small fw-semibold">Phone</label>
                <input type="tel" className="form-control form-control-sm" value={contactPhone} onChange={(e) => setContactPhone(e.target.value)} placeholder="+251 9..." maxLength={40} />
              </div>
            </>
          )}

          <div>
            <label className="form-label small fw-semibold">Notes (Optional)</label>
            <textarea className="form-control form-control-sm" rows={2} value={notes} onChange={(e) => setNotes(e.target.value)} placeholder="Dietary or language preferences..." maxLength={1000} />
          </div>

          <div className="border-top pt-3 d-flex justify-content-between align-items-center">
            <span className="small text-muted">Estimated Total ({travelers}x)</span>
            <span className="font-display fw-bold fs-5">{formatMoney(total, currency)}</span>
          </div>

          <button type="submit" className="btn btn-forest w-100 py-2.5">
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
            <button type="button" disabled={submitting} onClick={() => setStep('form')} className="btn btn-outline-ink btn-sm flex-grow-1">Edit</button>
            <button type="button" disabled={submitting} onClick={handleConfirm} className="btn btn-forest btn-sm flex-grow-1">
              {submitting ? 'Submitting...' : 'Confirm Request'}
            </button>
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

  const today = todayIso();
  const activeRoom = hotel.rooms.find((r) => r.id === selectedRoomId) || hotel.rooms[0] || null;
  const nightlyRate = activeRoom?.pricePerNightEtb || hotel.minPriceEtb || 0;

  const [checkIn, setCheckIn] = useState('2027-02-10');
  const [checkOut, setCheckOut] = useState('2027-02-13');
  const [guests, setGuests] = useState(2);
  const [guestName, setGuestName] = useState(currentUser?.name || '');
  const [step, setStep] = useState('form');
  const [createdBooking, setCreatedBooking] = useState(null);
  const [submitting, setSubmitting] = useState(false);
  const [error, setError] = useState('');

  useEffect(() => {
    if (currentUser) {
      setGuestName((prev) => prev || currentUser.name || '');
    }
  }, [currentUser]);

  const dateRangeError = validateDateRange(checkIn, checkOut, {
    startLabel: 'Check-in date',
    endLabel: 'Check-out date',
    strict: true,
  });
  const nights = Math.max(
    1,
    Math.round((new Date(checkOut) - new Date(checkIn)) / (1000 * 60 * 60 * 24)) || 1
  );
  const dateValid = Boolean(checkIn && checkOut) && !dateRangeError;
  const total = nightlyRate * nights;

  const handleReview = (e) => {
    e.preventDefault();
    setError('');
    const validationError = firstError([
      !checkIn ? 'Check-in date is required.' : '',
      !checkOut ? 'Check-out date is required.' : '',
      checkIn && checkIn < today ? 'Check-in date cannot be in the past.' : '',
      dateRangeError,
      validatePositiveNumber(guests, 'Guests', { min: 1, max: 8, integer: true }),
      currentUser ? validateText(guestName, 'Primary guest name', { min: 2, max: 150 }) : '',
    ]);
    if (validationError) {
      setError(validationError);
      return;
    }
    if (!currentUser) {
      navigate(`/login?redirect=/hotels/${hotel.id}`);
      return;
    }
    setStep('review');
  };

  const handleConfirm = async () => {
    setError('');
    setSubmitting(true);
    try {
      const booking = await createBooking({
        type: 'hotel',
        itemId: hotel.id,
        contactInfo: {
          name: guestName || currentUser.name,
          email: currentUser.email,
          phone: currentUser.phone || '',
        },
        hotelDetails: {
          checkIn,
          checkOut,
          nights,
          guests,
          roomId: activeRoom?.id || null,
          roomName: activeRoom?.name || 'Standard Room',
        },
      });
      setCreatedBooking(booking);
      setStep('confirmed');
    } catch (err) {
      setError(err.message || 'Could not submit stay request.');
    } finally {
      setSubmitting(false);
    }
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
          Simulated booking for <strong>{createdBooking.hotelDetails?.roomName || activeRoom?.name || 'Standard Room'}</strong> ({createdBooking.hotelDetails?.nights || nights} nights) is <strong>Pending</strong>.
        </p>
        <div className="d-flex flex-column gap-2">
          <button type="button" onClick={() => navigate('/account/bookings')} className="btn btn-forest w-100">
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
          {nightlyRate.toLocaleString()} ETB
        </span>
        <span className="small text-muted"> / night</span>
      </div>

      {error && <div className="alert alert-danger py-2 small mt-3 mb-0">{error}</div>}

      {step === 'form' ? (
        <form onSubmit={handleReview} noValidate className="mt-3 d-flex flex-column gap-3">
          {hotel.rooms.length > 0 && (
            <div>
              <label className="form-label small fw-semibold">Room Type</label>
              <select
                className="form-select form-select-sm"
                value={activeRoom?.id || ''}
                onChange={(e) => onSelectRoom(e.target.value)}
              >
                {hotel.rooms.map((room) => (
                  <option key={room.id} value={room.id}>
                    {room.name} — {room.pricePerNightEtb.toLocaleString()} ETB/night
                  </option>
                ))}
              </select>
            </div>
          )}
          <div className="row g-2">
            <div className="col-6">
              <label className="form-label small fw-semibold">Check-in</label>
              <input type="date" className="form-control form-control-sm" value={checkIn} min={today} onChange={(e) => setCheckIn(e.target.value)} required />
            </div>
            <div className="col-6">
              <label className="form-label small fw-semibold">Check-out</label>
              <input type="date" className="form-control form-control-sm" value={checkOut} min={checkIn || today} onChange={(e) => setCheckOut(e.target.value)} required />
            </div>
          </div>
          {!dateValid && <div className="text-danger small">{dateRangeError || 'Check-out date must be after check-in.'}</div>}

          <div>
            <label className="form-label small fw-semibold">Guests</label>
            <input type="number" className="form-control form-control-sm" min={1} max={8} step={1} value={guests} onChange={(e) => setGuests(e.target.value)} required />
          </div>

          {currentUser && (
            <div>
              <label className="form-label small fw-semibold">Primary Guest Name</label>
              <input type="text" className="form-control form-control-sm" value={guestName} onChange={(e) => setGuestName(e.target.value)} minLength={2} maxLength={150} required />
            </div>
          )}

          <div className="border-top pt-3 d-flex justify-content-between align-items-center">
            <span className="small text-muted">Total ({nights} night{nights > 1 ? 's' : ''})</span>
            <span className="font-display fw-bold fs-5">{total.toLocaleString()} ETB</span>
          </div>

          <button type="submit" disabled={!dateValid} className="btn btn-forest w-100 py-2.5">
            {currentUser ? 'Review Stay' : 'Sign In to Book Stay'}
          </button>
        </form>
      ) : (
        <div className="mt-3 d-flex flex-column gap-2 small">
          <h6 className="font-display fw-bold mb-1">Review Stay Summary</h6>
          <div className="d-flex justify-content-between"><span className="text-muted">Property</span><strong>{hotel.name}</strong></div>
          <div className="d-flex justify-content-between"><span className="text-muted">Room</span><span>{activeRoom?.name || 'Standard Room'}</span></div>
          <div className="d-flex justify-content-between"><span className="text-muted">Dates</span><span>{checkIn} → {checkOut} ({nights}n)</span></div>
          <div className="d-flex justify-content-between"><span className="text-muted">Guests</span><span>{guests}</span></div>
          <div className="border-top pt-2 mt-1 d-flex justify-content-between fs-6">
            <strong>Simulated Total</strong>
            <strong style={{ color: 'var(--et-accent)' }}>{total.toLocaleString()} ETB</strong>
          </div>
          <div className="d-flex gap-2 mt-2">
            <button type="button" disabled={submitting} onClick={() => setStep('form')} className="btn btn-outline-ink btn-sm flex-grow-1">Edit</button>
            <button type="button" disabled={submitting} onClick={handleConfirm} className="btn btn-forest btn-sm flex-grow-1">
              {submitting ? 'Submitting...' : 'Confirm Stay'}
            </button>
          </div>
        </div>
      )}
    </div>
  );
}
