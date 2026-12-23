package com.popflow.popflow.presentation.store.dto;

import com.popflow.popflow.domain.store.entity.Store;
import com.popflow.popflow.domain.store.entity.StoreStatus;
import java.time.LocalDate;
import java.util.UUID;

public record StoreListResponseDto(
        UUID storeId,
        String name,
        String description,
        String location,
        LocalDate startDate,
        LocalDate endDate,
        StoreStatus status
) {
    public static StoreListResponseDto from(Store store) {
        return new StoreListResponseDto(
                store.getStoreId(),
                store.getName(),
                store.getDescription(),
                store.getLocation(),
                store.getStartDate(),
                store.getEndDate(),
                store.getStatus()
        );
    }
}