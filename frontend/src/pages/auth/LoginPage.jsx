import { useState } from 'react';
import { Link, useNavigate, useSearchParams } from 'react-router-dom';
import { ArrowLeft, ArrowRight, Compass, Eye, EyeOff, Lock, Mail, MapPin } from 'lucide-react';
import { useAuth } from '../../context/AuthContext';
import { resolveImageUrl } from '../../services/mappers';

const SHOWCASE_IMAGE_URL = resolveImageUrl('/images/simien-mountains.jpg');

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
    <div className="min-vh-100 bg-white d-flex flex-column flex-lg-row">
      {/* Left Side Visual Showcase */}
      <div className="d-none d-lg-block col-lg-6 p-3">
        <div className="et-login-visual h-100 d-flex flex-column justify-content-between p-4 p-xl-5 text-white">
          <img src={SHOWCASE_IMAGE_URL} alt="Simien Mountains, Ethiopia" />
          <div className="et-login-visual-scrim" />

          <div className="position-relative d-flex align-items-center justify-content-between">
            <Link to="/" className="d-inline-flex align-items-center gap-2 text-decoration-none text-white">
              <span
                className="d-inline-flex align-items-center justify-content-center rounded-3"
                style={{ width: 38, height: 38, backgroundColor: 'rgba(255, 255, 255, 0.16)', backdropFilter: 'blur(8px)' }}
              >
                <Compass size={20} />
              </span>
              <span className="font-display fw-bold fs-4">EthioTour</span>
            </Link>
            <span
              className="badge rounded-pill px-3 py-2 fw-medium"
              style={{ backgroundColor: 'rgba(17, 17, 19, 0.45)', backdropFilter: 'blur(8px)', fontSize: '0.76rem' }}
            >
              <MapPin size={12} className="me-1" style={{ color: '#f7bc5a' }} />
              Simien Mountains · Ethiopia
            </span>
          </div>

          <div className="position-relative" style={{ maxWidth: 440 }}>
            <h2 className="font-display fw-bold display-6 text-white mb-3" style={{ lineHeight: 1.15 }}>
              Discover Ethiopia, planned your way.
            </h2>
            <p className="mb-0" style={{ color: 'rgba(255, 255, 255, 0.86)', fontSize: '0.96rem', lineHeight: 1.6 }}>
              Save historic landmarks, organize day-by-day trip routes, and manage tour and lodge reservations from one place.
            </p>
          </div>
        </div>
      </div>

      {/* Right Side Sign-In Workspace */}
      <div className="col-12 col-lg-6 d-flex flex-column justify-content-between px-4 px-sm-5 py-4 py-lg-5">
        <div className="d-flex align-items-center justify-content-between mb-4 mb-lg-3">
          <Link
            to="/"
            className="btn btn-outline-ink btn-sm px-3 py-2 d-inline-flex align-items-center gap-2"
          >
            <ArrowLeft size={15} /> Back to Home
          </Link>

          <Link to="/" className="d-inline-flex d-lg-none align-items-center gap-2 text-decoration-none">
            <span
              className="d-inline-flex align-items-center justify-content-center rounded-3"
              style={{ width: 32, height: 32, backgroundColor: 'var(--et-accent)', color: '#ffffff' }}
            >
              <Compass size={17} />
            </span>
            <span className="font-display fw-bold fs-5 text-dark">
              Ethio<span style={{ color: 'var(--et-accent)' }}>Tour</span>
            </span>
          </Link>
        </div>

        <div className="mx-auto w-100 my-4 my-lg-auto" style={{ maxWidth: 400 }}>
          <div className="mb-4">
            <h1 className="font-display fw-bold h2 mb-2">Welcome Back</h1>
            <p className="text-muted small mb-0">Sign in to manage favorites, trips, and bookings.</p>
          </div>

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
        </div>

        <div className="small text-muted text-center text-lg-start mt-4">
          © 2026 EthioTour
        </div>
      </div>
    </div>
  );
}
