# Parking Management System - Microservice Architecture

Parking lot management system built as a set of Spring Boot microservices. It registers vehicles,
manages parking spots (assign / release), and handles user registration and JWT authentication.

## Architecture

```mermaid
flowchart LR
    client[Client]

    subgraph infra[Infrastructure]
        registry[service-registry<br/>Eureka :8761]
        config[config-server<br/>:8888]
        files[(config/*.properties)]
    end

    gateway[api-gateway<br/>:8080]

    subgraph business[Business services]
        vehicles[vehicles-service<br/>:8090]
        parking[parking-service<br/>:8091]
        auth[auth-service<br/>:8092]
        view[view-service<br/>:8093]
    end

    subgraph mysql[MySQL]
        dbv[(vehicules)]
        dbp[(parking-spots)]
        dbu[(users)]
    end

    client --> gateway
    gateway --> vehicles
    gateway --> parking
    gateway --> auth
    gateway --> view

    vehicles <-- Feign --> parking
    view -- Feign --> parking

    vehicles --> dbv
    parking --> dbp
    auth --> dbu

    config --> files
    business -. fetch config .-> config
    business -. register .-> registry
    gateway -. register .-> registry
```

A hand-drawn version with endpoint roles is available in `Documentacion/Arquitectura.PNG`.

### Components

| Service | Port | Responsibility |
|---|---|---|
| `service-registry` | 8761 | Eureka server. Every service registers here. |
| `config-server` | 8888 | Spring Cloud Config (native profile). Serves the files in `config/` to each service by name. |
| `api-gateway` | 8080 | Single entry point. Routes `/api/v1/{vehicles,parkingSpots,auth,view}/**` to the matching service and validates JWT. |
| `vehicles-service` | 8090 | Vehicle registration and lookup. Database `vehicules`. |
| `parking-service` | 8091 | Parking spots: create, assign a vehicle, release. Database `parking-spots`. |
| `auth-service` | 8092 | User registration (`/register/user`) and login (`/authenticate`), issues JWT. Database `users`. |
| `view-service` | 8093 | Read-oriented endpoints for user and admin views. |

### How the pieces talk

- **Configuration**: business services only know the config-server URL. On startup they fetch
  `config/<service-name>.properties`, which holds their port, context path, Eureka URL and datasource.
- **Discovery**: every service registers in Eureka, so the dashboard at http://localhost:8761 shows
  what is running.
- **Service-to-service calls**: OpenFeign. `vehicles-service` and `parking-service` call each other to
  check whether a vehicle is active and to release spots; `view-service` reads parking spots.
- **Security**: `auth-service` issues a JWT; `api-gateway` and `view-service` validate it.

### Environment variables

Every host is a placeholder with a `localhost` default, so the same code runs from the IDE and from Docker.

| Variable | Default | Used by |
|---|---|---|
| `EUREKA_URL` | `http://localhost:8761/eureka` | all clients |
| `CONFIG_SERVER_URL` | `http://localhost:8888` | business services |
| `DB_HOST` / `DB_PORT` | `localhost` / `3306` | vehicles, parking, auth |
| `DB_USERNAME` / `DB_PASSWORD` | `root` / `root` | vehicles, parking, auth |
| `VEHICLES_SERVICE_URL` | `http://localhost:8090` | gateway, parking (Feign) |
| `PARKING_SERVICE_URL` | `http://localhost:8091` | gateway, vehicles and view (Feign) |
| `AUTH_SERVICE_URL` | `http://localhost:8092` | gateway |
| `VIEW_SERVICE_URL` | `http://localhost:8093` | gateway |

## Running with Docker

Requirements: Docker with Compose v2.

```bash
docker compose up -d --build
```

The compose file starts MySQL, then Eureka, then the config server, then the rest of the services.
The first build takes a few minutes because Gradle downloads its dependencies (they are cached for later builds).

- Eureka dashboard: http://localhost:8761
- API gateway: http://localhost:8080
- MySQL is exposed on host port **3307** (user `root`, password `root`) to avoid clashing with a local MySQL.

Useful commands:

```bash
docker compose ps                    # status
docker compose logs -f auth-service  # logs of one service
docker compose down                  # stop
docker compose down -v               # stop and delete the MySQL volume
```

## Running from IntelliJ

1. Open the repository root and run **Reload All Gradle Projects** (each service is its own Gradle build).
2. Have a MySQL reachable on `localhost:3306`. Set `DB_USERNAME` / `DB_PASSWORD` in the run configurations
   of vehicles, parking and auth if your credentials are not `root` / `root`.
   Alternatively run only the database from Docker: `docker compose up -d mysql` and set `DB_PORT=3307`.
3. Start in this order: `service-registry`, `config-server`, then the rest.

The Java 17 toolchain is downloaded automatically by Gradle (foojay resolver) if it is not installed.

## API documentation

- Postman collection: `Documentacion/Microservice Architecture Parking-Management-System.postman_collection.json`
- Swagger UI:
  - http://localhost:8090/api/v1/swagger-ui/index.html (vehicles)
  - http://localhost:8091/api/v1/swagger-ui/index.html (parking)
  - http://localhost:8092/api/v1/auth/swagger-ui/index.html (auth)

## Authentication flow

1. `POST /api/v1/auth/register/user` with `{"username", "password", "role"}` (`ADMIN` or `USER`).
2. `POST /api/v1/auth/authenticate` with `{"username", "password"}` returns a JWT (valid 30 minutes)
   carrying the user's roles in the `roles` claim.
3. Send `Authorization: Bearer <token>` through the gateway.

| Path (via gateway) | Access |
|---|---|
| `/api/v1/auth/**` | public |
| `/api/v1/vehicles/**` | `ADMIN` |
| `/api/v1/parkingSpots/**` | `ADMIN`, `USER` |
| `/api/v1/view/**` | any authenticated user |

Requests without a valid token are rejected with `403`.
