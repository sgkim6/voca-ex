package com.example.template.global.exception;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.template.global.response.ApiResult;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiResult<Void>> handleBusinessException(BusinessException exception) {
        ErrorCode errorCode = exception.getErrorCode();
        log.warn("Business exception occurred. code={}, message={}", errorCode.name(), exception.getMessage());
        return ResponseEntity
                .status(errorCode.getStatus())
                .body(ApiResult.failure(null, exception.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResult<List<ValidationErrorResponse>>> handleValidationException(
            MethodArgumentNotValidException exception
    ) {
        List<ValidationErrorResponse> errors = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(ValidationErrorResponse::from)
                .toList();

        return ResponseEntity
                .status(ErrorCode.INVALID_INPUT_VALUE.getStatus())
                .body(ApiResult.failure(errors, ErrorCode.INVALID_INPUT_VALUE.getMessage()));
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ApiResult<Void>> handleMethodNotSupportedException(
            HttpRequestMethodNotSupportedException exception
    ) {
        log.warn("Method not supported. method={}", exception.getMethod());
        return ResponseEntity
                .status(ErrorCode.METHOD_NOT_ALLOWED.getStatus())
                .body(ApiResult.failure(ErrorCode.METHOD_NOT_ALLOWED));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResult<Void>> handleException(Exception exception) {
        log.error("Unhandled exception occurred.", exception);
        return ResponseEntity
                .status(ErrorCode.INTERNAL_SERVER_ERROR.getStatus())
                .body(ApiResult.failure(ErrorCode.INTERNAL_SERVER_ERROR));
    }

    public record ValidationErrorResponse(
            String field,
            String rejectedValue,
            String reason
    ) {

        private static ValidationErrorResponse from(FieldError fieldError) {
            return new ValidationErrorResponse(
                    fieldError.getField(),
                    fieldError.getRejectedValue() == null ? null : fieldError.getRejectedValue().toString(),
                    fieldError.getDefaultMessage()
            );
        }
    }
}
