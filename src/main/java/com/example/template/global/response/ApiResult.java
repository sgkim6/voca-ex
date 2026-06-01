package com.example.template.global.response;

import com.example.template.global.exception.ErrorCode;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResult<T>(
        boolean success,
        T data,
        String message
) {

    private static final String SUCCESS_MESSAGE = "SUCCESS";

    public static <T> ApiResult<T> success(T data) {
        return new ApiResult<>(true, data, SUCCESS_MESSAGE);
    }

    public static ApiResult<Void> successWithoutData() {
        return new ApiResult<>(true, null, SUCCESS_MESSAGE);
    }

    public static ApiResult<Void> failure(ErrorCode errorCode) {
        return new ApiResult<>(false, null, errorCode.getMessage());
    }

    public static <T> ApiResult<T> failure(T data, String message) {
        return new ApiResult<>(false, data, message);
    }
}
