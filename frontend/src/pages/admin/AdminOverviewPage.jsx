import { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import { MapPin, Briefcase, Building2, Users, CalendarCheck, Clock, ArrowRight } from 'lucide-react';
import { api } from '../../services/api';
import { mapBooking } from '../../services/mappers';
import { StatusBadge } from '../../components/common/CommonUI';

export default function AdminOverviewPage() {
  const [overview, setOverview] = useState(null);
  const [error, setError] = useState('');

  useEffect(() => {
    let active = true;
    api.get('/api/v1/admin/overview')
      .then((data) => {
        if (active) setOverview(data);
      })
      .catch((err) => {
        if (active) setError(err.message || 'Failed to load dashboard overview.');
      });
    return () => {
      active = false;
    };
  }, []);

  const kpis = [
    { label: 'Total Destinations', value: overview?.totalDestinations ?? '—', icon: MapPin, to: '/admin/destinations' },
    { label: 'Active Tours', value: overview?.activeTours ?? '—', icon: Briefcase, to: '/admin/tours' },
    { label: 'Hotels Listed', value: overview?.hotelsListed ?? '—', icon: Building2, to: '/admin/hotels' },
    { label: 'Registered Users', value: overview?.registeredUsers ?? '—', icon: Users, to: '/admin/users' },
    { label: 'Pending Bookings', value: overview?.pendingBookings ?? '—', icon: Clock, to: '/admin/bookings' },
    { label: 'Confirmed Bookings', value: overview?.confirmedBookings ?? '—', icon: CalendarCheck, to: '/admin/bookings' },
  ];

  const shortcuts = [
    { label: 'Manage Destinations', to: '/admin/destinations' },
    { label: 'Review Bookings', to: '/admin/bookings' },
    { label: 'Edit Tour Packages', to: '/admin/tours' },
    { label: 'Homepage Selections', to: '/admin/content' },
  ];

  const recentBookings = (overview?.recentBookings || []).map(mapBooking);

  return (
    <div>
      <div className="d-flex flex-wrap justify-content-between align-items-center gap-3 mb-4">
        <div>
          <h1 className="font-display fw-bold h3 mb-1">Admin Dashboard</h1>
          <p className="text-muted small mb-0">Live overview synchronized with backend database and customer bookings.</p>
        </div>
        <div className="et-card px-3 py-2">
          <span className="small text-muted me-2">Confirmed Volume:</span>
          <strong className="font-display" style={{ color: 'var(--et-accent)' }}>
            {Number(overview?.confirmedVolumeEtb || 0).toLocaleString()} ETB
          </strong>
        </div>
      </div>

      {error && <div className="alert alert-danger py-2 small">{error}</div>}

      <div className="row g-3 mb-4">
        {kpis.map((kpi) => (
          <div key={kpi.label} className="col-6 col-md-4 col-xl-2">
            <Link to={kpi.to} className="et-card et-card-hover p-3 d-block text-decoration-none text-dark h-100">
              <div className="d-flex justify-content-between align-items-center mb-2">
                <span
                  className="d-inline-flex align-items-center justify-content-center rounded-3"
                  style={{ width: 32, height: 32, backgroundColor: 'var(--et-accent-soft)', color: 'var(--et-accent)' }}
                >
                  <kpi.icon size={16} />
                </span>
              </div>
              <div className="font-display fw-bold fs-4">{kpi.value}</div>
              <div className="text-muted small">{kpi.label}</div>
            </Link>
          </div>
        ))}
      </div>

      <div className="et-card p-4 mb-4">
        <h5 className="font-display fw-bold h6 mb-3">Management Shortcuts</h5>
        <div className="d-flex flex-wrap gap-2">
          {shortcuts.map((s) => (
            <Link key={s.to} to={s.to} className="btn btn-outline-ink btn-sm d-inline-flex align-items-center gap-1 px-3 py-2">
              {s.label} <ArrowRight size={14} />
            </Link>
          ))}
        </div>
      </div>

      <div className="et-card p-4">
        <div className="d-flex justify-content-between align-items-center mb-3">
          <h5 className="font-display fw-bold h6 mb-0">Recent Bookings</h5>
          <Link to="/admin/bookings" className="small text-decoration-none fw-semibold" style={{ color: 'var(--et-accent)' }}>
            Manage all
          </Link>
        </div>
        <div className="table-responsive">
          <table className="table align-middle small mb-0">
            <thead>
              <tr className="text-muted">
                <th>Ref</th>
                <th>Type</th>
                <th>Item</th>
                <th>Customer</th>
                <th>Total</th>
                <th>Status</th>
              </tr>
            </thead>
            <tbody>
              {recentBookings.map((b) => (
                <tr key={b.id}>
                  <td className="fw-semibold">{b.referenceCode}</td>
                  <td className="text-uppercase text-muted">{b.type}</td>
                  <td>{b.itemTitle}</td>
                  <td>{b.contactInfo?.name}</td>
                  <td className="fw-semibold">{b.totalPriceEtb.toLocaleString()} ETB</td>
                  <td><StatusBadge status={b.status} /></td>
                </tr>
              ))}
              {recentBookings.length === 0 && (
                <tr>
                  <td colSpan={6} className="text-muted text-center py-3">No recent bookings.</td>
                </tr>
              )}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
}
