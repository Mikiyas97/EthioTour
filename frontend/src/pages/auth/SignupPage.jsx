import { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { ArrowRight, Eye, EyeOff, Lock, Mail, Phone, User } from 'lucide-react';
import { useAuth } from '../../context/AuthContext';
import { validateEmail, validatePassword, validatePhone, validateText, firstError } from '../../services/validation';

export default function SignupPage() {
  const { signUp } = useAuth();
  const navigate = useNavigate();

  const [form, setForm] = useState({ name: '', email: '', password: '', phone: '' });
  const [showPassword, setShowPassword] = useState(false);
  const [error, setError] = useState('');
  const [submitting, setSubmitting] = useState(false);

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    const validationError = firstError([
      validateText(form.name, 'Full name', { min: 2, max: 150 }),
      validatePhone(form.phone),
      validateEmail(form.email),
      validatePassword(form.password),
    ]);
    if (validationError) {
      setError(validationError);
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
    <>
      {error && <div className="alert alert-danger py-2 small rounded-3 mb-2">{error}</div>}

      <form onSubmit={handleSubmit} noValidate className="d-flex flex-column gap-2">
        <div className="row g-2">
          <div className="col-12 col-sm-6">
            <label className="form-label small fw-semibold mb-1">Full Name</label>
            <div className="input-group et-login-field">
              <span className="input-group-text ps-3 pe-2"><User size={15} className="text-muted" /></span>
              <input
                type="text"
                className="form-control py-2"
                value={form.name}
                onChange={(e) => setForm({ ...form, name: e.target.value })}
                placeholder="Abebe Bikila"
                autoComplete="name"
                minLength={2}
                maxLength={150}
                required
                disabled={submitting}
              />
            </div>
          </div>

          <div className="col-12 col-sm-6">
            <label className="form-label small fw-semibold mb-1">Phone</label>
            <div className="input-group et-login-field">
              <span className="input-group-text ps-3 pe-2"><Phone size={15} className="text-muted" /></span>
              <input
                type="tel"
                className="form-control py-2"
                value={form.phone}
                onChange={(e) => setForm({ ...form, phone: e.target.value })}
                placeholder="+251..."
                autoComplete="tel"
                maxLength={40}
                disabled={submitting}
              />
            </div>
          </div>
        </div>

        <div>
          <label className="form-label small fw-semibold mb-1">Email</label>
          <div className="input-group et-login-field">
            <span className="input-group-text ps-3 pe-2"><Mail size={15} className="text-muted" /></span>
            <input
              type="email"
              className="form-control py-2"
              value={form.email}
              onChange={(e) => setForm({ ...form, email: e.target.value })}
              placeholder="you@example.com"
              autoComplete="email"
              maxLength={255}
              required
              disabled={submitting}
            />
          </div>
        </div>

        <div>
          <label className="form-label small fw-semibold mb-1">Password</label>
          <div className="input-group et-login-field">
            <span className="input-group-text ps-3 pe-2"><Lock size={15} className="text-muted" /></span>
            <input
              type={showPassword ? 'text' : 'password'}
              className="form-control py-2"
              value={form.password}
              onChange={(e) => setForm({ ...form, password: e.target.value })}
              placeholder="Create a password"
              autoComplete="new-password"
              minLength={8}
              maxLength={100}
              required
              disabled={submitting}
            />
            <button
              type="button"
              onClick={() => setShowPassword((prev) => !prev)}
              className="btn border-0 bg-transparent px-3 text-muted"
              aria-label={showPassword ? 'Hide password' : 'Show password'}
            >
              {showPassword ? <EyeOff size={15} /> : <Eye size={15} />}
            </button>
          </div>
          <div className="form-text mt-1" style={{ fontSize: '0.74rem' }}>
            8+ characters with uppercase, lowercase, and a number.
          </div>
        </div>

        <button
          type="submit"
          disabled={submitting}
          className="btn btn-forest w-100 py-2 mt-1 d-inline-flex align-items-center justify-content-center gap-2"
        >
          {submitting ? 'Creating Account...' : <>Create Account <ArrowRight size={16} /></>}
        </button>
      </form>

      <p className="text-center small text-muted mt-3 mb-0">
        Already have an account?{' '}
        <Link to="/login" className="fw-semibold text-decoration-none" style={{ color: 'var(--et-accent)' }}>
          Sign In
        </Link>
      </p>
    </>
  );
}
