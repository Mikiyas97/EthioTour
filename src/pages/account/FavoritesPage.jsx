import { useState } from 'react';
import { Link } from 'react-router-dom';
import { Heart } from 'lucide-react';
import { useAuth } from '../../context/AuthContext';
import { useAppData } from '../../context/AppDataContext';
import { EmptyState } from '../../components/common/CommonUI';
import { DestinationCard, ExperienceCard, TourCard, HotelCard } from '../../components/cards/EntityCards';

export default function FavoritesPage() {
  const { userFavorites } = useAuth();
  const { destinations, experiences, tours, hotels } = useAppData();
  const [tab, setTab] = useState('destinations');

  const savedDests = destinations.filter((d) => userFavorites.destinations.includes(d.id));
  const savedExps = experiences.filter((e) => userFavorites.experiences.includes(e.id));
  const savedTours = tours.filter((t) => userFavorites.tours.includes(t.id));
  const savedHotels = hotels.filter((h) => userFavorites.hotels.includes(h.id));

  const tabs = [
    { key: 'destinations', label: `Destinations (${savedDests.length})` },
    { key: 'experiences', label: `Experiences (${savedExps.length})` },
    { key: 'tours', label: `Tours (${savedTours.length})` },
    { key: 'hotels', label: `Hotels (${savedHotels.length})` },
  ];

  return (
    <div>
      <div className="mb-4">
        <h1 className="font-display fw-bold h3 mb-1">My Favorites</h1>
        <p className="text-muted small mb-0">Saved Ethiopian places, experiences, tours, and accommodations.</p>
      </div>

      <div className="et-tab-track mb-4" style={{ maxWidth: 620 }}>
        {tabs.map((t) => (
          <button key={t.key} type="button" onClick={() => setTab(t.key)} className={`et-tab-btn ${tab === t.key ? 'active' : ''}`}>
            {t.label}
          </button>
        ))}
      </div>

      {tab === 'destinations' && (
        savedDests.length > 0 ? (
          <div className="row g-4">{savedDests.map((d) => <div key={d.id} className="col-12 col-md-6 col-lg-4"><DestinationCard destination={d} /></div>)}</div>
        ) : (
          <EmptyState icon={Heart} title="No saved destinations" action={<Link to="/destinations" className="btn btn-forest btn-sm px-4">Explore Destinations</Link>} />
        )
      )}

      {tab === 'experiences' && (
        savedExps.length > 0 ? (
          <div className="row g-4">{savedExps.map((e) => <div key={e.id} className="col-12 col-md-6 col-lg-4"><ExperienceCard experience={e} /></div>)}</div>
        ) : (
          <EmptyState icon={Heart} title="No saved experiences" action={<Link to="/experiences" className="btn btn-forest btn-sm px-4">Explore Experiences</Link>} />
        )
      )}

      {tab === 'tours' && (
        savedTours.length > 0 ? (
          <div className="row g-4">{savedTours.map((t) => <div key={t.id} className="col-12 col-md-6 col-lg-4"><TourCard tour={t} /></div>)}</div>
        ) : (
          <EmptyState icon={Heart} title="No saved tours" action={<Link to="/tours" className="btn btn-forest btn-sm px-4">Browse Tours</Link>} />
        )
      )}

      {tab === 'hotels' && (
        savedHotels.length > 0 ? (
          <div className="row g-4">{savedHotels.map((h) => <div key={h.id} className="col-12 col-md-6 col-lg-4"><HotelCard hotel={h} /></div>)}</div>
        ) : (
          <EmptyState icon={Heart} title="No saved hotels" action={<Link to="/hotels" className="btn btn-forest btn-sm px-4">Browse Hotels</Link>} />
        )
      )}
    </div>
  );
}
