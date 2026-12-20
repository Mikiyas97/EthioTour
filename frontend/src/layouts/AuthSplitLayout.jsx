import { Link } from 'react-router-dom';
import { ArrowLeft, Compass, MapPin } from 'lucide-react';
import { resolveImageUrl } from '../services/mappers';

/**
 * Shared editorial split-screen shell for public authentication pages.
 */
export default function AuthSplitLayout({
  imagePath,
  imageAlt,
  locationLabel,
  headline,
  summary,
  title,
  subtitle,
  children,
}) {
  const imageUrl = resolveImageUrl(imagePath);

  return (
    <div className="min-vh-100 bg-white d-flex flex-column flex-lg-row">
      <div className="d-none d-lg-block col-lg-6 p-3">
        <div className="et-login-visual d-flex flex-column justify-content-between p-4 p-xl-5 text-white">
          <img src={imageUrl} alt={imageAlt} />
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
              {locationLabel}
            </span>
          </div>

          <div className="position-relative" style={{ maxWidth: 440 }}>
            <h2 className="font-display fw-bold display-6 text-white mb-3" style={{ lineHeight: 1.15 }}>
              {headline}
            </h2>
            <p className="mb-0" style={{ color: 'rgba(255, 255, 255, 0.86)', fontSize: '0.96rem', lineHeight: 1.6 }}>
              {summary}
            </p>
          </div>
        </div>
      </div>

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

        <div className="mx-auto w-100 my-4 my-lg-auto" style={{ maxWidth: 420 }}>
          <div className="mb-4">
            <h1 className="font-display fw-bold h2 mb-2">{title}</h1>
            <p className="text-muted small mb-0">{subtitle}</p>
          </div>
          {children}
        </div>

        <div className="small text-muted text-center text-lg-start mt-4">
          © 2026 EthioTour
        </div>
      </div>
    </div>
  );
}
