package com.popflow.popflow.domain.slot.entity;

import com.popflow.popflow.domain.store.entity.Store;
import com.popflow.popflow.global.entity.BaseEntity;
import com.popflow.popflow.global.exception.BusinessException;
import com.popflow.popflow.global.response.ResponseCode;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "slots")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Slot extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID slotId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "store_id", nullable = false)
    private Store store;

    @Column(nullable = false)
    private LocalDateTime startTime;

    @Column(nullable = false)
    private LocalDateTime endTime;

    @Column(nullable = false)
    private Integer capacity;

    @Column(nullable = false)
    private Integer reservedCount = 0;

    @Column(nullable = false)
    private boolean isDeleted = false;

    @Builder
    public Slot(
            Store store,
            LocalDateTime startTime,
            LocalDateTime endTime,
            Integer capacity
    ) {
        this.store = store;
        this.startTime = startTime;
        this.endTime = endTime;
        this.capacity = capacity;
        this.reservedCount = 0;
        this.isDeleted = false;
    }

    public void update(
            LocalDateTime startTime,
            LocalDateTime endTime,
            Integer capacity
    ) {
        if (startTime != null) {
            this.startTime = startTime;
        }

        if (endTime != null) {
            this.endTime = endTime;
        }

        if (capacity != null) {
            this.capacity = capacity;
        }
    }

    // 예약 인원 추가
    public void reserve(Integer personCount) {
        if (personCount == null || personCount <= 0) {
            throw new BusinessException(ResponseCode.INVALID_RESERVED_COUNT);
        }

        if (this.reservedCount + personCount > this.capacity) {
            throw new BusinessException(ResponseCode.SLOT_CAPACITY_EXCEEDED);
        }

        this.reservedCount += personCount;
    }

    // 예약 인원 차감
    public void release(Integer personCount) {
        if (personCount == null || personCount <= 0
                || this.reservedCount < personCount) {
            throw new BusinessException(ResponseCode.INVALID_RESERVED_COUNT);
        }

        this.reservedCount -= personCount;
    }

    public void delete() {
        this.isDeleted = true;
    }
}