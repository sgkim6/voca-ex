# springboot-template

Production-oriented Spring Boot starter template for practical enterprise-style backend projects.

This repository focuses on a clean foundation: layered MVC, domain-based package organization, unified API responses, centralized exception handling, JPA auditing, profile-based configuration, Docker support, and lightweight documentation.

## Tech Stack

- Java 17
- Spring Boot 3.x
- Gradle
- Spring Web
- Spring Validation
- Spring Data JPA
- PostgreSQL
- Lombok
- JUnit 5

## Run Locally

Start PostgreSQL:

```bash
docker compose up -d postgres
```

Run the application:

```bash
./gradlew bootRun
```

Run tests:

```bash
./gradlew test
```

Run everything with Docker:

```bash
docker compose up --build
```

## Package Structure

```text
src/main/java/com/example/template
├── SpringbootTemplateApplication.java
├── domain
└── global
    ├── common
    ├── config
    ├── exception
    ├── response
    └── util
```

Recommended domain package shape:

```text
domain/{domain-name}
├── controller
├── service
├── repository
├── entity
└── dto
```

## Architecture Philosophy

- Use layered MVC with clear controller, service, repository, and entity responsibilities.
- Keep business code inside domain packages.
- Keep cross-cutting infrastructure inside `global`.
- Prefer explicit code over clever abstractions.
- Avoid hexagonal architecture, CQRS, event sourcing, and generic utility layers unless the project has a proven need.
- Use constructor injection through Lombok `@RequiredArgsConstructor`.
- Do not use field injection or `@Autowired`.
- Keep entities behavior-oriented with protected default constructors and meaningful domain methods.

## API Response

All successful and failed API responses should use `ApiResult`.

```json
{
  "success": true,
  "data": {},
  "message": "SUCCESS"
}
```

## Exception Handling

Use `BusinessException` with `ErrorCode` for expected business failures. Validation errors and unhandled exceptions are converted by `GlobalExceptionHandler`.

## Profiles

- `local`: local development with PostgreSQL and SQL logging.
- `prod`: production-oriented settings using environment variables.
- `test`: in-memory H2 database for tests.

Production environment variables:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`
