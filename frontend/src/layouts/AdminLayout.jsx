import {
  LayoutDashboard,
  MapPin,
  Briefcase,
  Building2,
  Sparkles,
  Calendar,
  CalendarCheck,
  Users,
  SlidersHorizontal,
} from 'lucide-react';
import DashboardShell from './DashboardShell';

const adminNav = [
  { to: '/admin', label: 'Dashboard', icon: LayoutDashboard, end: true },
  { to: '/admin/destinations', label: 'Destinations', icon: MapPin },
  { to: '/admin/tours', label: 'Tour Packages', icon: Briefcase },
  { to: '/admin/hotels', label: 'Hotels & Rooms', icon: Building2 },
  { to: '/admin/experiences', label: 'Experiences', icon: Sparkles },
  { to: '/admin/events', label: 'Events', icon: Calendar },
  { to: '/admin/bookings', label: 'Bookings', icon: CalendarCheck },
  { to: '/admin/users', label: 'Users', icon: Users },
  { to: '/admin/content', label: 'Content', icon: SlidersHorizontal },
];

export default function AdminLayout() {
  return (
    <DashboardShell
      brandSubtitle="Admin Console"
      brandTo="/admin"
      headerTitle="EthioTour Management"
      navItems={adminNav}
      publicLinkTo="/"
      publicLinkLabel="View Public Site"
      signOutRedirect="/login"
    />
  );
}
