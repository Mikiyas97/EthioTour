import { useState } from 'react';
import { Link, useNavigate, useSearchParams } from 'react-router-dom';
import { ArrowRight, Eye, EyeOff, Lock, Mail } from 'lucide-react';
import { useAuth } from '../../context/AuthContext';
import { validateEmail, firstError } from '../../services/validation';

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
    const validationError = firstError([
      validateEmail(email),
      !password.trim() ? 'Password is required.' : '',
    ]);
    if (validationError) {
      setError(validationError);
      return;
    }
    submitLogin(email.trim(), password);
  };

  return (
    <>
      {error && <div className="alert alert-danger py-2 small rounded-3">{error}</div>}

      <form onSubmit={handleSubmit} noValidate className="d-flex flex-column gap-3">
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
              maxLength={255}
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

      <p className="text-center small text-muted mt-4 mb-0">
        New to EthioTour?{' '}
        <Link to="/signup" className="fw-semibold text-decoration-none" style={{ color: 'var(--et-accent)' }}>
          Create an account
        </Link>
      </p>
    </>
  );
}
