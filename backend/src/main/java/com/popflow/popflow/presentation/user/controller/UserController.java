package com.popflow.popflow.presentation.user.controller;

import com.popflow.popflow.application.user.UserService;
import com.popflow.popflow.global.response.ApiResponse;
import com.popflow.popflow.global.response.ResponseCode;
import com.popflow.popflow.presentation.user.docs.UserApiDocs;
import com.popflow.popflow.presentation.user.dto.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController implements UserApiDocs {

    private final UserService userService;

    // 생성
    @Override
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

    // 전체 조회
    @Override
    @GetMapping
    public ResponseEntity<ApiResponse<List<UserListResponseDto>>> findAllUsers() {
        List<UserListResponseDto> users = userService.findAllUsers();

        return ResponseEntity.ok(
                ApiResponse.success(
                        ResponseCode.SUCCESS,
                        "모든 유저 정보를 조회했습니다.",
                        users
                )
        );
    }

    // 상세 조회
    @Override
    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserDetailResponseDto>> findUser(
            @PathVariable UUID userId
    ) {
        UserDetailResponseDto user = userService.findUser(userId);

        return ResponseEntity.ok(
                ApiResponse.success(
                        ResponseCode.SUCCESS,
                        "유저 정보를 조회했습니다.",
                        user
                )
        );
    }

    // 수정
    @Override
    @PatchMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserUpdateResponseDto>> updateUser(
            @PathVariable UUID userId,
            @Valid @RequestBody UserUpdateRequestDto request
    ) {
        UserUpdateResponseDto user = userService.updateUser(userId, request);

        return ResponseEntity.ok(
                ApiResponse.success(
                        ResponseCode.SUCCESS,
                        "유저 정보가 수정되었습니다.",
                        user
                )
        );
    }

    // 삭제
    @Override
    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse<Void>> deleteUser(
            @PathVariable UUID userId
    ) {
        userService.deleteUser(userId);

        return ResponseEntity.ok(
                ApiResponse.success(
                        ResponseCode.SUCCESS,
                        "회원 탈퇴가 완료되었습니다.",
                        null
                )
        );
    }
}