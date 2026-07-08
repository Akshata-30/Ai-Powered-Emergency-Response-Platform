# Sentinel 112: AI-Powered Emergency Response Analytics Platform

Sentinel 112 is a full-stack emergency response analytics platform for 100/112 police call data. It helps manage incidents, analyze crime trends, detect geospatial hotspots, and classify emergency-call transcripts using Gemini AI.

## Project Structure

```text
sentinel112-backend/      Spring Boot backend
sentinel112-frontend/     React frontend
```

Current local folders:

```text
/Users/akshata/Downloads/sentinel112
/Users/akshata/Desktop/FrontEnd/sentinel112-frontend
```

## Tech Stack

- Backend: Java, Spring Boot, Spring Security, JWT, Spring Data JPA
- Database: PostgreSQL
- AI: Gemini API
- Frontend: React, Vite, Tailwind CSS
- Charts: Recharts
- Maps: Leaflet, OpenStreetMap
- Testing: JUnit 5, Mockito
- Documentation: Swagger / OpenAPI

## Core Features

- Secure login and registration with JWT authentication
- Role-based workflows for admin, dispatcher, officer, and analyst users
- Incident creation, tracking, filtering, and status updates
- Crime trend analytics by type, status, priority, and police station
- Hotspot detection using latitude and longitude
- AI-based emergency call transcript classification
- Risk flags and SOP action recommendations
- Swagger API documentation
- JUnit-tested backend services

## Resume Highlight

Built a full-stack AI-powered emergency response analytics platform using Java, Spring Boot, PostgreSQL, Spring Security JWT, React, Gemini API, Recharts, and Leaflet, enabling secure 100/112 incident management, role-based workflows, crime trend analytics, geospatial hotspot mapping, AI-based call transcript classification, SOP recommendations, Swagger API documentation, and JUnit-tested backend services.

## Screenshots

### Login

![Login](screenshots/01-login.png)

### Dashboard

![Dashboard](screenshots/02-dashboard.png)

### Incident Management

![Incident Management](screenshots/03-incident-management.png)

### Analytics

![Analytics](screenshots/04-analytics.png)

### Hotspot Map

![Hotspot Map](screenshots/05-hotspot-map.png)

### AI Call Analysis

![AI Call Analysis](screenshots/06-ai-analysis.png)

### Swagger API Documentation

![Swagger API Documentation](screenshots/07-swagger.png)

## Running Locally

Start backend:

```bash
cd /Users/akshata/Downloads/sentinel112
./mvnw spring-boot:run
```

Start frontend:

```bash
cd /Users/akshata/Desktop/FrontEnd/sentinel112-frontend
npm install
npm run dev
```

Open:

```text
http://localhost:5173
```

Swagger:

```text
http://localhost:8080/swagger-ui/index.html
```
