# OmniApplicato

Spring Boot project for analyzing job descriptions and generating tailored application materials.

## Tech Baseline
- Java 21
- Spring Boot 3
- Maven
- PostgreSQL
- Flyway

## Current Phase
Phase 1 bootstrap:
- Spring Boot application scaffold
- API versioning base path (`/api/v1`)
- Health endpoint: `GET /api/v1/health`
- Job description analysis contract endpoint: `POST /api/v1/job-descriptions/analyze`
- Database foundation for auth (`users` table via Flyway)

## Prerequisites
1. Install JDK 21.
2. Install Maven 3.9+.

## Run
```bash
mvn spring-boot:run
```

## Environment Variables
- `DB_URL` (default: `jdbc:postgresql://localhost:5432/omniapplicato`)
- `DB_USERNAME` (default: `postgres`)
- `DB_PASSWORD` (default: `postgres`)
- `JWT_SECRET` (set this to a long random secret)
- `JWT_ACCESS_TOKEN_EXPIRATION_MINUTES` (default: `60`)

## Sample Request
```json
{
  "jobDescriptionText": "We are looking for a Java backend engineer with 3+ years of experience in Spring Boot, REST API design, and testing practices across distributed systems."
}
```
