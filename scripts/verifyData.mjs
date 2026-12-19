import assert from 'node:assert/strict';
import { initialRegions } from '../src/data/regions.js';
import { initialDestinations } from '../src/data/destinations.js';
import { initialHotels } from '../src/data/hotels.js';
import { initialExperiences, initialTourPackages, initialBookings, initialSiteContent, travelGuideSections } from '../src/data/demoSeed.js';
import { generateGuideReply } from '../src/utils/guideAssistant.js';

const regionIds = new Set(initialRegions.map((r) => r.id));
const destIds = new Set(initialDestinations.map((d) => d.id));
const hotelIds = new Set(initialHotels.map((h) => h.id));

assert.equal(initialDestinations.length, 50, 'Expected all 50 destinations from data.py');
assert.ok(initialHotels.length >= 120, 'Expected deduplicated hotels');

for (const d of initialDestinations) {
  assert.ok(d.name && d.backgroundHistory && d.culturalNote && d.safetyGuideline, `Missing core field on ${d.id}`);
  assert.ok(regionIds.has(d.regionId), `Invalid regionId on ${d.id}`);
  assert.ok(d.categories.length > 0, `Missing categories on ${d.id}`);
}

for (const h of initialHotels) {
  assert.ok(h.rooms.length > 0, `Missing sample rooms on ${h.id}`);
  for (const dId of h.destinationIds) {
    assert.ok(destIds.has(dId), `Hotel ${h.id} links unknown destination ${dId}`);
  }
}

for (const t of initialTourPackages) {
  assert.ok(t.pricePerPersonEtb > 0, `Invalid tour price on ${t.id}`);
  assert.ok(t.itinerary.length > 0, `Missing itinerary on ${t.id}`);
  for (const dId of t.destinationIds) {
    assert.ok(destIds.has(dId), `Tour ${t.id} links unknown destination ${dId}`);
  }
}

for (const e of initialExperiences) {
  assert.ok(destIds.has(e.destinationId), `Experience ${e.id} links unknown destination ${e.destinationId}`);
}

for (const dId of initialSiteContent.featuredDestinationIds) {
  assert.ok(destIds.has(dId), `Featured destination ${dId} missing`);
}
for (const hId of initialSiteContent.featuredHotelIds) {
  assert.ok(hotelIds.has(hId), `Featured hotel ${hId} missing`);
}

assert.ok(initialBookings.length >= 3, 'Expected initial demo bookings');

const lalibelaReply = generateGuideReply('Tell me about Lalibela', {
  destinations: initialDestinations,
  regions: initialRegions,
  tours: initialTourPackages,
  travelGuideSections,
});
assert.ok(lalibelaReply.text.includes('Lalibela'), 'Expected Lalibela details in guide reply');
assert.ok(lalibelaReply.links.some((l) => l.to === '/destinations/lalibela'), 'Expected Lalibela route link');

const timeReply = generateGuideReply('How does Ethiopian Local Time work?', {
  destinations: initialDestinations,
  regions: initialRegions,
  tours: initialTourPackages,
  travelGuideSections,
});
assert.ok(timeReply.text.includes('7:00 AM'), 'Expected Ethiopian Local Time explanation');

console.log(`Verified: ${initialDestinations.length} destinations, ${initialHotels.length} hotels, ${initialTourPackages.length} tours, ${initialExperiences.length} experiences.`);
