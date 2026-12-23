package com.popflow.popflow.presentation.user.controller;

import com.popflow.popflow.application.user.UserService;
import com.popflow.popflow.global.response.ApiResponse;
import com.popflow.popflow.global.response.ResponseCode;
import com.popflow.popflow.presentation.user.dto.UserCreateRequestDto;
import com.popflow.popflow.presentation.user.dto.UserCreateResponseDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // 생성
    @PostMapping
    public ResponseEntity<ApiResponse<UserCreateResponseDto>> createUser(
            @Valid @RequestBody UserCreateRequestDto request
    ) {
        UserCreateResponseDto user = userService.createUser(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.success(
                        ResponseCode.SUCCESS,
                        "회원이 생성되었습니다.",
                        user
                )
        );
    }
}