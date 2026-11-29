# Spring Boot Microservices Practice

A learning project with two Spring Boot business services (restaurant menu and ordering), an API gateway and Eureka service discovery.

## Architecture

```
Client ──► API Gateway (8080) ──┬──► Restaurant Service (8081) ──► restaurant_db
                                │              ▲
                                │              │ REST
                                └──► Order Service (8082) ──────► order_db

Discovery Server (8761): services register here and look each other up by name
```

Restaurant Service and Order Service each have their own database, both running on one PostgreSQL container. A service never reads the other's database.

| Service | Port | Responsibility |
|---|---|---|
| `api-gateway` | 8080 | Single entry point for clients |
| `discovery-server` | 8761 | Eureka service registry |
| `restaurant-service` | 8081 | Manages menu items |
| `order-service` | 8082 | Creates and reads orders |

In Docker Compose, ports 8081 and 8082 are not published to the host.

## Tech stack

- Java 21, Spring Boot 4.2.0, Spring Cloud 2026.0.0
- Spring Cloud Gateway (Web MVC), Eureka, Spring Cloud LoadBalancer
- Spring Web (`RestClient`), Spring Data JPA, Validation
- PostgreSQL 16, Flyway
- Lombok, Maven
- Docker (multi-stage builds), Docker Compose

## Project structure

```
.
├── docker-compose.yml
├── postgres/
│   └── init.sql
├── discovery-server/
├── api-gateway/
├── restaurant-service/
└── order-service/
```

## Getting started

You need Docker with Docker Compose. From the project root:

```bash
docker compose up -d --build
docker compose ps
```

The first build can take a while because Maven downloads the dependencies. On a slow connection, build one service at a time with `docker compose build <service-name>`.

The Eureka dashboard is at `http://localhost:8761`. After startup or a service restart, discovery takes some time, so temporary 503 errors can happen.

```bash
docker compose logs order-service            # read logs
docker compose up -d --build order-service   # rebuild after a change
docker compose down                          # stop, keeping the data
```

`docker compose down -v` also deletes the database volume. `init.sql` runs only when that volume is empty.

## API

All requests go through the gateway at `http://localhost:8080`.

### Restaurant Service

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/menu-items` | Create a menu item |
| `GET` | `/menu-items` | List menu items |
| `GET` | `/menu-items/{id}` | Get one menu item |

```json
{
  "name": "Margherita Pizza",
  "description": "Tomato sauce, mozzarella and basil",
  "price": 18.500
}
```

### Order Service

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/orders` | Create an order |
| `GET` | `/api/orders/{id}` | Get one order |

```json
{
  "menuItemId": 1,
  "quantity": 3
}
```

Example response:

```json
{
  "status": 201,
  "message": "Created",
  "data": {
    "id": 1,
    "menuItemId": 1,
    "quantity": 3,
    "unitPrice": 18.500,
    "totalPrice": 55.500,
    "status": "CREATED"
  },
  "timestamp": "2026-11-29T00:32:04.975038Z"
}
```

## How the services communicate

When an order is created, Order Service finds Restaurant Service through Eureka and calls it directly, without going through the gateway. It requests the menu item, checks that it is available, and saves the order using the returned price.

| Situation when creating an order | Status |
|---|---|
| Invalid request | 400 |
| Menu item not found | 404 |
| Menu item unavailable | 409 |
| Restaurant Service unreachable, timed out or returning a 5xx error | 503 |

- The HTTP client has a 2-second connect timeout and a 3-second read timeout.
- Each order stores its unit price, so later menu changes don't affect it.
- Reading an existing order doesn't depend on Restaurant Service.

## Configuration

Docker Compose sets these environment variables to override the local defaults:

| Variable | Used by |
|---|---|
| `SPRING_DATASOURCE_URL` | Restaurant and Order services |
| `SPRING_DATASOURCE_USERNAME` | Restaurant and Order services |
| `SPRING_DATASOURCE_PASSWORD` | Restaurant and Order services |
| `EUREKA_URL` | Restaurant Service, Order Service and API Gateway |
| `EUREKA_INSTANCE_IP` | Restaurant and Order services, if their config maps it to `eureka.instance.ip-address` |

Order Service calls `http://restaurant-service` by default. The load balancer resolves that name.

The database credentials in this project are for local development only.

## Run the services from an IDE

1. Stop the application containers to free their ports:
   `docker compose stop discovery-server restaurant-service order-service api-gateway`
2. Start the database: `docker compose up -d postgres`
3. Run `discovery-server`, then `restaurant-service`, `order-service` and `api-gateway`.

## Possible next steps

- Automated tests
- Authentication with JWT
- A notification service with asynchronous messaging
