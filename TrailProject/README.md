# Product Catalog API

A Spring Boot REST API for managing products and inventory quantities. It uses Spring Data JPA with PostgreSQL for normal operation. An optional H2 profile supports a local demonstration.

## Features

- Create, list, retrieve, update and delete products
- Validate product names, quantities and prices
- Return HTTP 400 for invalid input and 404 for missing products
- Store prices as decimal values
- Run integration tests against an isolated H2 database

## Requirements

Java 17 and Maven 3.9 or the included Maven wrapper are required for local builds. PostgreSQL is required for the default profile. Docker and Docker Compose can run both services.

## Run locally with PostgreSQL

Create a database named `product_catalog` and a database user with access to it. From the `TrailProject` directory, set the connection values in PowerShell.

```powershell
$env:DATABASE_URL = "jdbc:postgresql://localhost:5432/product_catalog"
$env:DATABASE_USERNAME = "your_user"
$env:DATABASE_PASSWORD = "your_password"
.\mvnw.cmd spring-boot:run
```

The API listens on port 8080. Set `PORT` to change it. The default JDBC URL and username can be overridden with the environment variables above.

## Local demonstration

For a quick demonstration without PostgreSQL:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=demo"
```

The demo uses an in-memory H2 database. Products are cleared when the application stops. The H2 profile is intended for local use.

## Test in Swagger UI

Start the application from this directory with the local demo database

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=demo"
```

Keep PowerShell open and visit http://localhost:8080/swagger-ui/index.html .
Expand **Products**, select an endpoint, click **Try it out**, enter any required values, then click **Execute**.

For POST /api/products, use

```json
{"name":"Keyboard","quantity":5,"price":49.99}
```

Copy the returned `id` to test GET, PUT and DELETE. The OpenAPI JSON is at http://localhost:8080/v3/api-docs .

Press Ctrl+C in the application terminal before running a clean build. A running executable JAR can lock files in `target` on Windows. If port 8080 is already in use, set `$env:PORT = "8081"` before starting and use port 8081 in the browser.
## Tests and packaging

```powershell
.\mvnw.cmd test
.\mvnw.cmd clean package
java -jar target/product-catalog-api-1.0.0.jar --spring.profiles.active=demo
```

Tests use an in-memory H2 database. They cover the product lifecycle, validation and missing records. PostgreSQL and Docker are not exercised by these tests.

## Container deployment

Copy `.env.example` to `.env` and replace the example password with a strong unique value. Then run:

```powershell
Copy-Item .env.example .env
# Edit .env before starting
docker compose up --build -d
docker compose logs -f api
```

The API is available at `http://localhost:8080`. The database is accessible only inside the Compose network and its data persists in the named volume. Stop the services with `docker compose down`. Removing the volume also removes stored products.

For a hosted deployment, build the Dockerfile on your chosen container host and provision a PostgreSQL database. Set `DATABASE_URL` to a PostgreSQL JDBC URL, `DATABASE_USERNAME` and `DATABASE_PASSWORD` to the database credentials, and `PORT` to the host's assigned port. Use the host's secret manager for credentials. Configure HTTPS at the host or reverse proxy. The Compose file binds the API to localhost for local use.

Local development allows unauthenticated requests by default. Set API_AUTH_ENABLED=true, API_USERNAME and API_PASSWORD to require HTTP Basic authentication for product operations. Use HTTPS when hosting. The Render Blueprint enables authentication and generates a password. The default `DDL_AUTO=update` is suitable for development and initial setup. For production, introduce reviewed database migrations and set `DDL_AUTO=validate` after applying them. Back up existing data before schema changes.

## Deploy on Render

The included `render.yaml` defines a Docker web service and PostgreSQL database. This is a small portfolio demo configuration. The free PostgreSQL instance expires after 30 days, and free web services can sleep. Review the plans in the Render dashboard before creating resources.

1. Push the repository with `render.yaml` at the repository root and the application files in `TrailProject/`. Exclude `.env`, `data/`, `target/` and `.m2-repository/`.
2. In the Render dashboard, choose **New Blueprint**, connect the repository and review the resources before applying.
3. After the deploy succeeds, open the web service's HTTPS URL and append `/swagger-ui/index.html`.
4. In the service's **Environment** settings, find `API_USERNAME` and the generated `API_PASSWORD`. In Swagger, click **Authorize**, enter those credentials under `basicAuth`, and authorize.
5. Test a product with POST and GET. The hosted API requires these credentials for product operations. Keep the password private.

The Blueprint has not been deployed from this workspace. For a long-lived deployment, choose a persistent database plan, add reviewed migrations and backups, and replace shared demo credentials with appropriate user authentication and authorization.
## API reference

| Method | Path | Response |
| --- | --- | --- |
| POST | /api/products | 201, created product |
| GET | /api/products | 200, product list |
| GET | /api/products/{id} | 200 or 404 |
| PUT | /api/products/{id} | 200 or 404 |
| DELETE | /api/products/{id} | 204 or 404 |

POST and PUT accept JSON with a nonblank name of up to 255 characters, a nonnegative integer quantity and a nonnegative price with at most two decimal places. PUT replaces all three fields.

```json
{"name":"Keyboard","quantity":5,"price":49.99}
```

Example PowerShell requests:

```powershell
Invoke-RestMethod -Method Post -Uri http://localhost:8080/api/products -ContentType application/json -Body '{"name":"Keyboard","quantity":5,"price":49.99}'
Invoke-RestMethod -Uri http://localhost:8080/api/products
```

The original routes `/addproduct`, `/fetchall`, `/modifyproduct/{id}` and `/deleteProduct/{id}` remain available with their corresponding HTTP methods. `GET /fetch` returns a greeting.

## Project structure

- `Controller/` handles HTTP requests and validates input.
- `Service/` implements product operations and transactions.
- `Repository/` provides JPA persistence.
- `Entity/` defines the product database model.
- `src/test/` contains integration tests.

## CV description

**Product Catalog API | Java, Spring Boot, Spring Data JPA, PostgreSQL, Docker**

- Built a REST API for product and inventory management with validated CRUD endpoints and transactional persistence.
- Added integration tests for product lifecycle, invalid requests and missing records, and prepared a Docker Compose deployment with PostgreSQL.

Add your live API URL and repository link after deployment. Describe Docker deployment as completed only after verifying it on your host.

## Credential hygiene

The original configuration contained a database password. Rotate that password if it was ever used, and remove it from any published repository history. Keep real credentials in environment variables or a secret manager.
