package com.popflow.popflow.presentation.reservation.dto;

import com.popflow.popflow.domain.reservation.entity.Reservation;
import com.popflow.popflow.global.enums.ReservationStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record ReservationDetailResponseDto(
        UUID reservationId,
        UUID userId,
        UUID storeId,
        UUID slotId,
        Integer personCount,
        ReservationStatus status,
        LocalDateTime createdAt,
        LocalDateTime processedAt
) {
    public static ReservationDetailResponseDto from(
            Reservation reservation
    ) {
        return new ReservationDetailResponseDto(
                reservation.getReservationId(),
                reservation.getUser().getUserId(),
                reservation.getStore().getStoreId(),
                reservation.getSlot().getSlotId(),
                reservation.getPersonCount(),
                reservation.getStatus(),
                reservation.getCreatedAt(),
                reservation.getProcessedAt()
        );
    }
}