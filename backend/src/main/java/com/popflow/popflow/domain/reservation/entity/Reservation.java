package com.popflow.popflow.domain.reservation.entity;

import com.popflow.popflow.domain.slot.entity.Slot;
import com.popflow.popflow.domain.store.entity.Store;
import com.popflow.popflow.domain.user.entity.User;
import com.popflow.popflow.global.entity.BaseEntity;
import com.popflow.popflow.global.enums.ReservationStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "reservations")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Reservation extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID reservationId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "store_id", nullable = false)
    private Store store;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "slot_id", nullable = false)
    private Slot slot;

    @Column(nullable = false)
    private Integer personCount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ReservationStatus status;

    private LocalDateTime processedAt;

    public Reservation(
            User user,
            Store store,
            Slot slot,
            Integer personCount
    ) {
        this.user = user;
        this.store = store;
        this.slot = slot;
        this.personCount = personCount;
        this.status = ReservationStatus.PROCESSING;
    }

    // 예약 확정
    public void confirm() {
        this.status = ReservationStatus.CONFIRMED;
        this.processedAt = LocalDateTime.now();
    }

    // 예약 거절
    public void reject() {
        this.status = ReservationStatus.REJECTED;
        this.processedAt = LocalDateTime.now();
    }

    // 예약 취소 완료
    public void completeCancel() {
        this.status = ReservationStatus.CANCELLED;
        this.processedAt = LocalDateTime.now();
    }

    public void requestCancel() {
        this.status = ReservationStatus.CANCEL_PROCESSING;
    }
}