# AGENTS.md

This repository is a Spring Boot backend starter template. Keep changes simple, explicit, and production-oriented.

## Coding Conventions

- Use Java 17 and Spring Boot 3.x conventions.
- Use constructor injection with `@RequiredArgsConstructor`.
- Do not use field injection or `@Autowired`.
- Keep classes small and responsibilities clear.
- Prefer records for immutable request/response DTOs when appropriate.
- Avoid generic helper classes unless a repeated production need exists.
- Use 4 spaces, UTF-8, and LF line endings.

## Architecture Philosophy

- Use layered MVC architecture with domain separation.
- Put business domains under `com.example.template.domain`.
- Put cross-cutting concerns under `com.example.template.global`.
- Avoid hexagonal architecture, CQRS, event sourcing, excessive abstraction, and premature optimization.
- Favor readable code that another backend developer can understand quickly.

## Naming Conventions

- Controllers: `{Domain}Controller`
- Services: `{Domain}Service`
- Repositories: `{Domain}Repository`
- Entities: domain noun, singular form
- Request DTOs: `{Action}Request`
- Response DTOs: `{Action}Response`
- Exceptions: use `BusinessException` with an `ErrorCode`

## Exception Handling Rules

- Use `ErrorCode` for centralized error definitions.
- Throw `BusinessException` for expected business failures.
- Do not throw plain `RuntimeException` for business rules.
- Let `GlobalExceptionHandler` convert exceptions into `ApiResult` responses.
- Validation failures should be handled through Bean Validation annotations and `MethodArgumentNotValidException`.

## Transaction Rules

- Put transaction boundaries on service methods.
- Use `@Transactional(readOnly = true)` for queries.
- Use `@Transactional` for commands that change state.
- Do not start transactions in controllers.
- Avoid unnecessary writes inside read-only flows.

## Controller Responsibilities

- Receive HTTP requests.
- Validate request DTOs with Bean Validation.
- Delegate business work to services.
- Return `ApiResult` responses.
- Do not put business logic in controllers.

## Service Responsibilities

- Own use-case orchestration and transaction boundaries.
- Enforce business rules.
- Call repositories and domain methods.
- Throw `BusinessException` for expected failures.

## Repository Responsibilities

- Use Spring Data JPA repositories for persistence.
- Prefer derived queries or JPQL when needed.
- Avoid unnecessary native queries.
- Do not place business logic in repositories.

## Entity Responsibilities

- Use protected default constructors.
- Avoid excessive setters.
- Expose meaningful domain methods for state changes.
- Extend `BaseTimeEntity` when audit timestamps are needed.
