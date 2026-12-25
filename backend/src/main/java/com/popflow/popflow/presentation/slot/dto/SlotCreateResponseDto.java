package com.popflow.popflow.presentation.slot.dto;

import com.popflow.popflow.domain.slot.entity.Slot;

import java.util.UUID;

public record SlotCreateResponseDto(
        UUID slotId
) {
    public static SlotCreateResponseDto from(Slot slot) {
        return new SlotCreateResponseDto(
                slot.getSlotId()
        );
    }
}