package com.popflow.popflow.domain.slot.repository;

import com.popflow.popflow.domain.slot.entity.Slot;
import org.springframework.data.jpa.repository.JpaRepository;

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
}