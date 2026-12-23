package com.popflow.popflow.presentation.user.dto;

import com.popflow.popflow.global.enums.UserRole;
import jakarta.validation.constraints.Email;

public record UserUpdateRequestDto(
        @Email
        String email,
        String password,
        UserRole role
) {
}