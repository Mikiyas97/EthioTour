# EthioTour Frontend

React + Vite web application for EthioTour.

## Tech Stack

- React 19, Vite 8, React Router 7
- Bootstrap 5 + custom theme (`src/styles/theme.css`)
- Leaflet (destination maps), Lucide icons, Oxlint

## Scripts

Run from `frontend/`:

```bash
npm install
npm run dev      # Dev server on http://localhost:5173 (proxies /api, /uploads, /images -> :8080)
npm run lint     # Run oxlint
npm run build    # Production build to dist/
npm run preview  # Preview production build
```
