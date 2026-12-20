import { Outlet, useLocation } from 'react-router-dom';
import Navbar from '../components/common/Navbar';
import Footer from '../components/common/Footer';
import MobileNav from '../components/common/MobileNav';
import FloatingGuideChat from '../components/common/FloatingGuideChat';

export default function PublicLayout() {
  const { pathname } = useLocation();
  const isFullBleedHero = pathname === '/' || pathname.startsWith('/destinations/');

  return (
    <div className="min-vh-100 d-flex flex-column bg-white">
      <Navbar />
      <main
        className="flex-grow-1 pb-5 pb-md-0"
        style={{ paddingTop: isFullBleedHero ? 0 : '84px' }}
      >
        <Outlet />
      </main>
      <Footer />
      <MobileNav />
      <FloatingGuideChat />
    </div>
  );
}
