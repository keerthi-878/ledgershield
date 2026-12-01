# LedgerShield — FinTech Transaction Risk & Review Console

A Java/Spring Boot full-stack fintech portfolio application for transaction intake, explainable risk scoring, transaction persistence and analyst review decisions.

## Features
- Spring Boot 3 / Java 17 REST API
- Spring Data JPA with H2 default and PostgreSQL driver support
- Bean Validation for transaction inputs
- Duplicate transaction reference protection
- Explainable bounded risk score using amount, velocity and location-deviation signals
- HIGH-risk transactions are routed to REVIEW; analysts can approve or reject
- React dashboard with ledger, metrics, risk badges and review actions
- JUnit tests, Docker and OpenAPI/Swagger UI

## Run locally
### Backend
```bash
cd backend
mvn spring-boot:run
```
API: http://localhost:8081/api/health
Swagger: http://localhost:8081/swagger-ui/index.html

### Frontend
```bash
cd frontend
npm install
cp .env.example .env
npm run dev
```
Open http://localhost:5173.

### Docker
From this directory: `docker compose up --build`. UI: http://localhost:8082, API: http://localhost:8081.

## Tests
```bash
cd backend
mvn test
```

## Deploy
Deploy `backend/` as a Docker service. For durable data, configure a managed PostgreSQL database and set:
- `SPRING_DATASOURCE_URL`
- `SPRING_DATASOURCE_USERNAME`
- `SPRING_DATASOURCE_PASSWORD`
- `SPRING_DATASOURCE_DRIVER=org.postgresql.Driver`

Deploy the static frontend separately after setting `VITE_API_URL` to the public API URL at build time. Configure CORS to the exact frontend origin before public deployment; update `@CrossOrigin` in `TransactionController` or replace it with environment-driven configuration for your chosen frontend domain.

## API
- `GET /api/health`
- `POST /api/transactions`
- `GET /api/transactions`
- `PATCH /api/transactions/{id}/decision?status=APPROVED|REJECTED|REVIEW`
- `GET /api/metrics`

## Important limitations
This is a portfolio demonstration, not a payment processor or production banking system. It does not connect to payment rails, implement customer authentication, KYC/AML regulatory workflows, cryptographic signing, ledger double-entry accounting, distributed idempotency, or real-time model governance. Never describe the demo rules as a validated fraud model or use them to make real financial decisions.
