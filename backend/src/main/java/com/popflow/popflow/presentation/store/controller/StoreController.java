package com.popflow.popflow.presentation.store.controller;

import com.popflow.popflow.application.store.StoreService;
import com.popflow.popflow.global.response.ApiResponse;
import com.popflow.popflow.global.response.ResponseCode;
import com.popflow.popflow.presentation.store.docs.StoreApiDocs;
import com.popflow.popflow.presentation.store.dto.StoreCreateRequestDto;
import com.popflow.popflow.presentation.store.dto.StoreDetailResponseDto;
import com.popflow.popflow.presentation.store.dto.StoreListResponseDto;
import com.popflow.popflow.presentation.store.dto.StoreUpdateRequestDto;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/stores")
public class StoreController implements StoreApiDocs {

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

    // 전체 조회
    @GetMapping
    @Operation(summary = "스토어 전체 조회", description = "등록된 모든 스토어를 조회합니다.")
    public ResponseEntity<ApiResponse<List<StoreListResponseDto>>> findAllStores() {
        List<StoreListResponseDto> stores = storeService.findAllStores();

        return ResponseEntity.ok(
                ApiResponse.success(
                        ResponseCode.SUCCESS,
                        "모든 팝업스토어 정보를 조회했습니다.",
                        stores
                )
        );
    }

    // 상세 조회
    @GetMapping("/{storeId}")
    @Operation(summary = "스토어 상세 조회", description = "특정 스토어의 상세 정보를 조회합니다.")
    public ResponseEntity<ApiResponse<StoreDetailResponseDto>> findStore(
            @PathVariable UUID storeId
    ) {
        StoreDetailResponseDto store = storeService.findStore(storeId);

        return ResponseEntity.ok(
                ApiResponse.success(
                        ResponseCode.SUCCESS,
                        "팝업스토어 정보를 조회했습니다.",
                        store
                )
        );
    }

    // 수정
    @PatchMapping("/{storeId}")
    @Operation(summary = "스토어 수정", description = "팝업스토어 정보를 수정합니다.")
    public ResponseEntity<ApiResponse<Void>> updateStore(
            @PathVariable UUID storeId,
            @RequestBody StoreUpdateRequestDto request
    ) {
        storeService.updateStore(storeId, request);

        return ResponseEntity.ok(
                ApiResponse.success(
                        ResponseCode.SUCCESS,
                        "팝업스토어가 수정되었습니다.",
                        null
                )
        );
    }

    // 삭제
    @DeleteMapping("/{storeId}")
    @Operation(summary = "스토어 삭제", description = "팝업스토어를 삭제합니다.")
    public ResponseEntity<ApiResponse<Void>> deleteStore(
            @PathVariable UUID storeId
    ) {
        storeService.deleteStore(storeId);

        return ResponseEntity.ok(
                ApiResponse.success(
                        ResponseCode.SUCCESS,
                        "팝업스토어가 삭제되었습니다.",
                        null
                )
        );
    }
}