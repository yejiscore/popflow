package com.popflow.popflow.global.response;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ResponseCode {

    // 성공
    SUCCESS("000", "성공적으로 처리됐습니다.", HttpStatus.OK),

    // 공통
    FORBIDDEN("001", "권한이 없습니다.", HttpStatus.FORBIDDEN),
    NOT_FOUND("002", "존재하지 않는 데이터입니다.", HttpStatus.NOT_FOUND),
    DUPLICATE_REQUEST("003", "중복된 요청입니다.", HttpStatus.CONFLICT),
    INTERNAL_SERVER_ERROR("999", "서버 오류가 발생했습니다.", HttpStatus.INTERNAL_SERVER_ERROR),

    // 팝업스토어
    STORE_NOT_FOUND("ST001", "팝업스토어를 찾을 수 없습니다.", HttpStatus.NOT_FOUND),
    STORE_ALREADY_EXISTS("ST002", "이미 등록된 팝업스토어입니다.", HttpStatus.CONFLICT),
    INVALID_STORE_DATE("ST003", "팝업스토어 기간이 올바르지 않습니다.", HttpStatus.BAD_REQUEST),

    // 유저
    USER_ALREADY_EXISTS("US001", "이미 등록된 유저입니다.", HttpStatus.CONFLICT),
    USER_NOT_FOUND("US002", "존재하지 않는 유저입니다.", HttpStatus.NOT_FOUND),

    // 시간 슬롯
    SLOT_NOT_FOUND("SL001", "존재하지 않는 슬롯입니다.", HttpStatus.NOT_FOUND),
    INVALID_SLOT_TIME("SL002", "슬롯 종료 시간은 시작 시간보다 늦어야 합니다.", HttpStatus.BAD_REQUEST),
    INVALID_SLOT_CAPACITY("SL003", "예약 정원은 현재 예약 인원보다 작을 수 없습니다.", HttpStatus.BAD_REQUEST),
    SLOT_CAPACITY_EXCEEDED("SL004", "예약 정원을 초과했습니다.", HttpStatus.BAD_REQUEST),
    INVALID_RESERVED_COUNT("SL005", "예약 인원 정보가 올바르지 않습니다.", HttpStatus.BAD_REQUEST),

    // 예약
    RESERVATION_NOT_FOUND("RS001", "존재하지 않는 예약입니다.", HttpStatus.NOT_FOUND),
    INVALID_RESERVATION_STATUS("RS002", "현재 예약 상태에서는 취소할 수 없습니다.", HttpStatus.BAD_REQUEST),
    INVALID_RESERVATION_SLOT("RS003", "스토어에 속하지 않는 예약 슬롯입니다.", HttpStatus.BAD_REQUEST),

    // 이벤트
    EVENT_NOT_FOUND("EV001", "존재하지 않는 이벤트입니다.", HttpStatus.NOT_FOUND),
    INVALID_EVENT_STATUS("EV002", "이벤트 상태가 올바르지 않습니다.", HttpStatus.BAD_REQUEST),
    INVALID_EVENT_TYPE("EV003", "지원하지 않는 이벤트 유형입니다.", HttpStatus.BAD_REQUEST);

    private final String code;
    private final String message;
    private final HttpStatus status;

    ResponseCode(String code, String message, HttpStatus status) {
        this.code = code;
        this.message = message;
        this.status = status;
    }
}