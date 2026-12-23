package com.popflow.popflow.domain.slot.repository;

import com.popflow.popflow.domain.slot.entity.Slot;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SlotRepository extends JpaRepository<Slot, UUID> {

    List<Slot> findAllByStore_StoreIdAndIsDeletedFalse(UUID storeId);

    Optional<Slot> findBySlotIdAndIsDeletedFalse(UUID slotId);

    Optional<Slot> findBySlotIdAndStore_StoreIdAndIsDeletedFalse(
            UUID slotId,
            UUID storeId
    );

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
    SELECT s
    FROM Slot s
    WHERE s.slotId = :slotId
      AND s.store.storeId = :storeId
      AND s.isDeleted = false
    """)
    Optional<Slot> findBySlotIdAndStoreIdForUpdate(
            @Param("slotId") UUID slotId,
            @Param("storeId") UUID storeId
    );
}