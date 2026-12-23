package com.popflow.popflow.presentation.slot.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

public record SlotUpdateRequestDto(

        @Future
        LocalDateTime startTime,

        @Future
        LocalDateTime endTime,

        @Positive
        Integer capacity

) {
}