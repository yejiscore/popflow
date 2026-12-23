package com.popflow.popflow.global.exception;

import com.popflow.popflow.global.response.ApiResponse;
import com.popflow.popflow.global.response.ResponseCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 비즈니스 예외
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiResponse<Void>> handleBusinessException(
            BusinessException e
    ) {
        ResponseCode responseCode = e.getResponseCode();

        return ResponseEntity
                .status(responseCode.getStatus())
                .body(ApiResponse.fail(responseCode));
    }

    // 예상하지 못한 서버 예외
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleException(
            Exception e
    ) {
        ResponseCode responseCode = ResponseCode.INTERNAL_SERVER_ERROR;

        return ResponseEntity
                .status(responseCode.getStatus())
                .body(ApiResponse.fail(responseCode));
    }
}