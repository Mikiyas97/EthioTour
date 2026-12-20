import { useState } from 'react';
import { Link, useNavigate, useSearchParams } from 'react-router-dom';
import { Compass, Mail, Lock, ArrowRight } from 'lucide-react';
import { useAuth } from '../../context/AuthContext';
import { DemoNoticeBanner } from '../../components/common/CommonUI';

export default function LoginPage() {
  const { signIn } = useAuth();
  const [searchParams] = useSearchParams();
  const navigate = useNavigate();

  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [error, setError] = useState('');
  const [submitting, setSubmitting] = useState(false);

  const redirect = searchParams.get('redirect');

  const submitLogin = async (targetEmail, targetPassword) => {
    setError('');
    setSubmitting(true);
    try {
      const res = await signIn(targetEmail, targetPassword);
      if (!res.ok) {
        setError(res.error);
        return;
      }
      if (redirect) {
        navigate(redirect, { replace: true });
      } else if (res.user.role === 'admin') {
        navigate('/admin', { replace: true });
      } else {
        navigate('/account/profile', { replace: true });
      }
    } finally {
      setSubmitting(false);
    }
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    submitLogin(email, password);
  };

  return (
    <div className="min-vh-100 d-flex flex-column justify-content-center align-items-center bg-white px-3 py-5">
      <div className="w-100" style={{ maxWidth: 420 }}>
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
          <h1 className="font-display fw-bold h3 mb-1">Welcome Back</h1>
          <p className="text-muted small mb-0">Sign in to manage favorites, trips, and bookings.</p>
        </div>

        <div className="et-card p-4">
          {error && <div className="alert alert-danger py-2 small">{error}</div>}

          <form onSubmit={handleSubmit} className="d-flex flex-column gap-3">
            <div>
              <label className="form-label small fw-semibold">Email</label>
              <div className="input-group">
                <span className="input-group-text bg-white"><Mail size={16} className="text-muted" /></span>
                <input
                  type="email"
                  className="form-control"
                  value={email}
                  onChange={(e) => setEmail(e.target.value)}
                  placeholder="you@example.com"
                  required
                  disabled={submitting}
                />
              </div>
            </div>
            <div>
              <label className="form-label small fw-semibold">Password</label>
              <div className="input-group">
                <span className="input-group-text bg-white"><Lock size={16} className="text-muted" /></span>
                <input
                  type="password"
                  className="form-control"
                  value={password}
                  onChange={(e) => setPassword(e.target.value)}
                  placeholder="Enter password"
                  required
                  disabled={submitting}
                />
              </div>
            </div>
            <button type="submit" disabled={submitting} className="btn btn-forest w-100 py-2.5 d-inline-flex align-items-center justify-content-center gap-2">
              {submitting ? 'Signing In...' : <>Sign In <ArrowRight size={16} /></>}
            </button>
          </form>

          <div className="border-top mt-4 pt-3">
            <p className="small text-muted fw-semibold mb-2">Quick Demonstration Sign-In:</p>
            <div className="d-flex gap-2">
              <button
                type="button"
                disabled={submitting}
                onClick={() => submitLogin('traveler@ethiotour.demo', 'demo123')}
                className="btn btn-outline-ink btn-sm flex-grow-1"
              >
                Demo Traveler
              </button>
              <button
                type="button"
                disabled={submitting}
                onClick={() => submitLogin('admin@ethiotour.demo', 'admin123')}
                className="btn btn-outline-ink btn-sm flex-grow-1"
              >
                Demo Admin
              </button>
            </div>
          </div>
        </div>

        <div className="mt-3">
          <DemoNoticeBanner compact />
        </div>

        <p className="text-center small text-muted mt-3">
          New to EthioTour? <Link to="/signup" className="fw-semibold text-decoration-none" style={{ color: 'var(--et-accent)' }}>Create an account</Link>
        </p>
      </div>
    </div>
  );
}
