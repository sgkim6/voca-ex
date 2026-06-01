# API Guidelines

## Response Format

Use `ApiResult` for controller responses.

```json
{
  "success": true,
  "data": {},
  "message": "SUCCESS"
}
```

## Validation

Use Bean Validation annotations on request DTOs:

- `@NotNull`
- `@NotBlank`
- `@Size`
- `@Email`
- `@Positive`

Validation failures are handled by `GlobalExceptionHandler`.

## Errors

Expected business errors should throw `BusinessException`.

```java
throw new BusinessException(ErrorCode.RESOURCE_NOT_FOUND);
```
