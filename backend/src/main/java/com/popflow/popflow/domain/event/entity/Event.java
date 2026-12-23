package com.popflow.popflow.domain.event.entity;

import com.popflow.popflow.domain.reservation.entity.Reservation;
import com.popflow.popflow.global.entity.BaseEntity;
import com.popflow.popflow.global.enums.EventStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "events")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Event extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID eventId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reservation_id", nullable = false)
    private Reservation reservation;

    @Column(nullable = false, length = 50)
    private String eventType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private EventStatus status;

    @Column(nullable = false)
    private Integer retryCount = 0;

    @Column(length = 1000)
    private String errorMessage;

    private LocalDateTime processedAt;

    public Event(Reservation reservation, String eventType) {
        this.reservation = reservation;
        this.eventType = eventType;
        this.status = EventStatus.PENDING;
        this.retryCount = 0;
    }
}