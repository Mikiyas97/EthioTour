import { useEffect, useRef, useState } from 'react';
import L from 'leaflet';
import 'leaflet/dist/leaflet.css';
import { MapPin, Navigation } from 'lucide-react';

const DESTINATION_COORDS = {
  'entoto-natural-park': [9.0833, 38.7611],
  'national-museum-ethiopia': [9.0383, 38.7617],
  'unity-park-addis': [9.0242, 38.7636],
  'holy-trinity-cathedral-addis': [9.0308, 38.7664],
  'merkato-addis-ababa': [9.0315, 38.7405],
  'danakil-depression-dallol': [14.2417, 40.3000],
  'erta-ale-volcano': [13.6000, 40.6667],
  'awash-national-park': [8.9000, 40.0000],
  'lake-afrera': [13.2833, 40.9167],
  'lalibela-rock-hewn-churches': [12.0319, 39.0411],
  'simien-mountains-national-park': [13.2494, 38.2219],
  'gondar-fasil-ghebbi': [12.6078, 37.4697],
  'lake-tana-monasteries': [11.6833, 37.3167],
  'blue-nile-falls-tis-abay': [11.4906, 37.5875],
  'ankober-escarpment': [9.5917, 39.7333],
  'gerd-benishangul-viewpoint': [11.2150, 35.0931],
  'assosa-bamboo-highlands': [10.0667, 34.5333],
  'dabuss-river-wetlands': [10.6000, 35.1500],
  'tiya-stelae-field': [8.4358, 38.6119],
  'gurage-cultural-highlands': [8.1333, 38.1500],
  'hadiya-hosanna-hills': [7.5500, 37.8500],
  'kafira-market-dire-dawa': [9.5931, 41.8661],
  'legoda-rock-art-caves': [9.5500, 41.9667],
  'gambella-national-park': [7.8833, 34.1000],
  'baro-river-waterfront': [8.2500, 34.5833],
  'abobo-alwero-wetlands': [7.8667, 34.5500],
  'harar-jugol-walled-city': [9.3106, 42.1386],
  'arthur-rimbaud-museum-harar': [9.3114, 42.1369],
  'babile-elephant-sanctuary': [9.1333, 42.3333],
  'bale-mountains-national-park': [6.8917, 39.7500],
  'sof-omar-caves': [6.9061, 40.8442],
  'wenchi-crater-lake': [8.7889, 37.8944],
  'abijatta-shalla-lakes': [7.5333, 38.5833],
  'lake-langano': [7.5833, 38.7500],
  'jimma-abajifar-palace': [7.7097, 36.8358],
  'bichoftu-crater-lakes': [8.7522, 38.9785],
  'lake-hawassa-shoreline': [7.0500, 38.4667],
  'yirgalem-coffee-forest': [6.7500, 38.4167],
  'wondo-genet-hot-springs': [7.0833, 38.6333],
  'jigjiga-karamara-ridge': [9.3500, 42.6833],
  'erere-frankincense-valleys': [9.5667, 41.3833],
  'shabelle-river-oasis': [5.9500, 43.4500],
  'nechisar-national-park': [6.0000, 37.6500],
  'dorze-highland-village': [6.1833, 37.5667],
  'konso-cultural-landscape': [5.3333, 37.4333],
  'lower-omo-valley': [5.1667, 36.2500],
  'kaffa-biosphere-reserve': [7.2667, 36.2333],
  'omo-chebera-churchura-park': [7.0167, 36.6667],
  'bonga-natural-bridge': [7.2833, 36.2500],
  'aksum-stelae-field': [14.1297, 38.7192],
  'gheralta-rock-churches': [13.9167, 39.3500],
  'yeha-great-temple': [14.2872, 39.0192],
  'debre-damo-monastery': [14.3742, 39.2906],
};

const REGION_FALLBACK_COORDS = {
  'addis-ababa': [9.0320, 38.7469],
  afar: [11.7559, 40.9587],
  amhara: [11.5936, 37.3908],
  'benishangul-gumuz': [10.7803, 35.5658],
  'central-ethiopia': [7.9000, 38.0000],
  'dire-dawa': [9.6009, 41.8501],
  gambela: [8.2497, 34.5833],
  harari: [9.3139, 42.1182],
  oromia: [8.5414, 39.2689],
  sidama: [6.8500, 38.4500],
  somali: [9.3500, 42.8000],
  'south-ethiopia': [6.0333, 37.5500],
  'south-west-ethiopia': [7.2667, 36.2333],
  tigray: [13.4967, 39.4753],
};

