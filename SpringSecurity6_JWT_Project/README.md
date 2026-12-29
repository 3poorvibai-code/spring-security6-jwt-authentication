# Spring Security 6 with JWT Token Authentication

A small Spring Boot REST API demonstrating Spring Security 6, a custom `UserDetailsService`,
BCrypt password hashing, stateless JWT bearer authentication, and JSON authentication errors.

## Technology

- Java 17
- Spring Boot 3.4.x (uses Spring Security 6)
- Maven
- Spring Data JPA and in-memory H2 database
- JJWT 0.12.6
- Postman collection included in `postman/`

## Requirements

Install a JDK 17 (or newer compatible JDK) and Maven. Check:

```bash
java -version
mvn -version
```

## Run the application

Open a terminal in the folder containing `pom.xml`, then run:

```bash
mvn spring-boot:run
```

The application starts at `http://localhost:8080`.

## Test with Postman

Import `postman/Spring_Security6_JWT.postman_collection.json`.

1. Send **1 - Register**.
2. Send **2 - Login**. The collection stores the returned JWT in `jwtToken`.
3. Send **3 - Protected user profile**. It should return HTTP 200.
4. Send **4 - Admin endpoint**. A normal USER should receive HTTP 403.

Registration example:

```json
{
  "username": "student1",
  "password": "Password123"
}
```

Login returns a response similar to:

```json
{
  "tokenType": "Bearer",
  "accessToken": "<JWT_TOKEN>",
  "expiresInSeconds": 3600
}
```

The login request automatically saves `accessToken` as the collection variable `jwtToken`.

## API endpoints

| Method | Endpoint | Access |
|---|---|---|
| POST | `/api/auth/register` | Public |
| POST | `/api/auth/login` | Public |
| GET | `/api/user/profile` | USER or ADMIN |
| GET | `/api/admin/dashboard` | ADMIN only |

## Important implementation notes

- `SecurityConfig` defines the stateless `SecurityFilterChain` and authorization rules.
- `CustomUserDetailsService` loads users from the database.
- `PasswordEncoder` uses BCrypt. Plain-text passwords are never stored.
- `JwtService` creates and verifies signed JWT tokens.
- `JwtAuthenticationFilter` extends `OncePerRequestFilter` and reads the `Authorization: Bearer <token>` header.
- `RestAuthenticationEntryPoint` returns a JSON HTTP 401 response when authentication is required.
- The H2 database is in-memory. Its data is cleared when the application stops.
- New registrations receive the `USER` role. No public API creates ADMIN accounts; this is intentional.

## Before real deployment

The JWT secret in `application.properties` is only a demo value. Replace it with a strong secret
stored outside source control (for example, an environment variable or secret manager). Use HTTPS,
review CORS/CSRF settings for your deployment, and add production-grade validation and monitoring.

## Suggested GitHub repository name

`spring-security6-jwt-authentication`

Upload the project source folders and files. Do not upload generated `target/` build output.
