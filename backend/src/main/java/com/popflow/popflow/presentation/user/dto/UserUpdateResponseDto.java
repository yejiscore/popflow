package com.popflow.popflow.presentation.user.dto;

import com.popflow.popflow.domain.user.entity.User;
import com.popflow.popflow.global.enums.UserRole;

import java.util.UUID;

public record UserUpdateResponseDto(
        UUID userId,
        String email,
        UserRole role
) {
    public static UserUpdateResponseDto from(User user) {
        return new UserUpdateResponseDto(
                user.getUserId(),
                user.getEmail(),
                user.getRole()
        );
    }
}