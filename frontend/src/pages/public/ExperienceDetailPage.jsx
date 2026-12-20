import { useState, useEffect } from 'react';
import { useParams, Link, useNavigate } from 'react-router-dom';
import { ChevronLeft, MapPin, Clock, Sun, Heart, CalendarPlus } from 'lucide-react';
import { useAppData } from '../../context/AppDataContext';
import { useAuth } from '../../context/AuthContext';
import { AddToTripModal, EmptyState } from '../../components/common/CommonUI';
import ReviewsSection from '../../components/common/ReviewsSection';
import { ExperienceCard } from '../../components/cards/EntityCards';

export default function ExperienceDetailPage() {
  const { id } = useParams();
  const navigate = useNavigate();
  const { experiences, destinations, fetchExperienceDetail } = useAppData();
  const { currentUser, isFavorite, toggleFavorite } = useAuth();
  const [tripOpen, setTripOpen] = useState(false);
  const [loading, setLoading] = useState(false);

  const exp = experiences.find((e) => e.id === id || e.slug === id);

  useEffect(() => {
    if (exp) return;
    setLoading(true);
    fetchExperienceDetail(id).catch(() => {}).finally(() => setLoading(false));
  }, [id, exp, fetchExperienceDetail]);

  if (!exp && loading) {
    return (
      <div className="container py-5 text-center">
        <div className="spinner-border text-success" role="status" aria-label="Loading experience" />
      </div>
    );
  }

  if (!exp) {
    return (
      <div className="container py-5">
        <EmptyState
          title="Experience not found"
          action={<Link to="/experiences" className="btn btn-forest btn-sm px-4">All Experiences</Link>}
        />
      </div>
    );
  }

  const parentDest = destinations.find((d) => d.id === exp.destinationId);
  const related = experiences.filter((e) => e.isPublished && e.id !== exp.id && e.category === exp.category).slice(0, 3);
  const saved = isFavorite('experiences', exp.id);

  const handleSave = () => {
    if (!currentUser) {
      navigate('/login');
      return;
    }
    toggleFavorite('experiences', exp.id);
  };

  return (
    <div className="container py-4 py-md-5 bg-white" style={{ maxWidth: 960 }}>
      <Link to="/experiences" className="btn btn-outline-ink btn-sm mb-3 d-inline-flex align-items-center gap-1">
        <ChevronLeft size={16} /> Experiences
      </Link>

      <div className="et-card overflow-hidden mb-4">
        <div style={{ maxHeight: 400, overflow: 'hidden' }}>
          <img src={exp.imageUrl} alt={exp.title} className="w-100 object-fit-cover" style={{ maxHeight: 400 }} />
        </div>
        <div className="p-4">
          <div className="d-flex flex-wrap justify-content-between align-items-start gap-3">
            <div>
              <span className="badge rounded-pill mb-2 px-3 py-1" style={{ backgroundColor: 'var(--et-accent)', color: '#ffffff' }}>
                {exp.category}
              </span>
              <h1 className="font-display fw-bold h2 mb-2">{exp.title}</h1>
              <div className="d-flex flex-wrap gap-3 small text-muted">
                <span className="d-inline-flex align-items-center gap-1"><MapPin size={14} style={{ color: 'var(--et-accent)' }} /> {exp.locationLabel}</span>
                <span className="d-inline-flex align-items-center gap-1"><Clock size={14} /> {exp.duration}</span>
                <span className="d-inline-flex align-items-center gap-1"><Sun size={14} /> {exp.bestTime}</span>
              </div>
            </div>
            <div className="d-flex gap-2">
              <button type="button" onClick={() => setTripOpen(true)} className="btn btn-forest btn-sm px-3 d-inline-flex align-items-center gap-1">
                <CalendarPlus size={15} /> Add to Trip
              </button>
              <button type="button" onClick={handleSave} className="btn btn-outline-ink btn-sm px-3 d-inline-flex align-items-center gap-1">
                <Heart size={15} fill={saved ? '#dc2626' : 'none'} color={saved ? '#dc2626' : '#111113'} /> {saved ? 'Saved' : 'Save'}
              </button>
            </div>
          </div>
        </div>
      </div>

      <div className="row g-4 mb-5">
        <div className="col-md-8">
          <div className="et-card p-4 h-100">
            <h4 className="font-display fw-bold h5 mb-2">What to Expect</h4>
            <p className="text-muted lh-lg mb-3">{exp.description}</p>
            <h5 className="font-display fw-semibold h6 mb-1">Practical Information</h5>
            <p className="text-muted small mb-0">{exp.practicalInfo}</p>
          </div>
        </div>
        <div className="col-md-4">
          <div className="et-card p-4 h-100">
            <h5 className="font-display fw-bold h6 mb-3">Location Link</h5>
            {parentDest ? (
              <>
                <p className="small text-muted mb-3">Explore visitor hours, history, and stays near {parentDest.name}.</p>
                <Link to={`/destinations/${parentDest.id}`} className="btn btn-outline-ink btn-sm w-100">
                  View {parentDest.name}
                </Link>
              </>
            ) : (
              <p className="small text-muted mb-0">{exp.locationLabel}</p>
            )}
          </div>
        </div>
      </div>

      <ReviewsSection contentType="EXPERIENCE" contentId={exp.id} />

      {related.length > 0 && (
        <div>
          <h3 className="font-display fw-bold h4 mb-3">Related Experiences</h3>
          <div className="row g-4">
            {related.map((item) => (
              <div key={item.id} className="col-12 col-md-4">
                <ExperienceCard experience={item} />
              </div>
            ))}
          </div>
        </div>
      )}

      <AddToTripModal isOpen={tripOpen} onClose={() => setTripOpen(false)} kind="experience" itemId={exp.id} itemTitle={exp.title} />
    </div>
  );
}
