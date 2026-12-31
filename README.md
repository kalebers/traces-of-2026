# Distributed Traces of 2026

Personal year-in-review observability console: 2026 is modeled as four logical services emitting sanitized telemetry spans, with optional Snowflake analytics, Gemini SRE analysis, and Solana Devnet integrity anchors.

## Architecture

```mermaid
flowchart LR
  UI[React + Vite observability UI] --> API[Spring Boot REST API]
  API --> TEL[TelemetryRepository]
  TEL --> H2[(H2 local)]
  TEL --> SF[(Snowflake optional)]
  API --> GH[GitHub public API + local fallback]
  API --> GEM[Gemini 2.5 Flash optional]
  API --> SOL[Solana Devnet JSON-RPC]
  ANCHOR[solana-anchor CLI] --> MEMO[SPL Memo]
  MEMO --> SOL
```

## Privacy design

Only abstract milestone tags enter the work stream. `WorkEventSanitizer` rejects URLs, emails, IP addresses, internal hostnames, credentials, and company-like identifiers; it also allowlists the approved abstracted milestone vocabulary. Do not put proprietary code, internal repo names, company names, production metrics, or secrets in this repository or in API requests.

## Run locally

Requirements: Java 21, Maven 3.9+, Node 20+, npm 10+. No credentials are required for the default demo mode.

```bash
docker compose up --build
# frontend: http://localhost:5173
# backend:  http://localhost:8080
```

Without Docker:

```bash
cd backend && mvn spring-boot:run
cd frontend && npm install && npm run dev
```

Optional integrations are enabled by environment variables:

```bash
export GEMINI_API_KEY=...
export SNOWFLAKE_URL=jdbc:snowflake://...
export SNOWFLAKE_USER=...
export SNOWFLAKE_PASSWORD=...
export SNOWFLAKE_WAREHOUSE=...
export SNOWFLAKE_DB=...
export SNOWFLAKE_SCHEMA=...
```

Use `SPRING_PROFILES_ACTIVE=snowflake` for Snowflake. Without it, H2 is used and the same repository API and analytical query shapes work immediately.

## Solana Devnet anchoring

1. Export a monthly snapshot hash from `GET /api/integrity/monthly`.
2. Fund a Devnet wallet from https://faucet.solana.com.
3. Copy `solana-anchor/.env.example` to `.env`, set `ANCHOR_SECRET_KEY` to a JSON array secret key, and run:

```bash
cd solana-anchor && npm install
npm run anchor -- --input ../backend/data/anchors-input.json --month 2026-01
```

The CLI writes a Memo instruction containing the canonical SHA-256 bundle hash and prints a Solana Explorer Devnet URL. Paste the signature into the manifest returned by the backend or `backend/data/anchors.json`.

## Snowflake setup

Run [`backend/src/main/resources/schema.sql`](backend/src/main/resources/schema.sql) in the configured database. It creates the telemetry table and views for quarterly throughput, P95 focus duration, and context-switching spikes.

## API highlights

- `GET /api/traces?month=2026-01`
- `GET /api/summary`
- `GET /api/analytics/drift`
- `GET /api/ai/post-mortem?month=2026-01`
- `POST /api/ai/ask` with `{ "question": "What changed in Q3?" }`
- `GET /api/integrity/monthly`
- `GET /api/integrity/verify/2026-01`

The AI service returns a deterministic cached response when `GEMINI_API_KEY` is absent, so the UI remains fully usable offline.
