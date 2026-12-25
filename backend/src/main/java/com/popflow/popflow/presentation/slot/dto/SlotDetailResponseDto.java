package com.popflow.popflow.presentation.slot.dto;

import com.popflow.popflow.domain.slot.entity.Slot;

import java.time.LocalDateTime;
import java.util.UUID;

public record SlotDetailResponseDto(
        UUID slotId,
        UUID storeId,
        LocalDateTime startTime,
        LocalDateTime endTime,
        Integer capacity,
        Integer reservedCount
) {
    public static SlotDetailResponseDto from(Slot slot) {
        return new SlotDetailResponseDto(
                slot.getSlotId(),
                slot.getStore().getStoreId(),
                slot.getStartTime(),
                slot.getEndTime(),
                slot.getCapacity(),
                slot.getReservedCount()
        );
    }
}