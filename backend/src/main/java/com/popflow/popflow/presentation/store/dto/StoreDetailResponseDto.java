package com.popflow.popflow.presentation.store.dto;

import com.popflow.popflow.domain.store.entity.Store;
import com.popflow.popflow.domain.store.entity.StoreStatus;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record StoreDetailResponseDto(
        UUID storeId,
        String name,
        String description,
        String location,
        LocalDate startDate,
        LocalDate endDate,
        StoreStatus status,
        LocalDateTime createdAt
) {
    public static StoreDetailResponseDto from(Store store) {
        return new StoreDetailResponseDto(
                store.getStoreId(),
                store.getName(),
                store.getDescription(),
                store.getLocation(),
                store.getStartDate(),
                store.getEndDate(),
                store.getStatus(),
                store.getCreatedAt()
        );
    }
}