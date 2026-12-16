import { Navigate, Outlet, useLocation } from 'react-router-dom';
import { useAuth } from '../../context/AuthContext';

export function RequireAuth() {
  const { currentUser, authReady } = useAuth();
  const location = useLocation();
  if (!authReady) {
    return (
      <div className="min-vh-100 d-flex align-items-center justify-content-center bg-white">
        <div className="spinner-border text-success" role="status" aria-label="Loading session" />
      </div>
    );
  }
  if (!currentUser) {
    return <Navigate to={`/login?redirect=${encodeURIComponent(location.pathname)}`} replace />;
  }
  return <Outlet />;
}

export function RequireVisitor() {
  const { currentUser, authReady } = useAuth();
  const location = useLocation();
  if (!authReady) {
    return (
      <div className="min-vh-100 d-flex align-items-center justify-content-center bg-white">
        <div className="spinner-border text-success" role="status" aria-label="Loading session" />
      </div>
    );
  }
  if (!currentUser) {
    return <Navigate to={`/login?redirect=${encodeURIComponent(location.pathname)}`} replace />;
  }
  if (currentUser.role === 'admin') {
    return <Navigate to="/admin" replace />;
  }
  return <Outlet />;
}

export function RequireAdmin() {
  const { currentUser, authReady } = useAuth();
  const location = useLocation();
  if (!authReady) {
    return (
      <div className="min-vh-100 d-flex align-items-center justify-content-center bg-white">
        <div className="spinner-border text-success" role="status" aria-label="Loading session" />
      </div>
    );
  }
  if (!currentUser) {
    return <Navigate to={`/login?redirect=${encodeURIComponent(location.pathname)}`} replace />;
  }
  if (currentUser.role !== 'admin') {
    return <Navigate to="/" replace />;
  }
  return <Outlet />;
}
