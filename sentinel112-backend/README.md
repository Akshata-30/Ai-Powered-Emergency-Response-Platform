# Sentinel 112 Backend

Spring Boot REST API backend for an AI-powered emergency response analytics platform. It manages 100/112 police incident data, secures workflows with JWT authentication, provides analytics and hotspot APIs, and integrates Gemini AI for emergency-call transcript analysis.

## Tech Stack

- Java 17+
- Spring Boot
- Spring Web REST APIs
- Spring Security with JWT
- Spring Data JPA / Hibernate
- PostgreSQL
- Gemini API
- Swagger / OpenAPI
- JUnit 5 and Mockito

## Features

- User registration and login with BCrypt password hashing
- JWT-based authentication
- Role-based access control for `ADMIN`, `DISPATCHER`, `OFFICER`, and `ANALYST`
- Incident creation, listing, filtering, and status updates
- Analytics APIs for incident type, status, priority, and police-station workload
- Geospatial hotspot detection using latitude and longitude
- AI call analysis for incident classification, priority detection, risk flags, and SOP actions
- Global exception handling with clean API error responses
- Swagger UI for API testing and documentation

## Setup

Create the PostgreSQL database:

```sql
CREATE DATABASE sentinel112;
```

Copy the example config:

```bash
cp src/main/resources/application-example.properties src/main/resources/application.properties
```

Update `application.properties` with your PostgreSQL password, JWT secret, and Gemini API key.

Start the backend:

```bash
./mvnw spring-boot:run
```

Backend:

```text
http://localhost:8080
```

Swagger UI:

```text
http://localhost:8080/swagger-ui/index.html
```

## Main APIs

- `POST /api/auth/register`
- `POST /api/auth/login`
- `POST /api/incidents`
- `GET /api/incidents`
- `PUT /api/incidents/{id}/status`
- `GET /api/analytics/count-by-type`
- `GET /api/analytics/station-workload`
- `GET /api/analytics/hotspots`
- `POST /api/ai/analyze-call`

## Testing

Run tests from IntelliJ or Maven:

```bash
./mvnw test
```

## Security Note

Do not commit real API keys, database passwords, or JWT secrets. Use `application-example.properties` as the public template.
