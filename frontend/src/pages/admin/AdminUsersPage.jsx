import { useState, useEffect } from 'react';
import { api, fetchAllPages } from '../../services/api';
import { mapBooking, mapUser } from '../../services/mappers';
import { StatusBadge } from '../../components/common/CommonUI';

export default function AdminUsersPage() {
  const [users, setUsers] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [selectedUser, setSelectedUser] = useState(null);
  const [userBookings, setUserBookings] = useState([]);
  const [historyLoading, setHistoryLoading] = useState(false);

  useEffect(() => {
    let active = true;
    fetchAllPages('/api/v1/admin/users', {}, 100)
      .then((list) => {
        if (active) setUsers(list.map((u) => mapUser(u)));
      })
      .catch((err) => {
        if (active) setError(err.message || 'Failed to load users.');
      })
      .finally(() => {
        if (active) setLoading(false);
      });
    return () => {
      active = false;
    };
  }, []);

  const openHistory = async (u) => {
    setSelectedUser(u);
    setUserBookings([]);
    setHistoryLoading(true);
    try {
      const list = await api.get(`/api/v1/admin/users/${u.id}/bookings`);
      setUserBookings((list || []).map(mapBooking));
    } catch (err) {
      setError(err.message || 'Failed to load user bookings.');
    } finally {
      setHistoryLoading(false);
    }
  };

  const toggleUserStatus = async (u) => {
    setError('');
    const nextStatus = u.status === 'active' ? 'DEACTIVATED' : 'ACTIVE';
    try {
      const updated = await api.patch(`/api/v1/admin/users/${u.id}/status`, { status: nextStatus });
      const mapped = mapUser(updated);
      setUsers((prev) => prev.map((x) => (x.id === u.id ? { ...x, status: mapped.status } : x)));
    } catch (err) {
      setError(err.message || 'Failed to update account status.');
    }
  };

  return (
    <div>
      <div className="mb-4">
        <h1 className="font-display fw-bold h3 mb-1">User Management</h1>
        <p className="text-muted small mb-0">Inspect registered customer accounts, booking history, and status.</p>
      </div>

      {error && <div className="alert alert-danger py-2 small">{error}</div>}

      <div className="et-card p-3">
        {loading ? (
          <div className="py-4 text-center">
            <div className="spinner-border text-success" role="status" aria-label="Loading users" />
          </div>
        ) : (
          <div className="table-responsive">
            <table className="table align-middle small mb-0">
              <thead>
                <tr className="text-muted">
                  <th>Name</th>
                  <th>Email</th>
                  <th>Role</th>
                  <th>Country</th>
                  <th>Bookings</th>
                  <th>Status</th>
                  <th className="text-end">Actions</th>
                </tr>
              </thead>
              <tbody>
                {users.map((u) => (
                  <tr key={u.id}>
                    <td className="fw-semibold">{u.name}</td>
                    <td>{u.email}</td>
                    <td className="text-capitalize">{u.role}</td>
                    <td>{u.country || 'Ethiopia'}</td>
                    <td>{u.bookingsCount}</td>
                    <td>
                      <span className={`badge rounded-pill ${u.status === 'active' ? 'bg-success-subtle text-success' : 'bg-danger-subtle text-danger'}`}>
                        {u.status}
                      </span>
                    </td>
                    <td className="text-end">
                      <div className="d-inline-flex gap-1">
                        <button type="button" onClick={() => openHistory(u)} className="btn btn-outline-ink btn-sm py-1 px-2">History</button>
                        {u.role !== 'admin' && (
                          <button type="button" onClick={() => toggleUserStatus(u)} className="btn btn-outline-secondary btn-sm py-1 px-2">
                            {u.status === 'active' ? 'Deactivate' : 'Activate'}
                          </button>
                        )}
                      </div>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        )}
      </div>

      {selectedUser && (
        <div className="modal d-block" style={{ backgroundColor: 'rgba(17,17,19,0.5)' }} onClick={() => setSelectedUser(null)}>
          <div className="modal-dialog modal-lg modal-dialog-centered" onClick={(e) => e.stopPropagation()}>
            <div className="modal-content rounded-4 bg-white p-4">
              <div className="d-flex justify-content-between align-items-center mb-3">
                <h5 className="font-display fw-bold mb-0">{selectedUser.name} — History</h5>
                <button type="button" className="btn-close" onClick={() => setSelectedUser(null)} />
              </div>
              <p className="small text-muted mb-3">{selectedUser.email} · {selectedUser.phone || 'No phone'}</p>
              {historyLoading ? (
                <div className="py-3 text-center">
                  <div className="spinner-border spinner-border-sm text-success" role="status" />
                </div>
              ) : userBookings.length > 0 ? (
                <div className="d-flex flex-column gap-2">
                  {userBookings.map((b) => (
                    <div key={b.id} className="border rounded-3 p-3 d-flex justify-content-between align-items-center small">
                      <div>
                        <strong>{b.itemTitle}</strong> <span className="text-muted">({b.referenceCode})</span>
                      </div>
                      <div className="d-flex align-items-center gap-2">
                        <span>{b.totalPriceEtb.toLocaleString()} ETB</span>
                        <StatusBadge status={b.status} />
                      </div>
                    </div>
                  ))}
                </div>
              ) : (
                <p className="small text-muted mb-0">No bookings for this user yet.</p>
              )}
            </div>
          </div>
        </div>
      )}
    </div>
  );
}
