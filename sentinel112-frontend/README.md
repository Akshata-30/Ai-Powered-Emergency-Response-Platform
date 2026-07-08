# Sentinel 112 Frontend

React frontend for the Sentinel 112 emergency response analytics platform. It connects to the Spring Boot backend and provides protected dashboard views for incident management, analytics, hotspots, and AI call analysis.

## Tech Stack

- React
- Vite
- Tailwind CSS
- Axios
- React Router
- Recharts
- Leaflet / React Leaflet

## Features

- Login with JWT token storage
- Protected routes
- Dashboard summary cards
- Incident creation and status updates
- Analytics charts for type, status, priority, and station workload
- Hotspot map with OpenStreetMap tiles
- Gemini-powered AI call transcript analysis UI

## Setup

Install dependencies:

```bash
npm install
```

Start the frontend:

```bash
npm run dev
```

Frontend:

```text
http://localhost:5173
```

Make sure the backend is running on:

```text
http://localhost:8080
```

## Pages

- `/login`
- `/dashboard`
- `/incidents`
- `/analytics`
- `/hotspots`
- `/ai-analysis`
