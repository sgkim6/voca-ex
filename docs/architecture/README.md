# Architecture

This template uses layered MVC with domain separation.

## Layers

- Controller: HTTP boundary, request validation, response formatting.
- Service: use-case orchestration, transaction boundary, business rules.
- Repository: persistence access through Spring Data JPA.
- Entity: domain state and meaningful state-changing methods.

## Global Package

The `global` package contains reusable infrastructure:

- `response`: unified API response contract.
- `exception`: error codes, business exception, and global exception handling.
- `common`: base classes such as JPA audit entities.
- `config`: framework configuration.
- `util`: small, proven utilities only when needed.

## Domain Package

Business domains should live under `domain/{domain-name}`. This template intentionally does not include sample business domains so new projects start clean.
