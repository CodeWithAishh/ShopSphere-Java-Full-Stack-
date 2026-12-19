# ShopSphere — E-commerce Order Management

A full-stack learning project with a Spring Boot + MySQL backend, with a React/Vite storefront.

## Features

- Product CRUD and category CRUD REST APIs
- Registration and login with BCrypt password hashing
- Request validation and structured error responses
- React storefront with search, category filters, cart, sign-in/register forms, order history UI
- Order placement API with stock checks, totals, and order-item persistence
- MySQL configuration through environment variables

## Important security note

This is a **learning/demo project**, not production-ready. The current login endpoint validates credentials but does **not** issue a JWT/session, and most catalogue/order routes are unauthenticated. Both development servers bind to loopback by default, and the raw user CRUD routes are denied. Order endpoints accept a user ID from the request and are not authenticated. Do not expose this app publicly or use real customer data/payments until authentication/authorization, ownership checks, payment processing, and production security are implemented.

## Requirements

- Java 17 or compatible version supported by the project's Spring Boot parent
- MySQL running locally
- Node.js 20+ and npm (for frontend)
- Maven wrapper (`./mvnw`; first run needs internet access to download Maven/dependencies)

## 1. Create the database

In MySQL:

```sql
CREATE DATABASE ecommerce_order_management;
```

Set your database settings in the terminal before starting the backend. Do not commit your real password to Git:

```bash
export DB_URL='jdbc:mysql://localhost:3306/ecommerce_order_management'
export DB_USERNAME='root'
export DB_PASSWORD='YOUR_MYSQL_PASSWORD'
```

If your database already exists, Hibernate uses `ddl-auto=update` and should preserve existing tables/data, but always back up important data before running schema changes.

## 2. Run the backend

From this project root:

```bash
./mvnw spring-boot:run
```

Backend base URL: `http://localhost:8080/api`

## 3. Run the frontend

Open a second terminal:

```bash
cd frontend
npm install
npm run dev
```

Open the Vite URL shown in the terminal (usually `http://localhost:5173`). The UI calls `http://localhost:8080/api` by default. To override it, create `frontend/.env` with `VITE_API_URL=http://localhost:8080/api`.

If the database/API is unavailable, the storefront displays sample products for layout preview. Sample/demo products cannot be checked out; real products returned by the backend are required to place an order.

## Main API routes

| Method | Route | Purpose |
|---|---|---|
| POST | `/api/auth/register` | Register a user |
| POST | `/api/auth/login` | Validate login credentials |
| GET | `/api/products` | List products |
| GET | `/api/products/{id}` | Get a product |
| POST | `/api/products` | Create a product |
| PUT | `/api/products/{id}` | Update a product |
| DELETE | `/api/products/{id}` | Delete a product |
| GET | `/api/categories` | List categories |
| GET | `/api/categories/{id}` | Get a category |
| POST | `/api/categories` | Create a category |
| PUT | `/api/categories/{id}` | Update a category |
| DELETE | `/api/categories/{id}` | Delete a category |
| POST | `/api/orders` | Place an order with userId and items |
| GET | `/api/orders/user/{userId}` | List orders for a user |

### Place-order example

Use a real registered user ID and a real product ID from your database:

```json
{
  "userId": 3,
  "items": [
    { "productId": 1, "quantity": 2 }
  ]
}
```

The API checks product stock, decreases stock, saves the order and returns `201 Created`. Do not use the sample UI products (their IDs are demo strings) for order placement.

## Quick verification

1. `GET http://localhost:8080/api/products` should return `200 OK`.
2. `GET http://localhost:8080/api/categories` should return `200 OK`.
3. Register using `POST /api/auth/register` with `name`, `email`, and a password of at least 8 characters and no more than 72 UTF-8 bytes.
4. Login with `POST /api/auth/login` using that email and password; expected `200 OK`.
5. Use a real user ID and product ID to test `POST /api/orders`.

## Testing and development

Run the backend tests with a disposable local MySQL database (see [CONTRIBUTING.md](CONTRIBUTING.md)), not with a database containing important records.

```sh
./mvnw test
cd frontend
npm install
npm run build
```

The service tests cover password hashing, duplicate registration, invalid credentials, order totals and stock validation. The application context and raw-user-route security integration tests require MySQL. The [first GitHub Actions run](https://github.com/CodeWithAishh/ShopSphere-Java-Full-Stack-/actions/runs/50437422829) passed on 19 December 2026: eight backend tests, zero failures/errors/skips, and a successful React production build. Full end-to-end browser testing and production readiness remain unverified.

### Architecture

```mermaid
flowchart LR
    UI[React / Vite storefront] -->|JSON over HTTP| API[Spring MVC controllers]
    API --> S[Service layer]
    S --> R[Spring Data JPA repositories]
    R --> DB[(MySQL)]
```

See [SECURITY.md](SECURITY.md) for safe local usage and known risks. See [CONTRIBUTING.md](CONTRIBUTING.md) for how to report bugs and submit changes.

## Known limitations / next improvements

- Implement JWT or secure session authentication and role-based authorization.
- Enforce order ownership on order-history endpoints.
- Add automated integration tests and test against a disposable MySQL database.
- Add product image URLs, pagination, currency-safe `BigDecimal` pricing, payment integration, and admin screens.
- Add real persistent cart APIs; the current cart is held in the browser while the page is open.


## ShopSphere storefront
The React/Vite storefront uses a warm ivory visual theme and product photos selected by product name. Sphere AI is a rule-based catalogue search assistant, not an external generative AI integration. Product images load from Unsplash at runtime and therefore require an internet connection. The storefront can display demo products if the API is unavailable; demo products cannot be checked out.

## License

Project code is available under the [MIT License](LICENSE). Third-party dependencies, Maven wrapper scripts and externally hosted images retain their respective licenses and terms. No externally hosted images are distributed by this repository.
