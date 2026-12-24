import { useState } from 'react';
import { Check, X, Eye } from 'lucide-react';
import { useAppData } from '../../context/AppDataContext';
import { StatusBadge } from '../../components/common/CommonUI';

const STATUSES = ['all', 'pending', 'confirmed', 'completed', 'cancelled', 'rejected'];

export default function AdminBookingsPage() {
  const { bookings, updateBookingStatus } = useAppData();
  const [typeFilter, setTypeFilter] = useState('all');
  const [statusFilter, setStatusFilter] = useState('all');
  const [query, setQuery] = useState('');
  const [selected, setSelected] = useState(null);
  const [busyId, setBusyId] = useState(null);
  const [error, setError] = useState('');

  const filtered = bookings.filter((b) => {
    if (typeFilter !== 'all' && b.type !== typeFilter) return false;
    if (statusFilter !== 'all' && b.status !== statusFilter) return false;
    const q = query.trim().toLowerCase();
    if (q && !b.referenceCode.toLowerCase().includes(q) && !b.itemTitle.toLowerCase().includes(q) && !(b.contactInfo?.name || '').toLowerCase().includes(q)) {
      return false;
    }
    return true;
  });

  const handleStatusChange = async (booking, status) => {
    setError('');
    setBusyId(booking.id);
    try {
      const updated = await updateBookingStatus(booking.id, status);
      if (selected?.id === booking.id) {
        setSelected(updated);
      }
    } catch (err) {
      setError(err.message || 'Failed to update booking status.');
    } finally {
      setBusyId(null);
    }
  };

  return (
    <div>
      <div className="mb-4">
        <h1 className="font-display fw-bold h3 mb-1">Booking Management</h1>
        <p className="text-muted small mb-0">Approve, reject, complete, or cancel simulated customer tour &amp; hotel requests.</p>
      </div>

      {error && <div className="alert alert-danger py-2 small">{error}</div>}

      <div className="row g-2 mb-3">
        <div className="col-md-5">
          <input type="text" className="form-control form-control-sm" placeholder="Search reference, customer, or package..." maxLength={120} value={query} onChange={(e) => setQuery(e.target.value)} />
        </div>
        <div className="col-6 col-md-3">
          <select className="form-select form-select-sm" value={typeFilter} onChange={(e) => setTypeFilter(e.target.value)}>
            <option value="all">All Types</option>
            <option value="tour">Tour Bookings</option>
            <option value="hotel">Hotel Bookings</option>
          </select>
        </div>
        <div className="col-6 col-md-4">
          <select className="form-select form-select-sm" value={statusFilter} onChange={(e) => setStatusFilter(e.target.value)}>
            {STATUSES.map((s) => <option key={s} value={s}>{s === 'all' ? 'All Statuses' : s.charAt(0).toUpperCase() + s.slice(1)}</option>)}
          </select>
        </div>
      </div>

      <div className="et-card p-3">
        <div className="table-responsive">
          <table className="table align-middle small mb-0">
            <thead>
              <tr className="text-muted">
                <th>Reference</th>
                <th>Type</th>
                <th>Item</th>
                <th>Customer</th>
                <th>Amount</th>
                <th>Status</th>
                <th className="text-end">Actions</th>
              </tr>
            </thead>
            <tbody>
              {filtered.map((b) => (
                <tr key={b.id}>
                  <td className="fw-semibold">{b.referenceCode}</td>
                  <td className="text-uppercase text-muted">{b.type}</td>
                  <td>{b.itemTitle}</td>
                  <td>{b.contactInfo?.name}</td>
                  <td className="fw-semibold">{b.totalPriceEtb.toLocaleString()} ETB</td>
                  <td><StatusBadge status={b.status} /></td>
                  <td className="text-end">
                    <div className="d-inline-flex gap-1">
                      <button type="button" onClick={() => setSelected(b)} className="btn btn-outline-ink btn-sm py-1 px-2" title="Inspect">
                        <Eye size={13} />
                      </button>
                      {b.status === 'pending' && (
                        <>
                          <button type="button" disabled={busyId === b.id} onClick={() => handleStatusChange(b, 'confirmed')} className="btn btn-outline-success btn-sm py-1 px-2" title="Approve">
                            <Check size={13} />
                          </button>
                          <button type="button" disabled={busyId === b.id} onClick={() => handleStatusChange(b, 'rejected')} className="btn btn-outline-danger btn-sm py-1 px-2" title="Reject">
                            <X size={13} />
                          </button>
                        </>
                      )}
                      {b.status === 'confirmed' && (
                        <button type="button" disabled={busyId === b.id} onClick={() => handleStatusChange(b, 'completed')} className="btn btn-outline-primary btn-sm py-1 px-2">
                          Complete
                        </button>
                      )}
                    </div>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>

      {selected && (
        <div className="modal d-block" style={{ backgroundColor: 'rgba(17,17,19,0.5)' }} onClick={() => setSelected(null)}>
          <div className="modal-dialog modal-dialog-centered" onClick={(e) => e.stopPropagation()}>
            <div className="modal-content rounded-4 bg-white p-4">
              <div className="d-flex justify-content-between align-items-center mb-3">
                <h5 className="font-display fw-bold mb-0">{selected.referenceCode}</h5>
                <button type="button" className="btn-close" onClick={() => setSelected(null)} />
              </div>
              <div className="small d-flex flex-column gap-2 mb-3">
                <div><strong>Item:</strong> {selected.itemTitle} ({selected.type})</div>
                <div><strong>Customer:</strong> {selected.contactInfo?.name} · {selected.contactInfo?.email} · {selected.contactInfo?.phone}</div>
                <div><strong>Total:</strong> {selected.totalPriceEtb.toLocaleString()} ETB</div>
                {selected.tourDetails && (
                  <div><strong>Tour Info:</strong> {selected.tourDetails.travelDate}, {selected.tourDetails.travelers} travelers {selected.tourDetails.notes ? `— "${selected.tourDetails.notes}"` : ''}</div>
                )}
                {selected.hotelDetails && (
                  <div><strong>Stay Info:</strong> {selected.hotelDetails.roomName}, {selected.hotelDetails.checkIn} → {selected.hotelDetails.checkOut} ({selected.hotelDetails.nights} nights, {selected.hotelDetails.guests} guests)</div>
                )}
              </div>
              <label className="form-label small fw-semibold">Update Status</label>
              <div className="d-flex flex-wrap gap-2">
                {['pending', 'confirmed', 'completed', 'rejected', 'cancelled'].map((st) => (
                  <button
                    key={st}
                    type="button"
                    disabled={busyId === selected.id}
                    onClick={() => handleStatusChange(selected, st)}
                    className={`btn btn-sm ${selected.status === st ? 'btn-forest' : 'btn-outline-ink'}`}
                  >
                    {st.charAt(0).toUpperCase() + st.slice(1)}
                  </button>
                ))}
              </div>
            </div>
          </div>
        </div>
      )}
    </div>
  );
}
