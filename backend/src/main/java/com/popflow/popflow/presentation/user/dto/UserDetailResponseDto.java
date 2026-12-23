package com.popflow.popflow.presentation.user.dto;

import com.popflow.popflow.domain.user.entity.User;
import com.popflow.popflow.global.enums.UserRole;

import java.time.LocalDateTime;
import java.util.UUID;

public record UserDetailResponseDto(
        UUID userId,
        String email,
        UserRole role,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {

    public static UserDetailResponseDto from(User user) {
        return new UserDetailResponseDto(
                user.getUserId(),
                user.getEmail(),
                user.getRole(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }
}