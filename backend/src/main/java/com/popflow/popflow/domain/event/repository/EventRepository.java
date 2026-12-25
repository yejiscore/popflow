package com.popflow.popflow.domain.event.repository;

import com.popflow.popflow.domain.event.entity.Event;
import com.popflow.popflow.global.enums.EventStatus;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface EventRepository extends JpaRepository<Event, UUID> {

    // 처리 대기 이벤트 조회
    List<Event> findTop100ByStatusOrderByCreatedAtAsc(EventStatus status);

    // 이벤트 비관적 락 조회
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT e FROM Event e WHERE e.eventId = :eventId")
    Optional<Event> findByEventIdForUpdate(
            @Param("eventId") UUID eventId
    );
}