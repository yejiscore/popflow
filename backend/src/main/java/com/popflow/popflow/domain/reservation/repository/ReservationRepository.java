package com.popflow.popflow.domain.reservation.repository;

import com.popflow.popflow.domain.reservation.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ReservationRepository extends JpaRepository<Reservation, UUID> {

    Optional<Reservation> findByReservationId(UUID reservationId);

    List<Reservation> findAllByUser_UserId(UUID userId);
}