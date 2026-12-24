import { useState, useEffect, useCallback } from 'react';
import { Link } from 'react-router-dom';
import { Star, Trash2 } from 'lucide-react';
import { api } from '../../services/api';
import { useAuth } from '../../context/AuthContext';
import { validatePositiveNumber, validateText, firstError } from '../../services/validation';

const STAR_VALUES = [1, 2, 3, 4, 5];

export default function ReviewsSection({ contentType, contentId, title = 'Traveler Reviews' }) {
  const { currentUser } = useAuth();
  const [data, setData] = useState({ averageRating: 0, reviewCount: 0, reviews: [] });
  const [rating, setRating] = useState(5);
  const [hoverRating, setHoverRating] = useState(0);
  const [comment, setComment] = useState('');
  const [submitting, setSubmitting] = useState(false);
  const [error, setError] = useState('');

  const load = useCallback(async () => {
    if (!contentId) return;
    try {
      const res = await api.get('/api/v1/reviews', { contentType, contentId }, { auth: false });
      if (res) setData(res);
    } catch {
      // Non-blocking for public detail view
    }
  }, [contentType, contentId]);

  useEffect(() => {
    load();
  }, [load]);

  const myReview = currentUser ? data.reviews.find((r) => r.userId === currentUser.id) : null;

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    const validationError = firstError([
      validatePositiveNumber(rating, 'Rating', { min: 1, max: 5, integer: true }),
      validateText(comment, 'Review comment', { max: 2000 }),
    ]);
    if (validationError) {
      setError(validationError);
      return;
    }
    setSubmitting(true);
    try {
      await api.post('/api/v1/reviews', { contentType, contentId, rating: Number(rating), comment: comment.trim() });
      setComment('');
      setRating(5);
      await load();
    } catch (err) {
      setError(err.message || 'Could not submit review.');
    } finally {
      setSubmitting(false);
    }
  };

  const handleDelete = async (reviewId) => {
    setError('');
    try {
      await api.del(`/api/v1/reviews/${reviewId}`);
      await load();
    } catch (err) {
      setError(err.message || 'Could not delete review.');
    }
  };

  const activeRating = hoverRating || rating;

  return (
    <section className="et-card p-4 mt-4">
      <div className="d-flex flex-wrap justify-content-between align-items-center gap-2 mb-3">
        <div>
          <h4 className="font-display fw-bold h5 mb-0">{title}</h4>
          <div className="small text-muted">
            {data.reviewCount > 0 ? (
              <span className="d-inline-flex align-items-center gap-1">
                <Star size={14} fill="#f5a623" color="#f5a623" />
                <strong className="text-dark">{Number(data.averageRating).toFixed(1)}</strong> · {data.reviewCount} review{data.reviewCount === 1 ? '' : 's'}
              </span>
            ) : (
              'No reviews yet — be the first to share your experience.'
            )}
          </div>
        </div>
      </div>

      {error && <div className="alert alert-danger py-2 small">{error}</div>}

      {currentUser ? (
        !myReview && (
          <form onSubmit={handleSubmit} noValidate className="border rounded-3 p-3 mb-4 bg-light">
            <div className="d-flex flex-wrap align-items-center gap-2 mb-2">
              <span className="small fw-semibold">Rating</span>
              <div
                className="d-inline-flex align-items-center gap-1"
                role="radiogroup"
                aria-label="Star rating"
                onMouseLeave={() => setHoverRating(0)}
              >
                {STAR_VALUES.map((n) => {
                  const filled = n <= activeRating;
                  return (
                    <button
                      key={n}
                      type="button"
                      disabled={submitting}
                      onMouseEnter={() => setHoverRating(n)}
                      onClick={() => setRating(n)}
                      className="btn p-0 border-0 bg-transparent d-inline-flex align-items-center"
                      aria-label={`Rate ${n} out of 5 stars`}
                      aria-pressed={rating === n}
                    >
                      <Star
                        size={20}
                        fill={filled ? '#f5a623' : 'none'}
                        color={filled ? '#f5a623' : '#adb5bd'}
                      />
                    </button>
                  );
                })}
              </div>
            </div>
            <textarea
              className="form-control form-control-sm mb-2"
              rows={2}
              placeholder="Share practical tips or highlights from your visit..."
              value={comment}
              onChange={(e) => setComment(e.target.value)}
              maxLength={2000}
              required
              disabled={submitting}
            />
            <div className="d-flex justify-content-between align-items-center">
              <button type="submit" disabled={submitting} className="btn btn-forest btn-sm px-3">
                {submitting ? 'Submitting...' : 'Submit Review'}
              </button>
              <span className="text-muted" style={{ fontSize: '0.72rem' }}>{comment.length}/2000</span>
            </div>
          </form>
        )
      ) : (
        <p className="small text-muted mb-3">
          <Link to="/login" className="fw-semibold text-decoration-none" style={{ color: 'var(--et-accent)' }}>Sign in</Link> to leave a rating and review.
        </p>
      )}

      {data.reviews.length > 0 && (
        <div className="d-flex flex-column gap-3">
          {data.reviews.map((rev) => (
            <div key={rev.id} className="border-top pt-3 d-flex justify-content-between gap-3">
              <div>
                <div className="d-flex flex-wrap align-items-center gap-2 mb-1">
                  <strong className="small">{rev.authorName}</strong>
                  <span className="d-inline-flex align-items-center gap-1" aria-label={`${rev.rating} out of 5 stars`}>
                    {STAR_VALUES.map((n) => (
                      <Star
                        key={n}
                        size={13}
                        fill={n <= rev.rating ? '#f5a623' : 'none'}
                        color={n <= rev.rating ? '#f5a623' : '#ced4da'}
                      />
                    ))}
                  </span>
                  <span className="text-muted" style={{ fontSize: '0.72rem' }}>
                    {rev.createdAt ? String(rev.createdAt).split('T')[0] : ''}
                  </span>
                </div>
                <p className="small text-muted mb-0">{rev.comment}</p>
              </div>
              {(currentUser?.id === rev.userId || currentUser?.role === 'admin') && (
                <button
                  type="button"
                  onClick={() => handleDelete(rev.id)}
                  className="btn btn-link btn-sm text-danger p-0 align-self-start"
                  aria-label="Delete review"
                >
                  <Trash2 size={14} />
                </button>
              )}
            </div>
          ))}
        </div>
      )}
    </section>
  );
}
