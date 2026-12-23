package com.popflow.popflow.presentation.store.controller;

import com.popflow.popflow.application.store.StoreService;
import com.popflow.popflow.global.response.ApiResponse;
import com.popflow.popflow.global.response.ResponseCode;
import com.popflow.popflow.presentation.store.dto.StoreCreateRequestDto;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/stores")
public class StoreController {

    private final StoreService storeService;

    // 팝업스토어 등록
    @PostMapping
    @Operation(summary = "팝업스토어 등록", description = "새로운 팝업스토어를 등록합니다.")
    public ApiResponse<UUID> createStore(
            @RequestBody StoreCreateRequestDto request
    ) {
        UUID storeId = storeService.createStore(request);

        return ApiResponse.success(
                ResponseCode.SUCCESS,
                "팝업스토어가 등록되었습니다.",
                storeId
        );
    }
}