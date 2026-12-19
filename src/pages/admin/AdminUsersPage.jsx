import { useState } from 'react';
import { useAuth } from '../../context/AuthContext';
import { useAppData } from '../../context/AppDataContext';
import { StatusBadge } from '../../components/common/CommonUI';

export default function AdminUsersPage() {
  const { users, toggleUserStatus } = useAuth();
  const { bookings } = useAppData();
  const [selectedUser, setSelectedUser] = useState(null);

  const userBookings = selectedUser ? bookings.filter((b) => b.userId === selectedUser.id) : [];

  return (
    <div>
      <div className="mb-4">
        <h1 className="font-display fw-bold h3 mb-1">User Management</h1>
        <p className="text-muted small mb-0">Inspect registered customer accounts, booking history, and status.</p>
      </div>

      <div className="et-card p-3">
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
              {users.map((u) => {
                const count = bookings.filter((b) => b.userId === u.id).length;
                return (
                  <tr key={u.id}>
                    <td className="fw-semibold">{u.name}</td>
                    <td>{u.email}</td>
                    <td className="text-capitalize">{u.role}</td>
                    <td>{u.country || 'Ethiopia'}</td>
                    <td>{count}</td>
                    <td>
                      <span className={`badge rounded-pill ${u.status === 'active' ? 'bg-success-subtle text-success' : 'bg-danger-subtle text-danger'}`}>
                        {u.status}
                      </span>
                    </td>
                    <td className="text-end">
                      <div className="d-inline-flex gap-1">
                        <button type="button" onClick={() => setSelectedUser(u)} className="btn btn-outline-ink btn-sm py-1 px-2">History</button>
                        {u.role !== 'admin' && (
                          <button type="button" onClick={() => toggleUserStatus(u.id)} className="btn btn-outline-secondary btn-sm py-1 px-2">
                            {u.status === 'active' ? 'Suspend' : 'Activate'}
                          </button>
                        )}
                      </div>
                    </td>
                  </tr>
                );
              })}
            </tbody>
          </table>
        </div>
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
              {userBookings.length > 0 ? (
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
                <p className="small text-muted mb-0">No simulated bookings for this user yet.</p>
              )}
            </div>
          </div>
        </div>
      )}
    </div>
  );
}
