import { Outlet } from 'react-router-dom';
import Navbar from '../components/common/Navbar';
import Footer from '../components/common/Footer';
import MobileNav from '../components/common/MobileNav';

export default function PublicLayout() {
  return (
    <div className="min-vh-100 d-flex flex-column bg-white">
      <Navbar />
      <main className="flex-grow-1 pb-5 pb-md-0" style={{ paddingTop: '84px' }}>
        <Outlet />
      </main>
      <Footer />
      <MobileNav />
    </div>
  );
}
