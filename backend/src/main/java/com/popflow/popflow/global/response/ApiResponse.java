package com.popflow.popflow.global.response;

import lombok.Builder;

@Builder
public record ApiResponse<T>(
        boolean success,
        String code,
        String message,
        T data
) {
    public static <T> ApiResponse<T> success(
            ResponseCode responseCode, String message, T data
    ) {
        return ApiResponse.<T>builder()
                .success(true)
                .code(responseCode.getCode())
                .message(message)
                .data(data)
                .build();
    }

    // 실패 응답
    public static <T> ApiResponse<T> fail(
            ResponseCode responseCode
    ) {
        return ApiResponse.<T>builder()
                .success(false)
                .code(responseCode.getCode())
                .message(responseCode.getMessage())
                .data(null)
                .build();
    }
}