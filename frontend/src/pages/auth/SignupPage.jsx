import { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { ArrowRight, Eye, EyeOff, Globe, Lock, Mail, Phone, User } from 'lucide-react';
import { useAuth } from '../../context/AuthContext';
import AuthSplitLayout from '../../layouts/AuthSplitLayout';

const PASSWORD_PATTERN = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d).{8,100}$/;

export default function SignupPage() {
  const { signUp } = useAuth();
  const navigate = useNavigate();

  const [form, setForm] = useState({ name: '', email: '', password: '', phone: '', country: 'Ethiopia' });
  const [showPassword, setShowPassword] = useState(false);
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
    <AuthSplitLayout
      imagePath="/images/lalibela-churches.jpg"
      imageAlt="Lalibela Rock-Hewn Churches, Ethiopia"
      locationLabel="Lalibela · Ethiopia"
      headline="Plan unforgettable routes across Ethiopia."
      summary="Create a traveler account to bookmark destinations, organize custom multi-day itineraries, and track bookings."
      title="Create Traveler Account"
      subtitle="Save places, organize itineraries, and submit bookings."
    >
      {error && <div className="alert alert-danger py-2 small rounded-3">{error}</div>}

      <form onSubmit={handleSubmit} className="d-flex flex-column gap-3">
        <div>
          <label className="form-label small fw-semibold mb-1">Full Name</label>
          <div className="input-group et-login-field">
            <span className="input-group-text ps-3 pe-2"><User size={16} className="text-muted" /></span>
            <input
              type="text"
              className="form-control py-2.5"
              value={form.name}
              onChange={(e) => setForm({ ...form, name: e.target.value })}
              placeholder="Abebe Bikila"
              autoComplete="name"
              required
              disabled={submitting}
            />
          </div>
        </div>

        <div>
          <label className="form-label small fw-semibold mb-1">Email</label>
          <div className="input-group et-login-field">
            <span className="input-group-text ps-3 pe-2"><Mail size={16} className="text-muted" /></span>
            <input
              type="email"
              className="form-control py-2.5"
              value={form.email}
              onChange={(e) => setForm({ ...form, email: e.target.value })}
              placeholder="you@example.com"
              autoComplete="email"
              required
              disabled={submitting}
            />
          </div>
        </div>

        <div className="row g-2">
          <div className="col-6">
            <label className="form-label small fw-semibold mb-1">Phone</label>
            <div className="input-group et-login-field">
              <span className="input-group-text ps-3 pe-2"><Phone size={15} className="text-muted" /></span>
              <input
                type="text"
                className="form-control py-2"
                value={form.phone}
                onChange={(e) => setForm({ ...form, phone: e.target.value })}
                placeholder="+251..."
                autoComplete="tel"
                disabled={submitting}
              />
            </div>
          </div>
          <div className="col-6">
            <label className="form-label small fw-semibold mb-1">Country</label>
            <div className="input-group et-login-field">
              <span className="input-group-text ps-3 pe-2"><Globe size={15} className="text-muted" /></span>
              <input
                type="text"
                className="form-control py-2"
                value={form.country}
                onChange={(e) => setForm({ ...form, country: e.target.value })}
                autoComplete="country-name"
                disabled={submitting}
              />
            </div>
          </div>
        </div>

        <div>
          <label className="form-label small fw-semibold mb-1">Password</label>
          <div className="input-group et-login-field">
            <span className="input-group-text ps-3 pe-2"><Lock size={16} className="text-muted" /></span>
            <input
              type={showPassword ? 'text' : 'password'}
              className="form-control py-2.5"
              value={form.password}
              onChange={(e) => setForm({ ...form, password: e.target.value })}
              placeholder="Create a password"
              autoComplete="new-password"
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
          <div className="form-text">8+ characters with uppercase, lowercase, and a number.</div>
        </div>

        <button
          type="submit"
          disabled={submitting}
          className="btn btn-forest w-100 py-2.5 mt-1 d-inline-flex align-items-center justify-content-center gap-2"
        >
          {submitting ? 'Creating Account...' : <>Create Account <ArrowRight size={16} /></>}
        </button>
      </form>

      <p className="text-center small text-muted mt-4 mb-0">
        Already have an account?{' '}
        <Link to="/login" className="fw-semibold text-decoration-none" style={{ color: 'var(--et-accent)' }}>
          Sign In
        </Link>
      </p>
    </AuthSplitLayout>
  );
}
