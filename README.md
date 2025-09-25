# Chat Microservices (Spring Boot 3.1.4, Java 17, Gradle 8.4, Elasticsearch 8.11.1)

Production‑ready microservices that manage chat **sessions** and **messages** with Elasticsearch as the primary datastore.

## Features
- Two microservices:
  - **sessions-service**: CRUD + favorite/rename for chat sessions
  - **messages-service**: add/list/delete chat messages with pagination
- API key auth (via `X-API-Key` header, value from environment)
- Rate limiting (Bucket4j if enabled)
- CORS config
- Centralized error handler + structured logging
- OpenAPI/Swagger UI
- Health checks (`/actuator/health`)
- Dockerfiles for each service
- `docker-compose.yml` with Elasticsearch 8.11.1 + Kibana + services
- Helm chart for Minikube (single-node Elasticsearch stateful set)
- Basic unit tests
- `.env.example` with all environment variables

---

## Quick Start (Docker Compose)

```bash
cp .env.example .env
# edit .env if you want
docker compose up --build
```

- Sessions Swagger: http://localhost:8081/swagger-ui/index.html
- Messages Swagger: http://localhost:8082/swagger-ui/index.html
- Kibana: http://localhost:5601
- Elasticsearch: http://localhost:9200
  curl -s 'http://localhost:8081/actuator/health'
  curl -s 'http://localhost:8082/actuator/health'


Ensure your requests include header: `X-API-Key: $API_KEY` (from `.env`).

---

## Helm on Minikube

```bash
minikube start
kubectl create namespace chat
helm install chat charts/chat -n chat   --set global.apiKey=my-local-key
minikube service sessions-service -n chat --url
minikube service messages-service -n chat --url
```

---

## API Overview

### Sessions Service
- `POST /api/sessions` – create `{ userId, title? }`
- `GET /api/sessions/{id}` – get
- `GET /api/sessions?userId=...` – list by user
- `PATCH /api/sessions/{id}/rename` – `{ title }`
- `PATCH /api/sessions/{id}/favorite` – `{ favorite: true|false }`
- `DELETE /api/sessions/{id}` – delete (cascades to messages via HTTP call)
- `GET /actuator/health` – health
- Swagger: `/v3/api-docs` and `/swagger-ui/index.html`

### Messages Service
- `POST /api/messages` – `{ sessionId, sender, content, context? }`
- `GET /api/messages?sessionId=...&page=0&size=20` – list with pagination
- `DELETE /api/messages/by-session/{sessionId}` – delete all in a session
- `GET /actuator/health` – health
- Swagger: `/v3/api-docs` and `/swagger-ui/index.html`

All endpoints require header `X-API-Key`.

---

## Project Layout

```
chat-microservices/
  sessions-service/
  messages-service/
  docker-compose.yml
  charts/chat/...
  .env.example
```

---

## Testing
```bash
./gradlew test
```

---

## Notes
- This repo uses Spring Data Elasticsearch. ES is run in single-node mode for local and dev.
- Rate limiting is implemented via a simple in-memory limiter and can be swapped for Redis easily.


# from the repo root (where docker-compose.yml lives)
docker compose build sessions-service messages-service
docker compose up -d sessions-service messages-service
docker compose ps

# to run the project just run the below command
docker compose up -d --build