const DEFAULT_COORDS = [9.145, 40.4897];

/**
 * Interactive Leaflet map displaying a destination's photo marker and white floating action card.
 */
export default function DestinationMap({ destination, regionName }) {
  const mapElRef = useRef(null);
  const mapInstanceRef = useRef(null);
  const knownCoords = DESTINATION_COORDS[destination.slug];
  const fallbackCoords = REGION_FALLBACK_COORDS[destination.regionId] || DEFAULT_COORDS;
  const [geocoded, setGeocoded] = useState({ slug: null, coords: null });

  useEffect(() => {
    if (knownCoords) return undefined;
    let active = true;
    const query = [destination.name.replace(/[()]/g, ' ').trim(), regionName, 'Ethiopia']
      .filter(Boolean)
      .join(', ');
    fetch(`https://nominatim.openstreetmap.org/search?format=json&limit=1&q=${encodeURIComponent(query)}`)
      .then((res) => (res.ok ? res.json() : []))
      .then((rows) => {
        if (active && rows?.[0]?.lat && rows?.[0]?.lon) {
          setGeocoded({ slug: destination.slug, coords: [Number(rows[0].lat), Number(rows[0].lon)] });
        }
      })
      .catch(() => {});
    return () => {
      active = false;
    };
  }, [destination.name, destination.slug, knownCoords, regionName]);

  const coords = knownCoords || (geocoded.slug === destination.slug ? geocoded.coords : null) || fallbackCoords;
  const [lat, lng] = coords;

  useEffect(() => {
    const container = mapElRef.current;
    if (!container) return undefined;

    if (mapInstanceRef.current) {
      mapInstanceRef.current.remove();
      mapInstanceRef.current = null;
    }

    const map = L.map(container, {
      center: [lat, lng],
      zoom: knownCoords ? 13 : 11,
      zoomControl: true,
      scrollWheelZoom: false,
    });
    mapInstanceRef.current = map;

    L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
      attribution: '&copy; OpenStreetMap',
      maxZoom: 19,
    }).addTo(map);

    const pinNode = document.createElement('div');
    pinNode.className = 'et-map-pin';
    const img = document.createElement('img');
    img.src = destination.imageUrl;
    img.alt = destination.name;
    pinNode.appendChild(img);

    const icon = L.divIcon({
      html: pinNode,
      className: 'et-map-pin-wrap',
      iconSize: [52, 52],
      iconAnchor: [26, 26],
    });

    L.marker([lat, lng], { icon }).addTo(map);

    return () => {
      map.remove();
      mapInstanceRef.current = null;
    };
  }, [lat, lng, destination.imageUrl, destination.name, knownCoords]);

  const openMapUrl = `https://www.openstreetmap.org/?mlat=${lat}&mlon=${lng}#map=14/${lat}/${lng}`;
  const directionsUrl = `https://www.google.com/maps/dir/?api=1&destination=${lat},${lng}`;

  return (
    <div className="et-map-shell">
      <div ref={mapElRef} className="et-map-canvas" />

      <div className="et-map-floating-card">
        <div className="min-w-0">
          <h3 className="font-display fw-bold h5 mb-1 text-dark text-truncate">{destination.name}</h3>
          <div className="small text-muted d-inline-flex align-items-center gap-1">
            <MapPin size={14} style={{ color: 'var(--et-accent)' }} />
            <span>{regionName ? `${regionName}, Ethiopia` : 'Ethiopia'}</span>
          </div>
        </div>

        <div className="d-flex align-items-center gap-2 flex-shrink-0">
          <a
            href={openMapUrl}
            target="_blank"
            rel="noopener noreferrer"
            className="btn btn-outline-ink btn-sm px-3 py-2"
          >
            Open Map
          </a>
          <a
            href={directionsUrl}
            target="_blank"
            rel="noopener noreferrer"
            className="btn btn-forest btn-sm px-3 py-2 d-inline-flex align-items-center gap-2"
          >
            <Navigation size={14} />
            Directions
          </a>
        </div>
      </div>
    </div>
  );
}
