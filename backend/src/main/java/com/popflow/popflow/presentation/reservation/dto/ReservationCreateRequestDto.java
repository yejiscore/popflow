package com.popflow.popflow.presentation.reservation.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.UUID;

public record ReservationCreateRequestDto(

        @NotNull
        UUID userId,

        @NotNull
        UUID storeId,

        @NotNull
        UUID slotId,

        @NotNull
        @Positive
        Integer personCount

) {
}