package com.popflow.popflow.presentation.reservation.controller;

import com.popflow.popflow.application.reservation.ReservationService;
import com.popflow.popflow.global.response.ApiResponse;
import com.popflow.popflow.global.response.ResponseCode;
import com.popflow.popflow.presentation.reservation.docs.ReservationApiDocs;
import com.popflow.popflow.presentation.reservation.dto.ReservationCreateRequestDto;
import com.popflow.popflow.presentation.reservation.dto.ReservationCreateResponseDto;
import com.popflow.popflow.presentation.reservation.dto.ReservationDetailResponseDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class ReservationController implements ReservationApiDocs {

    private final ReservationService reservationService;

    // 예약
    @PostMapping("/reservations")
    public ResponseEntity<ApiResponse<ReservationCreateResponseDto>> createReservation(
            @Valid @RequestBody ReservationCreateRequestDto request
    ) {
        ReservationCreateResponseDto reservation =
                reservationService.createReservation(request);

        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(
                        ApiResponse.success(
                                ResponseCode.SUCCESS,
                                "예약 요청이 접수되었습니다.",
                                reservation
                        )
                );
    }

    // 상세 조회
    @GetMapping("/reservations/{reservationId}")
    public ResponseEntity<ApiResponse<ReservationDetailResponseDto>> findReservation(
            @PathVariable UUID reservationId
    ) {
        ReservationDetailResponseDto reservation =
                reservationService.findReservation(reservationId);

        return ResponseEntity.ok(
                ApiResponse.success(
                        ResponseCode.SUCCESS,
                        "예약 정보를 조회했습니다.",
                        reservation
                )
        );
    }

    // 유저별 예약 목록 조회
    @GetMapping("/users/{userId}/reservations")
    public ResponseEntity<ApiResponse<List<ReservationDetailResponseDto>>> findAllReservations(
            @PathVariable UUID userId
    ) {
        List<ReservationDetailResponseDto> reservations =
                reservationService.findAllReservations(userId);

        return ResponseEntity.ok(
                ApiResponse.success(
                        ResponseCode.SUCCESS,
                        "유저의 모든 예약 정보를 조회했습니다.",
                        reservations
                )
        );
    }

    // 취소
    @PatchMapping("/reservations/{reservationId}/cancel")
    public ResponseEntity<ApiResponse<Void>> cancelReservation(
            @PathVariable UUID reservationId
    ) {
        reservationService.cancelReservation(reservationId);

        return ResponseEntity.ok(
                ApiResponse.success(
                        ResponseCode.SUCCESS,
                        "예약 취소 요청이 접수되었습니다.",
                        null
                )
        );
    }
}