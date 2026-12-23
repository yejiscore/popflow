package com.popflow.popflow.presentation.slot.dto;

import com.popflow.popflow.domain.slot.entity.Slot;

import java.time.LocalDateTime;
import java.util.UUID;

public record SlotUpdateResponseDto(
        UUID slotId,
        LocalDateTime startTime,
        LocalDateTime endTime,
        Integer capacity
) {
    public static SlotUpdateResponseDto from(Slot slot) {
        return new SlotUpdateResponseDto(
                slot.getSlotId(),
                slot.getStartTime(),
                slot.getEndTime(),
                slot.getCapacity()
        );
    }
}