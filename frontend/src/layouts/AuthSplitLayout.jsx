import { Link, Outlet, useLocation } from 'react-router-dom';
import { ArrowLeft, Compass } from 'lucide-react';
import { resolveImageUrl } from '../services/mappers';

const AUTH_VIEWS = {
  login: {
    imagePath: '/images/simien-mountains.jpg',
    imageAlt: 'Simien Mountains, Ethiopia',
    sideHeadline: 'Your Ethiopian journey, all in one place.',
    sideSummary: 'Sign in to access your saved places, trip itineraries, and bookings.',
    title: 'Welcome back',
    subtitle: 'Sign in with your email and password to continue.',
  },
  signup: {
    imagePath: '/images/lalibela-churches.jpg',
    imageAlt: 'Lalibela Rock-Hewn Churches, Ethiopia',
    sideHeadline: 'Start planning your next trip.',
    sideSummary: 'Create your account to save destinations, organize routes, and manage bookings.',
    title: 'Create an account',
    subtitle: 'Enter your details below to get started with EthioTour.',
  },
};

/**
 * Persistent full-screen auth shell that crossfades smoothly between login and signup.
 */
export default function AuthSplitLayout() {
  const { pathname } = useLocation();
  const mode = pathname.startsWith('/signup') ? 'signup' : 'login';
  const view = AUTH_VIEWS[mode];

  return (
    <div className="min-vh-100 position-relative d-flex flex-column px-3 px-sm-4 py-3">
      <div className="et-auth-bg" aria-hidden="true">
        <img
          src={resolveImageUrl(AUTH_VIEWS.login.imagePath)}
          alt={AUTH_VIEWS.login.imageAlt}
          className={mode === 'login' ? 'is-active' : ''}
        />
        <img
          src={resolveImageUrl(AUTH_VIEWS.signup.imagePath)}
          alt={AUTH_VIEWS.signup.imageAlt}
          className={mode === 'signup' ? 'is-active' : ''}
        />
        <div className="et-auth-scrim" />
      </div>

      <header className="position-relative z-1 d-flex align-items-center justify-content-between mx-auto w-100" style={{ maxWidth: 1140 }}>
        <Link to="/" className="d-inline-flex align-items-center gap-2 text-decoration-none text-white">
          <span
            className="d-inline-flex align-items-center justify-content-center rounded-3"
            style={{ width: 38, height: 38, backgroundColor: 'rgba(255, 255, 255, 0.18)', backdropFilter: 'blur(8px)' }}
          >
            <Compass size={20} />
          </span>
          <span className="font-display fw-bold fs-4">EthioTour</span>
        </Link>

        <Link
          to="/"
          className="btn et-auth-back-btn btn-sm px-3 py-2 d-inline-flex align-items-center gap-2"
        >
          <ArrowLeft size={15} /> Back to Home
        </Link>
      </header>

      <main className="position-relative z-1 mx-auto w-100 d-flex justify-content-center justify-content-lg-between align-items-center gap-5 my-auto py-3" style={{ maxWidth: 1140 }}>
        <div key={`side-${mode}`} className="d-none d-lg-block text-white et-auth-swap" style={{ maxWidth: 460 }}>
          <h2 className="font-display fw-bold display-5 text-white mb-3" style={{ lineHeight: 1.12 }}>
            {view.sideHeadline}
          </h2>
          <p className="mb-0" style={{ color: 'rgba(255, 255, 255, 0.86)', fontSize: '1rem', lineHeight: 1.6 }}>
            {view.sideSummary}
          </p>
        </div>

        <div className="et-auth-card ms-lg-auto p-4 p-sm-5">
          <div key={`card-${mode}`} className="et-auth-swap">
            <div className="mb-3">
              <h1 className="font-display fw-bold h3 mb-1">{view.title}</h1>
              <p className="text-muted small mb-0">{view.subtitle}</p>
            </div>
            <Outlet />
          </div>
        </div>
      </main>
    </div>
  );
}
