# Spring Boot Microservices Practice

A learning project with two Spring Boot services that communicate over REST: a restaurant menu and an ordering service.

## Architecture

```
Client ──► Order Service (8082) ──REST──► Restaurant Service (8081)
                │                                  │
            order_db                         restaurant_db
```

Each service has its own database. Both databases run on one PostgreSQL container. A service never reads the other's database.

| Service | Port | Responsibility |
|---|---|---|
| `restaurant-service` | 8081 | Manages menu items |
| `order-service` | 8082 | Creates and reads orders |

## Tech stack

- Java 21, Spring Boot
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
├── restaurant-service/
└── order-service/
```

## Getting started

You need Docker with Docker Compose. From the project root:

```bash
docker compose up -d --build
docker compose ps
```

The first build can take a while because Maven downloads the dependencies.

```bash
docker compose logs order-service            # read logs
docker compose up -d --build order-service   # rebuild after a change
docker compose down                          # stop, keeping the data
```

`docker compose down -v` also deletes the database volume. `init.sql` runs only when that volume is empty.

## API

### Restaurant Service (`http://localhost:8081`)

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

### Order Service (`http://localhost:8082`)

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

When an order is created, Order Service requests the menu item from Restaurant Service, checks that it is available, and saves the order using the returned price.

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
| `SPRING_DATASOURCE_URL` | Both services |
| `SPRING_DATASOURCE_USERNAME` | Both services |
| `SPRING_DATASOURCE_PASSWORD` | Both services |
| `RESTAURANT_SERVICE_URL` | Order Service |

The database credentials in this project are for local development only.

## Run the services from an IDE

1. Start only the database: `docker compose up -d postgres`
2. Run `restaurant-service`, then `order-service`.

If the full stack is already running, first stop the two application containers to free their ports:

```bash
docker compose stop restaurant-service order-service
```

## Possible next steps

- Automated tests
- API gateway and service discovery
- Authentication with JWT
- A notification service with asynchronous messaging
