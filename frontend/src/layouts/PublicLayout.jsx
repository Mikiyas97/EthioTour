import { Outlet, useLocation } from 'react-router-dom';
import Navbar from '../components/common/Navbar';
import Footer from '../components/common/Footer';
import MobileNav from '../components/common/MobileNav';
import FloatingGuideChat from '../components/common/FloatingGuideChat';
import { useAppData } from '../context/AppDataContext';

export default function PublicLayout() {
  const { pathname } = useLocation();
  const { loading, error, reloadCatalog } = useAppData();
  const isFullBleedHero = pathname === '/' || pathname.startsWith('/destinations/');

  return (
    <div className="min-vh-100 d-flex flex-column bg-white">
      <Navbar />
      <main
        className="flex-grow-1 pb-5 pb-md-0"
        style={{ paddingTop: isFullBleedHero ? 0 : '84px' }}
      >
        {error && !loading && (
          <div className="container pt-3" style={isFullBleedHero ? { position: 'relative', zIndex: 20, paddingTop: '92px' } : undefined}>
            <div className="alert alert-warning d-flex align-items-center justify-content-between gap-3 mb-0" role="alert">
              <span className="small">Unable to reach the EthioTour backend ({error}). Make sure the backend server is running on port 8080.</span>
              <button type="button" className="btn btn-sm btn-outline-dark flex-shrink-0" onClick={reloadCatalog}>
                Retry
              </button>
            </div>
          </div>
        )}
        <Outlet />
      </main>
      <Footer />
      <MobileNav />
      <FloatingGuideChat />
    </div>
  );
}
