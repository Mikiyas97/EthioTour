import { LayoutDashboard, CalendarCheck, Heart, Map } from 'lucide-react';
import DashboardShell from './DashboardShell';
import FloatingGuideChat from '../components/common/FloatingGuideChat';

const accountNav = [
  { to: '/account/profile', label: 'Dashboard', icon: LayoutDashboard, end: true },
  { to: '/account/bookings', label: 'My Bookings', icon: CalendarCheck },
  { to: '/account/favorites', label: 'Favorites', icon: Heart },
  { to: '/account/trips', label: 'My Trips', icon: Map },
];

export default function AccountLayout() {
  return (
    <>
      <DashboardShell
        brandSubtitle="Traveler Hub"
        brandTo="/account/profile"
        headerTitle="Traveler Dashboard"
        navItems={accountNav}
        publicLinkTo="/destinations"
        publicLinkLabel="Explore Public Site"
        signOutRedirect="/"
      />
      <FloatingGuideChat />
    </>
  );
}
