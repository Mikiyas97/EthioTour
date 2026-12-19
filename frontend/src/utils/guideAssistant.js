// Deterministic local Travel Guide assistant grounded in destinations, tours, and travelGuideSections

export const GUIDE_PROMPT_CHIPS = [
  'Best season to visit Ethiopia?',
  'How does Ethiopian Local Time work?',
  'Tell me about Lalibela',
  'Safety tips for Danakil Depression',
  'Recommend a tour package',
  'Cultural etiquette at sacred sites',
];

export function generateGuideReply(rawQuery, { destinations = [], regions = [], tours = [], travelGuideSections = [] }) {
  const q = (rawQuery || '').trim().toLowerCase();
  if (!q) {
    return {
      text: 'Selam! Ask me about any of our 50 Ethiopian destinations, best travel seasons, Ethiopian Local Time, transport, or tour routes.',
      links: [{ label: 'Explore 50 Destinations', to: '/destinations' }],
    };
  }

  // 1. Check direct match against any of the 50 destinations
  const matchedDest = destinations.find((d) => {
    const name = d.name.toLowerCase();
    return q.includes(name) || q.includes(d.id) || name.split(' ').some((w) => w.length > 4 && q.includes(w));
  });

  if (matchedDest) {
    const regionName = regions.find((r) => r.id === matchedDest.regionId)?.name || matchedDest.regionId;
    const isSafety = /safe|tip|wear|danger|heat|cold|altitude|warn/.test(q);
    const isCulture = /cultur|tradit|people|religion|festiv|history/.test(q);

    let text = `Here is what you should know about ${matchedDest.name} (${regionName}):\n\n`;
    if (isSafety) {
      text += `Safety & Prep: ${matchedDest.safetyGuideline}\nBest Season: ${matchedDest.bestSeason}\nHours: ${matchedDest.openingHoursDisplay}`;
    } else if (isCulture) {
      text += `${matchedDest.culturalNote}\n\nHistory: ${matchedDest.shortSummary}`;
    } else {
      text += `${matchedDest.shortSummary}\n\nCulture: ${matchedDest.culturalNote}\nPractical: Entry fee ${matchedDest.ticketPriceRaw} · Hours ${matchedDest.openingHoursDisplay} · Best season ${matchedDest.bestSeason}.`;
    }

    return {
      text,
      links: [
        { label: `Open ${matchedDest.name}`, to: `/destinations/${matchedDest.id}` },
        { label: 'Browse Nearby Hotels', to: '/hotels' },
      ],
    };
  }

  // 2. Check regional query
  const matchedRegion = regions.find((r) => q.includes(r.name.toLowerCase()) || q.includes(r.id));
  if (matchedRegion) {
    const inRegion = destinations.filter((d) => d.isPublished && d.regionId === matchedRegion.id).slice(0, 4);
    const names = inRegion.map((d) => d.name).join(', ');
    return {
      text: `${matchedRegion.name} Region: ${matchedRegion.description}\n\nTop places you can explore here include ${names || 'historic landmarks and nature parks'}.`,
      links: [{ label: `Explore ${matchedRegion.name}`, to: `/destinations?region=${matchedRegion.id}` }],
    };
  }

  // 3. Ethiopian Local Time / Calendar
  if (/time|clock|lt\b|lc\b|hour|calendar/.test(q)) {
    const sec = travelGuideSections.find((s) => s.id === 'time-calendar');
    return {
      text: sec
        ? `${sec.summary}\n\n• ${sec.points.join('\n• ')}`
        : 'Ethiopian Local Time (LT) starts counting at dawn (6:00 AM international = 12:00 / 0:00 LT, 7:00 AM = 1:00 LT).',
      links: [{ label: 'Browse Destinations', to: '/destinations' }],
    };
  }

  // 4. Seasons / Weather
  if (/season|weather|rain|month|when|best time/.test(q)) {
    const sec = travelGuideSections.find((s) => s.id === 'seasons');
    return {
      text: sec
        ? `${sec.summary}\n\n• ${sec.points.join('\n• ')}`
        : 'October through May is Ethiopia’s dry highland season, while November–February is best for Afar and the Danakil Depression.',
      links: [{ label: 'View Tour Circuits', to: '/tours' }],
    };
  }

  // 5. Transport / Getting around
  if (/transport|flight|bus|train|rail|drive|4x4|car|get around/.test(q)) {
    const sec = travelGuideSections.find((s) => s.id === 'transport');
    return {
      text: sec
        ? `${sec.summary}\n\n• ${sec.points.join('\n• ')}`
        : 'Domestic flights connect Addis Ababa to major northern and southern hubs, with 4x4 vehicles recommended for Danakil, Bale, and Omo Valley.',
      links: [{ label: 'Explore Tours', to: '/tours' }],
    };
  }

  // 6. Cultural etiquette / dress / sacred sites
  if (/etiquette|dress|church|mosque|culture|respect|shoe|photo|altitude|safety/.test(q)) {
    const sec = travelGuideSections.find((s) => s.id === 'culture-etiquette');
    return {
      text: sec
        ? `${sec.summary}\n\n• ${sec.points.join('\n• ')}`
        : 'Remove shoes inside churches and mosques, dress modestly, ask before taking portraits, and hydrate carefully at highland elevations.',
      links: [{ label: 'Cultural Experiences', to: '/experiences' }],
    };
  }

  // 7. Tour recommendation / price / itinerary
  if (/tour|package|itinerary|recommend|day|trip|price|budget/.test(q)) {
    const topTours = tours.filter((t) => t.isPublished).slice(0, 3);
    const summary = topTours
      .map((t) => `• ${t.title} (${t.durationLabel}) — ${t.pricePerPersonEtb.toLocaleString()} ETB/person`)
      .join('\n');
    return {
      text: `Here are sample curated circuits you can customize or book in demonstration mode:\n\n${summary}`,
      links: [
        ...topTours.map((t) => ({ label: t.title, to: `/tours/${t.id}` })),
      ],
    };
  }

  // 8. Fallback guidance
  return {
    text: 'I can help with any of our 50 destinations (try asking about Lalibela, Simien Mountains, Danakil, Gondar, or Harar), Ethiopian Local Time, best travel seasons, transport, or curated tour packages.',
    links: [
      { label: 'Explore All 50 Destinations', to: '/destinations' },
      { label: 'Browse Tour Packages', to: '/tours' },
    ],
  };
}
