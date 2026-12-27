package com.popflow.popflow.presentation.slot.controller;

import com.popflow.popflow.application.slot.SlotService;
import com.popflow.popflow.global.response.ApiResponse;
import com.popflow.popflow.global.response.ResponseCode;
import com.popflow.popflow.presentation.slot.docs.SlotApiDocs;
import com.popflow.popflow.presentation.slot.dto.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping
public class SlotController implements SlotApiDocs {

    private final SlotService slotService;

    // 생성
    @PostMapping("/api/stores/{storeId}/slots")
    public ResponseEntity<ApiResponse<SlotCreateResponseDto>> createSlot(
            @PathVariable UUID storeId,
            @Valid @RequestBody SlotCreateRequestDto request
    ) {
        SlotCreateResponseDto slot = slotService.createSlot(storeId, request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        ApiResponse.success(
                                ResponseCode.SUCCESS,
                                "예약 슬롯이 등록되었습니다.",
                                slot
                        )
                );
    }

    // 스토어별 전체 조회
    @GetMapping("/api/stores/{storeId}/slots")
    public ResponseEntity<ApiResponse<List<SlotDetailResponseDto>>> findAllSlots(
            @PathVariable UUID storeId
    ) {
        List<SlotDetailResponseDto> slots = slotService.findAllSlots(storeId);

        return ResponseEntity.ok(
                ApiResponse.success(
                        ResponseCode.SUCCESS,
                        "스토어의 모든 예약 슬롯 정보를 조회했습니다.",
                        slots
                )
        );
    }

    // 스토어별 상세 조회
    @GetMapping("/api/slots/{slotId}")
    public ResponseEntity<ApiResponse<SlotDetailResponseDto>> findSlot(
            @PathVariable UUID slotId
    ) {
        SlotDetailResponseDto slot = slotService.findSlot(slotId);

        return ResponseEntity.ok(
                ApiResponse.success(
                        ResponseCode.SUCCESS,
                        "예약 슬롯 정보를 조회했습니다.",
                        slot
                )
        );
    }

    // 수정
    @PatchMapping("/api/slots/{slotId}")
    public ResponseEntity<ApiResponse<SlotUpdateResponseDto>> updateSlot(
            @PathVariable UUID slotId,
            @Valid @RequestBody SlotUpdateRequestDto request
    ) {
        SlotUpdateResponseDto slot = slotService.updateSlot(slotId, request);

        return ResponseEntity.ok(
                ApiResponse.success(
                        ResponseCode.SUCCESS,
                        "예약 슬롯 정보가 수정되었습니다.",
                        slot
                )
        );
    }

    // 삭제
    @DeleteMapping("/api/slots/{slotId}")
    public ResponseEntity<ApiResponse<Void>> deleteSlot(
            @PathVariable UUID slotId
    ) {
        slotService.deleteSlot(slotId);

        return ResponseEntity.ok(
                ApiResponse.success(
                        ResponseCode.SUCCESS,
                        "예약 슬롯이 삭제되었습니다.",
                        null
                )
        );
    }
}