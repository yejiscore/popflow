package com.popflow.popflow.global.enums;

public enum ReservationStatus {
    PROCESSING,        // 예약 처리 중
    CONFIRMED,         // 예약 확정
    REJECTED,          // 예약 거절
    CANCEL_PROCESSING, // 예약 취소 처리 중
    CANCELLED          // 예약 취소 완료
}