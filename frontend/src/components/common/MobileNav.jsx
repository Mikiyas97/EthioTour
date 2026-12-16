import { NavLink } from 'react-router-dom';
import { Compass, Map, Briefcase, Building2, User } from 'lucide-react';
import { useAuth } from '../../context/AuthContext';

export default function MobileNav() {
  const { currentUser } = useAuth();
  const isAdmin = currentUser?.role === 'admin';

  const items = [
    { to: '/', label: 'Home', icon: Compass, end: true },
    { to: '/destinations', label: 'Places', icon: Map },
    { to: '/tours', label: 'Tours', icon: Briefcase },
    { to: '/hotels', label: 'Hotels', icon: Building2 },
    { to: isAdmin ? '/admin' : '/account/profile', label: isAdmin ? 'Admin' : 'Account', icon: User },
  ];

  return (
    <nav className="et-mobile-nav fixed-bottom d-md-none py-2 px-1" aria-label="Mobile quick navigation">
      <div className="d-flex justify-content-around align-items-center">
        {items.map((item) => (
          <NavLink
            key={item.to}
            to={item.to}
            end={item.end}
            className={({ isActive }) =>
              `d-flex flex-column align-items-center gap-1 px-2 py-1 ${isActive ? 'active' : ''}`
            }
          >
            <item.icon size={18} />
            <span>{item.label}</span>
          </NavLink>
        ))}
      </div>
    </nav>
  );
}
