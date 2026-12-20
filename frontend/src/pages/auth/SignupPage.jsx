import { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { Compass, ArrowRight } from 'lucide-react';
import { useAuth } from '../../context/AuthContext';
import { DemoNoticeBanner } from '../../components/common/CommonUI';

const PASSWORD_PATTERN = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d).{8,100}$/;

export default function SignupPage() {
  const { signUp } = useAuth();
  const navigate = useNavigate();

  const [form, setForm] = useState({ name: '', email: '', password: '', phone: '', country: 'Ethiopia' });
  const [error, setError] = useState('');
  const [submitting, setSubmitting] = useState(false);

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    if (!PASSWORD_PATTERN.test(form.password)) {
      setError('Password must be 8+ characters and include uppercase, lowercase, and a number.');
      return;
    }
    setSubmitting(true);
    try {
      const res = await signUp(form);
      if (!res.ok) {
        setError(res.error);
        return;
      }
      navigate('/account/profile', { replace: true });
    } finally {
      setSubmitting(false);
    }
  };

  return (
    <div className="min-vh-100 d-flex flex-column justify-content-center align-items-center bg-white px-3 py-5">
      <div className="w-100" style={{ maxWidth: 440 }}>
        <div className="text-center mb-4">
          <Link to="/" className="d-inline-flex align-items-center gap-2 text-decoration-none mb-3">
            <span
              className="d-inline-flex align-items-center justify-content-center rounded-3"
              style={{ width: 38, height: 38, backgroundColor: 'var(--et-accent)', color: '#ffffff' }}
            >
              <Compass size={20} />
            </span>
            <span className="font-display fw-bold fs-4 text-dark">
              Ethio<span style={{ color: 'var(--et-accent)' }}>Tour</span>
            </span>
          </Link>
          <h1 className="font-display fw-bold h3 mb-1">Create Traveler Account</h1>
          <p className="text-muted small mb-0">Save places, organize itineraries, and submit bookings.</p>
        </div>

        <div className="et-card p-4">
          {error && <div className="alert alert-danger py-2 small">{error}</div>}
          <form onSubmit={handleSubmit} className="d-flex flex-column gap-3">
            <div>
              <label className="form-label small fw-semibold">Full Name</label>
              <input type="text" className="form-control" value={form.name} onChange={(e) => setForm({ ...form, name: e.target.value })} required disabled={submitting} />
            </div>
            <div>
              <label className="form-label small fw-semibold">Email</label>
              <input type="email" className="form-control" value={form.email} onChange={(e) => setForm({ ...form, email: e.target.value })} required disabled={submitting} />
            </div>
            <div className="row g-2">
              <div className="col-6">
                <label className="form-label small fw-semibold">Phone</label>
                <input type="text" className="form-control" value={form.phone} onChange={(e) => setForm({ ...form, phone: e.target.value })} placeholder="+251..." disabled={submitting} />
              </div>
              <div className="col-6">
                <label className="form-label small fw-semibold">Country</label>
                <input type="text" className="form-control" value={form.country} onChange={(e) => setForm({ ...form, country: e.target.value })} disabled={submitting} />
              </div>
            </div>
            <div>
              <label className="form-label small fw-semibold">Password</label>
              <input type="password" className="form-control" value={form.password} onChange={(e) => setForm({ ...form, password: e.target.value })} required disabled={submitting} />
              <div className="form-text">8+ characters with uppercase, lowercase, and a number.</div>
            </div>
            <button type="submit" disabled={submitting} className="btn btn-forest w-100 py-2.5 d-inline-flex align-items-center justify-content-center gap-2">
              {submitting ? 'Creating Account...' : <>Create Account <ArrowRight size={16} /></>}
            </button>
          </form>
        </div>

        <div className="mt-3">
          <DemoNoticeBanner compact />
        </div>

        <p className="text-center small text-muted mt-3">
          Already have an account? <Link to="/login" className="fw-semibold text-decoration-none" style={{ color: 'var(--et-accent)' }}>Sign In</Link>
        </p>
      </div>
    </div>
  );
}
