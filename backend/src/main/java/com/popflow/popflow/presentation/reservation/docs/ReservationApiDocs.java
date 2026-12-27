package com.popflow.popflow.presentation.reservation.docs;

import com.popflow.popflow.global.response.ApiResponse;
import com.popflow.popflow.presentation.reservation.dto.ReservationCreateRequestDto;
import com.popflow.popflow.presentation.reservation.dto.ReservationCreateResponseDto;
import com.popflow.popflow.presentation.reservation.dto.ReservationDetailResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.UUID;

public interface ReservationApiDocs {

    // 예약 생성
    @Operation(
            summary = "예약 요청",
            description = "사용자가 특정 팝업스토어의 예약 슬롯에 예약을 요청합니다. " +
                    "요청 접수 후 이벤트 처리를 통해 최종 예약 상태가 결정됩니다."
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "202",
                    description = "예약 요청 접수 성공",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": true,
                                      "code": "000",
                                      "message": "예약 요청이 접수되었습니다.",
                                      "data": {
                                        "reservationId": "550e8400-e29b-41d4-a716-446655440000",
                                        "eventId": "660e8400-e29b-41d4-a716-446655440000",
                                        "status": "PROCESSING"
                                      }
                                    }
                                    """)
                    )
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "잘못된 예약 요청",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": false,
                                      "code": "RS003",
                                      "message": "스토어에 속하지 않는 예약 슬롯입니다.",
                                      "data": null
                                    }
                                    """)
                    )
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "예약 대상 정보를 찾을 수 없음",
                    content = @Content(
                            mediaType = "application/json",
                            examples = {
                                    @ExampleObject(name = "유저 없음", value = """
                                            {
                                              "success": false,
                                              "code": "US002",
                                              "message": "존재하지 않는 유저입니다.",
                                              "data": null
                                            }
                                            """),
                                    @ExampleObject(name = "스토어 없음", value = """
                                            {
                                              "success": false,
                                              "code": "ST001",
                                              "message": "팝업스토어를 찾을 수 없습니다.",
                                              "data": null
                                            }
                                            """),
                                    @ExampleObject(name = "슬롯 없음", value = """
                                            {
                                              "success": false,
                                              "code": "SL001",
                                              "message": "존재하지 않는 슬롯입니다.",
                                              "data": null
                                            }
                                            """)
                            }
                    )
            )
    })
    ResponseEntity<ApiResponse<ReservationCreateResponseDto>> createReservation(
            @RequestBody(
                    description = "예약 요청 정보",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = ReservationCreateRequestDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                      "userId": "770e8400-e29b-41d4-a716-446655440000",
                                      "storeId": "660e8400-e29b-41d4-a716-446655440000",
                                      "slotId": "550e8400-e29b-41d4-a716-446655440000",
                                      "personCount": 2
                                    }
                                    """)
                    )
            )
            ReservationCreateRequestDto request
    );

    // 예약 상세 조회
    @Operation(
            summary = "예약 상세 조회",
            description = "예약 ID를 통해 특정 예약의 상세 정보를 조회합니다."
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "예약 상세 조회 성공",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": true,
                                      "code": "000",
                                      "message": "예약 정보를 조회했습니다.",
                                      "data": {
                                        "reservationId": "550e8400-e29b-41d4-a716-446655440000",
                                        "userId": "770e8400-e29b-41d4-a716-446655440000",
                                        "storeId": "660e8400-e29b-41d4-a716-446655440000",
                                        "slotId": "880e8400-e29b-41d4-a716-446655440000",
                                        "personCount": 2,
                                        "status": "CONFIRMED",
                                        "createdAt": "2026-12-27T10:00:00",
                                        "processedAt": "2026-12-27T10:00:05"
                                      }
                                    }
                                    """)
                    )
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "예약 정보를 찾을 수 없음",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": false,
                                      "code": "RS001",
                                      "message": "존재하지 않는 예약입니다.",
                                      "data": null
                                    }
                                    """)
                    )
            )
    })
    ResponseEntity<ApiResponse<ReservationDetailResponseDto>> findReservation(
            @Parameter(
                    name = "reservationId",
                    description = "조회할 예약 ID",
                    required = true,
                    in = ParameterIn.PATH,
                    example = "550e8400-e29b-41d4-a716-446655440000"
            )
            UUID reservationId
    );

    // 유저별 예약 목록 조회
    @Operation(
            summary = "유저별 예약 목록 조회",
            description = "특정 유저가 신청한 모든 예약 정보를 조회합니다."
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "예약 목록 조회 성공",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": true,
                                      "code": "000",
                                      "message": "유저의 모든 예약 정보를 조회했습니다.",
                                      "data": [
                                        {
                                          "reservationId": "550e8400-e29b-41d4-a716-446655440000",
                                          "userId": "770e8400-e29b-41d4-a716-446655440000",
                                          "storeId": "660e8400-e29b-41d4-a716-446655440000",
                                          "slotId": "880e8400-e29b-41d4-a716-446655440000",
                                          "personCount": 2,
                                          "status": "CONFIRMED",
                                          "createdAt": "2026-12-27T10:00:00",
                                          "processedAt": "2026-12-27T10:00:05"
                                        }
                                      ]
                                    }
                                    """)
                    )
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "유저 정보를 찾을 수 없음",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": false,
                                      "code": "US002",
                                      "message": "존재하지 않는 유저입니다.",
                                      "data": null
                                    }
                                    """)
                    )
            )
    })
    ResponseEntity<ApiResponse<List<ReservationDetailResponseDto>>> findAllReservations(
            @Parameter(
                    name = "userId",
                    description = "예약 목록을 조회할 유저 ID",
                    required = true,
                    in = ParameterIn.PATH,
                    example = "770e8400-e29b-41d4-a716-446655440000"
            )
            UUID userId
    );

    // 예약 취소
    @Operation(
            summary = "예약 취소 요청",
            description = "특정 예약의 취소를 요청합니다. 취소 가능 여부에 따라 이벤트 처리가 진행됩니다."
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "예약 취소 요청 접수 성공",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": true,
                                      "code": "000",
                                      "message": "예약 취소 요청이 접수되었습니다.",
                                      "data": null
                                    }
                                    """)
                    )
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "취소할 수 없는 예약 상태",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": false,
                                      "code": "RS002",
                                      "message": "현재 예약 상태에서는 취소할 수 없습니다.",
                                      "data": null
                                    }
                                    """)
                    )
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "예약 정보를 찾을 수 없음",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": false,
                                      "code": "RS001",
                                      "message": "존재하지 않는 예약입니다.",
                                      "data": null
                                    }
                                    """)
                    )
            )
    })
    ResponseEntity<ApiResponse<Void>> cancelReservation(
            @Parameter(
                    name = "reservationId",
                    description = "취소할 예약 ID",
                    required = true,
                    in = ParameterIn.PATH,
                    example = "550e8400-e29b-41d4-a716-446655440000"
            )
            UUID reservationId
    );
}