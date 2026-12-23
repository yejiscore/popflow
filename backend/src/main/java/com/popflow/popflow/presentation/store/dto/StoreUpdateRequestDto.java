package com.popflow.popflow.presentation.store.dto;

import java.time.LocalDate;

public record StoreUpdateRequestDto(
        String name,
        String description,
        String location,
        LocalDate startDate,
        LocalDate endDate
) {
}