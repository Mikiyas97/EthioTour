import { useState } from 'react';
import { Link } from 'react-router-dom';
import { CalendarCheck } from 'lucide-react';
import { useAuth } from '../../context/AuthContext';
import { useAppData } from '../../context/AppDataContext';
import { StatusBadge, DemoNoticeBanner, EmptyState } from '../../components/common/CommonUI';

export default function BookingsPage() {
  const { currentUser } = useAuth();
  const { bookings, cancelBooking } = useAppData();
  const [filter, setFilter] = useState('all');
  const [busyId, setBusyId] = useState(null);
  const [error, setError] = useState('');

  const myBookings = bookings.filter((b) => {
    if (b.userId !== currentUser.id) return false;
    if (filter !== 'all' && b.type !== filter) return false;
    return true;
  });

  const handleCancel = async (bookingId) => {
    setError('');
    setBusyId(bookingId);
    try {
      await cancelBooking(bookingId);
    } catch (err) {
      setError(err.message || 'Unable to cancel booking.');
    } finally {
      setBusyId(null);
    }
  };

  return (
    <div>
      <div className="mb-3">
        <h1 className="font-display fw-bold h3 mb-1">My Bookings</h1>
        <p className="text-muted small mb-0">Track tour and hotel booking requests and status updates.</p>
      </div>

      <div className="mb-4">
        <DemoNoticeBanner compact />
      </div>

      {error && <div className="alert alert-danger py-2 small">{error}</div>}

      <div className="btn-group mb-4" role="group" aria-label="Filter bookings">
        {[
          { key: 'all', label: 'All' },
          { key: 'tour', label: 'Tours' },
          { key: 'hotel', label: 'Hotels' },
        ].map((tab) => (
          <button
            key={tab.key}
            type="button"
            onClick={() => setFilter(tab.key)}
            className={`btn btn-sm ${filter === tab.key ? 'btn-forest' : 'btn-outline-ink'}`}
          >
            {tab.label}
          </button>
        ))}
      </div>

      {myBookings.length > 0 ? (
        <div className="d-flex flex-column gap-3">
          {myBookings.map((bk) => (
            <div key={bk.id} className="et-card p-4">
              <div className="d-flex flex-column flex-md-row justify-content-between gap-3">
                <div>
                  <div className="d-flex flex-wrap align-items-center gap-2 mb-1">
                    <span className="badge bg-light text-dark border text-uppercase" style={{ fontSize: '0.7rem' }}>
                      {bk.type}
                    </span>
                    <span className="small text-muted fw-semibold">{bk.referenceCode}</span>
                    <StatusBadge status={bk.status} />
                  </div>
                  <h5 className="font-display fw-bold mb-1">
                    <Link to={bk.type === 'tour' ? `/tours/${bk.itemId}` : `/hotels/${bk.itemId}`} className="text-decoration-none text-dark">
                      {bk.itemTitle}
                    </Link>
                  </h5>
                  {bk.type === 'tour' && bk.tourDetails && (
                    <p className="small text-muted mb-0">
                      Travel Date: <strong>{bk.tourDetails.travelDate}</strong> · Travelers: <strong>{bk.tourDetails.travelers}</strong>
                    </p>
                  )}
                  {bk.type === 'hotel' && bk.hotelDetails && (
                    <p className="small text-muted mb-0">
                      Room: <strong>{bk.hotelDetails.roomName || 'Standard'}</strong> · {bk.hotelDetails.checkIn} to {bk.hotelDetails.checkOut} ({bk.hotelDetails.nights} nights, {bk.hotelDetails.guests} guests)
                    </p>
                  )}
                </div>

                <div className="d-flex flex-md-column align-items-md-end justify-content-between gap-2">
                  <div className="text-md-end">
                    <div className="font-display fw-bold fs-5" style={{ color: 'var(--et-accent)' }}>
                      {bk.totalPriceEtb.toLocaleString()} ETB
                    </div>
                    <small className="text-muted">Requested {bk.createdAt}</small>
                  </div>

                  {(bk.status === 'pending' || bk.status === 'confirmed') && (
                    <button
                      type="button"
                      disabled={busyId === bk.id}
                      onClick={() => handleCancel(bk.id)}
                      className="btn btn-outline-danger btn-sm"
                    >
                      {busyId === bk.id ? 'Cancelling...' : 'Cancel Booking'}
                    </button>
                  )}
                </div>
              </div>
            </div>
          ))}
        </div>
      ) : (
        <EmptyState
          icon={CalendarCheck}
          title="No bookings yet"
          description="Explore curated tour packages or accommodations to submit a booking."
          action={<Link to="/tours" className="btn btn-forest btn-sm px-4">Browse Tours</Link>}
        />
      )}
    </div>
  );
}
