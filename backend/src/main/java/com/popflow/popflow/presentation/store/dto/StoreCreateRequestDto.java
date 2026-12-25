package com.popflow.popflow.presentation.store.dto;

import java.time.LocalDate;

public record StoreCreateRequestDto (
        String name,
        String description,
        String location,
        LocalDate startDate,
        LocalDate endDate
) {
}