import { useState } from 'react';
import { Link, useNavigate, useSearchParams } from 'react-router-dom';
import { ArrowRight, Eye, EyeOff, Lock, Mail } from 'lucide-react';
import { useAuth } from '../../context/AuthContext';
import AuthSplitLayout from '../../layouts/AuthSplitLayout';

export default function LoginPage() {
  const { signIn } = useAuth();
  const [searchParams] = useSearchParams();
  const navigate = useNavigate();

  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [showPassword, setShowPassword] = useState(false);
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
    <AuthSplitLayout
      imagePath="/images/simien-mountains.jpg"
      imageAlt="Simien Mountains, Ethiopia"
      locationLabel="Simien Mountains · Ethiopia"
      headline="Discover Ethiopia, planned your way."
      summary="Save historic landmarks, organize day-by-day trip routes, and manage tour and lodge reservations from one place."
      title="Welcome Back"
      subtitle="Sign in to manage favorites, trips, and bookings."
    >
      {error && <div className="alert alert-danger py-2 small rounded-3">{error}</div>}

      <form onSubmit={handleSubmit} className="d-flex flex-column gap-3">
        <div>
          <label className="form-label small fw-semibold mb-1">Email</label>
          <div className="input-group et-login-field">
            <span className="input-group-text ps-3 pe-2"><Mail size={16} className="text-muted" /></span>
            <input
              type="email"
              className="form-control py-2.5"
              value={email}
              onChange={(e) => setEmail(e.target.value)}
              placeholder="you@example.com"
              autoComplete="email"
              required
              disabled={submitting}
            />
          </div>
        </div>

        <div>
          <label className="form-label small fw-semibold mb-1">Password</label>
          <div className="input-group et-login-field">
            <span className="input-group-text ps-3 pe-2"><Lock size={16} className="text-muted" /></span>
            <input
              type={showPassword ? 'text' : 'password'}
              className="form-control py-2.5"
              value={password}
              onChange={(e) => setPassword(e.target.value)}
              placeholder="Enter password"
              autoComplete="current-password"
              required
              disabled={submitting}
            />
            <button
              type="button"
              onClick={() => setShowPassword((prev) => !prev)}
              className="btn border-0 bg-transparent px-3 text-muted"
              aria-label={showPassword ? 'Hide password' : 'Show password'}
            >
              {showPassword ? <EyeOff size={16} /> : <Eye size={16} />}
            </button>
          </div>
        </div>

        <button
          type="submit"
          disabled={submitting}
          className="btn btn-forest w-100 py-2.5 mt-1 d-inline-flex align-items-center justify-content-center gap-2"
        >
          {submitting ? 'Signing In...' : <>Sign In <ArrowRight size={16} /></>}
        </button>
      </form>

      <div className="border-top mt-4 pt-4">
        <p className="small text-muted fw-semibold mb-2">Quick Demonstration Sign-In:</p>
        <div className="d-flex gap-2">
          <button
            type="button"
            disabled={submitting}
            onClick={() => submitLogin('traveler@ethiotour.demo', 'demo123')}
            className="btn btn-outline-ink btn-sm flex-grow-1 py-2"
          >
            Demo Traveler
          </button>
          <button
            type="button"
            disabled={submitting}
            onClick={() => submitLogin('admin@ethiotour.demo', 'admin123')}
            className="btn btn-outline-ink btn-sm flex-grow-1 py-2"
          >
            Demo Admin
          </button>
        </div>
      </div>

      <p className="text-center small text-muted mt-4 mb-0">
        New to EthioTour?{' '}
        <Link to="/signup" className="fw-semibold text-decoration-none" style={{ color: 'var(--et-accent)' }}>
          Create an account
        </Link>
      </p>
    </AuthSplitLayout>
  );
}
