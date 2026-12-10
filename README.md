# Micro-services Module Practical Task

Java 21 + Gradle 8 + Spring Boot 3 microservices practical task with RabbitMQ, Spring Cloud OpenFeign, Docker Compose, Prometheus, Grafana, Kubernetes (`kind`), PostgreSQL, Blue-Green & Canary deployments, and multi-replica Kubernetes Prometheus service discovery.

## Services
- **`micro-sender` (`:8081`)** — `POST /notification` sends messages to RabbitMQ (`notifications` queue); exposes custom metrics (`custom_random_metric`, `notifications_sent_total`) on `/actuator/prometheus`.
- **`micro-recipient` (`:8082`)** — Spring Scheduler polls RabbitMQ every `N=5s` (1 message/call in `v2`); `GET /message` returns and removes 1 message per call; exposes `/actuator/prometheus`.
- **`micro-collector` (`:8083`)** — Spring Scheduler (`5*N=25s` in `v3`) calls `GET /message` via OpenFeign `@FeignClient`, persists messages to PostgreSQL, scaled to 3 replicas in Kubernetes; exposes `/actuator/prometheus`.
- **`micro-visualizer` (`:8084`)** — `GET /saved-messages` returns persisted messages from PostgreSQL; exposes `/actuator/prometheus`.

## Running with Docker Compose
```bash
docker compose up --build -d