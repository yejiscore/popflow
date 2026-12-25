package com.popflow.popflow.presentation.reservation.dto;

import com.popflow.popflow.domain.event.entity.Event;
import com.popflow.popflow.domain.reservation.entity.Reservation;
import com.popflow.popflow.global.enums.ReservationStatus;

import java.util.UUID;

public record ReservationCreateResponseDto(
        UUID reservationId,
        UUID eventId,
        ReservationStatus status
) {
    public static ReservationCreateResponseDto from(
            Reservation reservation,
            Event event
    ) {
        return new ReservationCreateResponseDto(
                reservation.getReservationId(),
                event.getEventId(),
                reservation.getStatus()
        );
    }
}