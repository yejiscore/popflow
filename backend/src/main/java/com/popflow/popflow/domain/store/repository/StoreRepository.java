package com.popflow.popflow.domain.store.repository;

import com.popflow.popflow.domain.store.entity.Store;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;
import java.util.List;
import java.util.Optional;

public interface StoreRepository extends JpaRepository<Store, UUID> {

    // 삭제되지 않은 스토어 전체 조회
    List<Store> findAllByIsDeletedFalse();

    // 삭제되지 않은 특정 스토어 상세 조회
    Optional<Store> findByStoreIdAndIsDeletedFalse(UUID storeId);
}