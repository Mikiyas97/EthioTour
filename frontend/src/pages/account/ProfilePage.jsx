import { Link } from 'react-router-dom';
import {
  ArrowRight,
  Calendar,
  CalendarCheck,
  CheckCircle2,
  Heart,
  Map as MapIcon,
  MapPin,
  Shield,
} from 'lucide-react';
import { useAuth } from '../../context/AuthContext';
import { useAppData } from '../../context/AppDataContext';
import { formatMoney } from '../../services/mappers';
import { StatusBadge } from '../../components/common/CommonUI';

const QUICK_SHORTCUTS = [
  { label: 'Explore Destinations', to: '/destinations' },
  { label: 'Browse Tour Packages', to: '/tours' },
  { label: 'Find Hotels & Lodges', to: '/hotels' },
  { label: 'Manage My Trips', to: '/account/trips' },
];

export default function ProfilePage() {
  const { currentUser, userFavorites, userTrips } = useAuth();
  const { bookings, destinations } = useAppData();

  const myBookings = bookings.filter((b) => b.userId === currentUser.id);
  const confirmedCount = myBookings.filter((b) => b.status === 'confirmed').length;
  const favTotal =
    (userFavorites.destinations?.length || 0) +
    (userFavorites.experiences?.length || 0) +
    (userFavorites.tours?.length || 0) +
    (userFavorites.hotels?.length || 0);
  const totalPlannedStops = userTrips.reduce((sum, trip) => sum + (trip.items?.length || 0), 0);

  const kpis = [
    { label: 'Bookings', value: myBookings.length, icon: CalendarCheck, to: '/account/bookings' },
    { label: 'Confirmed', value: confirmedCount, icon: CheckCircle2, to: '/account/bookings' },
    { label: 'Saved Items', value: favTotal, icon: Heart, to: '/account/favorites' },
    { label: 'Trip Plans', value: userTrips.length, sub: `${totalPlannedStops} stops`, icon: MapIcon, to: '/account/trips' },
  ];

  const recentBookings = myBookings.slice(0, 5);
  const recentTrips = userTrips.slice(0, 3);

  const interestTerms = (currentUser?.travelInterests || []).map((t) => String(t).toLowerCase()).filter(Boolean);
  const recommendedDestinations = [...destinations]
    .filter((d) => d.isPublished)
    .sort((a, b) => {
      const score = (d) => {
        const text = `${d.name} ${d.region} ${d.category} ${(d.highlights || []).join(' ')}`.toLowerCase();
        return interestTerms.reduce((acc, term) => (text.includes(term) ? acc + 1 : acc), 0);
      };
      return score(b) - score(a);
    })
    .slice(0, 3);

  const formatBookingSchedule = (bk) => {
    if (bk.type === 'tour' && bk.tourDetails?.travelDate) return bk.tourDetails.travelDate;
    if (bk.type === 'hotel' && bk.hotelDetails?.checkIn) {
      return `${bk.hotelDetails.checkIn} → ${bk.hotelDetails.checkOut}`;
    }
    return '—';
  };

  return (
    <div>
      <div className="d-flex flex-wrap justify-content-between align-items-center gap-3 mb-4">
        <div>
          <h1 className="font-display fw-bold h3 mb-1">Traveler Dashboard</h1>
          <p className="text-muted small mb-0">
            Welcome back, {currentUser.name || currentUser.fullName}. Track your bookings, itineraries, and saved picks.
          </p>
        </div>
        {currentUser.role === 'admin' && (
          <Link to="/admin" className="btn btn-forest btn-sm d-inline-flex align-items-center gap-2 px-3">
            <Shield size={15} /> Open Admin Console
          </Link>
        )}
      </div>

      <div className="row g-3 mb-4">
        {kpis.map((kpi) => (
          <div key={kpi.label} className="col-6 col-md-3">
            <Link to={kpi.to} className="et-card et-card-hover p-3 d-block text-decoration-none text-dark h-100">
              <div className="d-flex justify-content-between align-items-center mb-2">
                <span
                  className="d-inline-flex align-items-center justify-content-center rounded-3"
                  style={{ width: 32, height: 32, backgroundColor: 'var(--et-accent-soft)', color: 'var(--et-accent)' }}
                >
                  <kpi.icon size={16} />
                </span>
                {kpi.sub && <span className="text-muted" style={{ fontSize: '0.72rem' }}>{kpi.sub}</span>}
              </div>
              <div className="font-display fw-bold fs-4">{kpi.value}</div>
              <div className="text-muted small">{kpi.label}</div>
            </Link>
          </div>
        ))}
      </div>

      <div className="et-card p-4 mb-4">
        <h5 className="font-display fw-bold h6 mb-3">Quick Planning Shortcuts</h5>
        <div className="d-flex flex-wrap gap-2">
          {QUICK_SHORTCUTS.map((s) => (
            <Link key={s.to} to={s.to} className="btn btn-outline-ink btn-sm d-inline-flex align-items-center gap-1 px-3 py-2">
              {s.label} <ArrowRight size={14} />
            </Link>
          ))}
        </div>
      </div>

      <div className="et-card p-4 mb-4">
        <div className="d-flex justify-content-between align-items-center mb-3">
          <h5 className="font-display fw-bold h6 mb-0">Recent Bookings</h5>
          <Link to="/account/bookings" className="small text-decoration-none fw-semibold" style={{ color: 'var(--et-accent)' }}>
            View all
          </Link>
        </div>
        <div className="table-responsive">
          <table className="table align-middle small mb-0">
            <thead>
              <tr className="text-muted">
                <th>Ref</th>
                <th>Type</th>
                <th>Item</th>
                <th>Schedule</th>
                <th>Total</th>
                <th>Status</th>
              </tr>
            </thead>
            <tbody>
              {recentBookings.map((b) => (
                <tr key={b.id}>
                  <td className="fw-semibold">{b.referenceCode}</td>
                  <td className="text-uppercase text-muted">{b.type}</td>
                  <td>
                    <Link
                      to={b.type === 'tour' ? `/tours/${b.itemId}` : `/hotels/${b.itemId}`}
                      className="text-decoration-none text-dark fw-medium"
                    >
                      {b.itemTitle}
                    </Link>
                  </td>
                  <td className="text-muted">{formatBookingSchedule(b)}</td>
                  <td className="fw-semibold">{formatMoney(b.totalPriceEtb, currentUser?.preferredCurrency)}</td>
                  <td><StatusBadge status={b.status} /></td>
                </tr>
              ))}
              {recentBookings.length === 0 && (
                <tr>
                  <td colSpan={6} className="text-muted text-center py-3">
                    No bookings yet — explore <Link to="/tours" className="text-decoration-none">tour packages</Link> or <Link to="/hotels" className="text-decoration-none">hotels</Link>.
                  </td>
                </tr>
              )}
            </tbody>
          </table>
        </div>
      </div>

      <div className="row g-4">
        <div className="col-lg-6">
          <div className="et-card p-4 h-100">
            <div className="d-flex justify-content-between align-items-center mb-3">
              <h5 className="font-display fw-bold h6 mb-0">Active Trip Plans</h5>
              <Link to="/account/trips" className="small text-decoration-none fw-semibold" style={{ color: 'var(--et-accent)' }}>
                Open trips
              </Link>
            </div>
            {recentTrips.length > 0 ? (
              <div className="d-flex flex-column gap-2">
                {recentTrips.map((trip) => (
                  <Link
                    key={trip.id}
                    to="/account/trips"
                    className="border rounded-3 p-3 text-decoration-none text-dark d-flex justify-content-between align-items-center gap-2"
                  >
                    <div className="min-width-0">
                      <div className="fw-semibold small text-truncate">{trip.title}</div>
                      {(trip.startDate || trip.endDate) && (
                        <div className="text-muted d-inline-flex align-items-center gap-1" style={{ fontSize: '0.75rem' }}>
                          <Calendar size={12} /> {trip.startDate || 'TBD'} → {trip.endDate || 'TBD'}
                        </div>
                      )}
                    </div>
                    <span className="badge bg-light text-dark border flex-shrink-0" style={{ fontSize: '0.72rem' }}>
                      {trip.items?.length || 0} stops
                    </span>
                  </Link>
                ))}
              </div>
            ) : (
              <p className="small text-muted mb-0">
                No trips created yet. <Link to="/account/trips" className="text-decoration-none">Start your first itinerary</Link>.
              </p>
            )}
          </div>
        </div>

        <div className="col-lg-6">
          <div className="et-card p-4 h-100">
            <div className="d-flex justify-content-between align-items-center mb-3">
              <h5 className="font-display fw-bold h6 mb-0">Recommended Destinations</h5>
              <Link to="/destinations" className="small text-decoration-none fw-semibold" style={{ color: 'var(--et-accent)' }}>
                Explore all
              </Link>
            </div>
            {recommendedDestinations.length > 0 ? (
              <div className="d-flex flex-column gap-2">
                {recommendedDestinations.map((dest) => (
                  <Link
                    key={dest.id}
                    to={`/destinations/${dest.id}`}
                    className="border rounded-3 p-3 text-decoration-none text-dark d-flex justify-content-between align-items-center gap-2"
                  >
                    <div className="min-width-0">
                      <div className="fw-semibold small text-truncate">{dest.name}</div>
                      <div className="text-muted d-inline-flex align-items-center gap-1" style={{ fontSize: '0.75rem' }}>
                        <MapPin size={12} /> {dest.region} · {dest.category}
                      </div>
                    </div>
                    <ArrowRight size={15} className="text-muted flex-shrink-0" />
                  </Link>
                ))}
              </div>
            ) : (
              <p className="small text-muted mb-0">No published destinations loaded yet.</p>
            )}
          </div>
        </div>
      </div>
    </div>
  );
}
