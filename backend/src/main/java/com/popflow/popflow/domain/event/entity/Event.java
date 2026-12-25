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

    // 이벤트 처리 시작
    public void process() {
        this.status = EventStatus.PROCESSING;
    }

    // 이벤트 처리 완료
    public void complete() {
        this.status = EventStatus.COMPLETED;
        this.processedAt = LocalDateTime.now();
    }

    // 이벤트 처리 실패
    public void fail(String errorMessage) {
        this.retryCount++;
        this.errorMessage = errorMessage;

        if (this.retryCount >= 3) {
            this.status = EventStatus.FAILED;
            this.processedAt = LocalDateTime.now();
        } else {
            this.status = EventStatus.PENDING;
        }
    }
}