package com.popflow.popflow.domain.slot.entity;

import com.popflow.popflow.domain.store.entity.Store;
import com.popflow.popflow.global.entity.BaseEntity;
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

    public void delete() {
        this.isDeleted = true;
    }
}