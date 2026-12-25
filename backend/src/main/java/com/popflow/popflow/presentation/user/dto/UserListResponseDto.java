package com.popflow.popflow.presentation.user.dto;

import com.popflow.popflow.domain.user.entity.User;
import com.popflow.popflow.global.enums.UserRole;

import java.time.LocalDateTime;
import java.util.UUID;

public record UserListResponseDto(
        UUID userId,
        String email,
        UserRole role,
        LocalDateTime createdAt
) {

    public static UserListResponseDto from(User user) {
        return new UserListResponseDto(
                user.getUserId(),
                user.getEmail(),
                user.getRole(),
                user.getCreatedAt()
        );
    }
}