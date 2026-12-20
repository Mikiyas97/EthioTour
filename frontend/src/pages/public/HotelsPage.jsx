import { useState, useMemo } from 'react';
import { Building2 } from 'lucide-react';
import { useAppData } from '../../context/AppDataContext';
import { SearchActionBar, DemoNoticeBanner, EmptyState } from '../../components/common/CommonUI';
import { HotelCard } from '../../components/cards/EntityCards';

export default function HotelsPage() {
  const { hotels, regions, destinations, loading } = useAppData();
  const [query, setQuery] = useState('');
  const [regionFilter, setRegionFilter] = useState('all');
  const [maxPrice, setMaxPrice] = useState('');

  const publishedHotels = useMemo(() => hotels.filter((h) => h.isPublished), [hotels]);

  const filtered = useMemo(() => {
    const q = query.trim().toLowerCase();
    const maxVal = maxPrice ? Number(maxPrice) : null;
    return publishedHotels.filter((h) => {
      if (regionFilter !== 'all' && h.regionId !== regionFilter && h.region.toLowerCase() !== regionFilter.toLowerCase()) {
        return false;
      }
      if (maxVal && h.minPriceEtb > maxVal) return false;
      if (q) {
        const destMatch = h.destinationIds.some((id) =>
          destinations.find((d) => d.id === id)?.name.toLowerCase().includes(q)
        );
        if (!h.name.toLowerCase().includes(q) && !h.region.toLowerCase().includes(q) && !destMatch) return false;
      }
      return true;
    });
  }, [publishedHotels, destinations, query, regionFilter, maxPrice]);

  return (
    <div className="container py-4 py-md-5 bg-white">
      <div className="mb-3">
        <h1 className="font-display fw-bold h2 mb-1">Hotels &amp; Accommodations</h1>
        <p className="text-muted small mb-0">
          {publishedHotels.length} lodges, resorts, and guesthouses with room tiers and simulated reservations.
        </p>
      </div>

      <div className="mb-4">
        <DemoNoticeBanner />
      </div>

      <div className="row g-3 mb-4">
        <div className="col-12 col-lg-6">
          <SearchActionBar value={query} onChange={setQuery} placeholder="Search hotel or nearby destination..." />
        </div>
        <div className="col-6 col-lg-3">
          <select className="form-select py-2.5" value={regionFilter} onChange={(e) => setRegionFilter(e.target.value)} aria-label="Filter by region">
            <option value="all">All Regions</option>
            {regions.map((r) => (
              <option key={r.id} value={r.id}>{r.name}</option>
            ))}
          </select>
        </div>
        <div className="col-6 col-lg-3">
          <select className="form-select py-2.5" value={maxPrice} onChange={(e) => setMaxPrice(e.target.value)} aria-label="Filter by max price">
            <option value="">Any Nightly Price</option>
            <option value="5000">Up to 5,000 ETB</option>
            <option value="10000">Up to 10,000 ETB</option>
            <option value="15000">Up to 15,000 ETB</option>
            <option value="25000">Up to 25,000 ETB</option>
          </select>
        </div>
      </div>

      <p className="small text-muted mb-3">{filtered.length} accommodation{filtered.length === 1 ? '' : 's'}</p>

      {loading && hotels.length === 0 ? (
        <div className="py-5 text-center">
          <div className="spinner-border text-success" role="status" aria-label="Loading hotels" />
        </div>
      ) : filtered.length > 0 ? (
        <div className="row g-4">
          {filtered.map((hotel) => (
            <div key={hotel.id} className="col-12 col-sm-6 col-lg-4">
              <HotelCard hotel={hotel} />
            </div>
          ))}
        </div>
      ) : (
        <EmptyState icon={Building2} title="No hotels match your criteria" description="Try broadening your budget or region filter." />
      )}
    </div>
  );
}
