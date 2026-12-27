package com.popflow.popflow.presentation.slot.docs;

import com.popflow.popflow.global.response.ApiResponse;
import com.popflow.popflow.presentation.slot.dto.SlotCreateRequestDto;
import com.popflow.popflow.presentation.slot.dto.SlotCreateResponseDto;
import com.popflow.popflow.presentation.slot.dto.SlotDetailResponseDto;
import com.popflow.popflow.presentation.slot.dto.SlotUpdateRequestDto;
import com.popflow.popflow.presentation.slot.dto.SlotUpdateResponseDto;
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

public interface SlotApiDocs {

    // 예약 슬롯 생성
    @Operation(
            summary = "예약 슬롯 생성",
            description = "특정 팝업스토어에 예약 가능한 시간 슬롯을 생성합니다."
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "201",
                    description = "예약 슬롯 생성 성공",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": true,
                                      "code": "000",
                                      "message": "예약 슬롯이 등록되었습니다.",
                                      "data": {
                                        "slotId": "550e8400-e29b-41d4-a716-446655440000"
                                      }
                                    }
                                    """)
                    )
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "잘못된 요청 또는 유효성 검증 실패",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": false,
                                      "code": "SL002",
                                      "message": "슬롯 종료 시간은 시작 시간보다 늦어야 합니다.",
                                      "data": null
                                    }
                                    """)
                    )
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "팝업스토어를 찾을 수 없음",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": false,
                                      "code": "ST001",
                                      "message": "팝업스토어를 찾을 수 없습니다.",
                                      "data": null
                                    }
                                    """)
                    )
            )
    })
    ResponseEntity<ApiResponse<SlotCreateResponseDto>> createSlot(
            @Parameter(
                    name = "storeId",
                    description = "예약 슬롯을 생성할 팝업스토어 ID",
                    required = true,
                    in = ParameterIn.PATH,
                    example = "550e8400-e29b-41d4-a716-446655440000"
            )
            UUID storeId,

            @RequestBody(
                    description = "예약 슬롯 생성 정보",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = SlotCreateRequestDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                      "startTime": "2027-01-01T10:00:00",
                                      "endTime": "2027-01-01T12:00:00",
                                      "capacity": 20
                                    }
                                    """)
                    )
            )
            SlotCreateRequestDto request
    );

    // 스토어별 전체 조회
    @Operation(
            summary = "스토어별 예약 슬롯 전체 조회",
            description = "특정 팝업스토어에 등록된 모든 예약 슬롯을 조회합니다."
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "예약 슬롯 전체 조회 성공",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": true,
                                      "code": "000",
                                      "message": "스토어의 모든 예약 슬롯 정보를 조회했습니다.",
                                      "data": [
                                        {
                                          "slotId": "550e8400-e29b-41d4-a716-446655440000",
                                          "storeId": "660e8400-e29b-41d4-a716-446655440000",
                                          "startTime": "2027-01-01T10:00:00",
                                          "endTime": "2027-01-01T12:00:00",
                                          "capacity": 20,
                                          "reservedCount": 5
                                        }
                                      ]
                                    }
                                    """)
                    )
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "팝업스토어를 찾을 수 없음",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": false,
                                      "code": "ST001",
                                      "message": "팝업스토어를 찾을 수 없습니다.",
                                      "data": null
                                    }
                                    """)
                    )
            )
    })
    ResponseEntity<ApiResponse<List<SlotDetailResponseDto>>> findAllSlots(
            @Parameter(
                    name = "storeId",
                    description = "예약 슬롯을 조회할 팝업스토어 ID",
                    required = true,
                    in = ParameterIn.PATH,
                    example = "660e8400-e29b-41d4-a716-446655440000"
            )
            UUID storeId
    );

    // 예약 슬롯 상세 조회
    @Operation(
            summary = "예약 슬롯 상세 조회",
            description = "특정 예약 슬롯의 상세 정보를 조회합니다."
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "예약 슬롯 상세 조회 성공",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": true,
                                      "code": "000",
                                      "message": "예약 슬롯 정보를 조회했습니다.",
                                      "data": {
                                        "slotId": "550e8400-e29b-41d4-a716-446655440000",
                                        "storeId": "660e8400-e29b-41d4-a716-446655440000",
                                        "startTime": "2027-01-01T10:00:00",
                                        "endTime": "2027-01-01T12:00:00",
                                        "capacity": 20,
                                        "reservedCount": 5
                                      }
                                    }
                                    """)
                    )
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "예약 슬롯을 찾을 수 없음",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": false,
                                      "code": "SL001",
                                      "message": "존재하지 않는 슬롯입니다.",
                                      "data": null
                                    }
                                    """)
                    )
            )
    })
    ResponseEntity<ApiResponse<SlotDetailResponseDto>> findSlot(
            @Parameter(
                    name = "slotId",
                    description = "조회할 예약 슬롯 ID",
                    required = true,
                    in = ParameterIn.PATH,
                    example = "550e8400-e29b-41d4-a716-446655440000"
            )
            UUID slotId
    );

    // 예약 슬롯 수정
    @Operation(
            summary = "예약 슬롯 수정",
            description = "특정 예약 슬롯의 시간 및 예약 정원을 수정합니다."
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "예약 슬롯 수정 성공",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": true,
                                      "code": "000",
                                      "message": "예약 슬롯 정보가 수정되었습니다.",
                                      "data": {
                                        "slotId": "550e8400-e29b-41d4-a716-446655440000",
                                        "startTime": "2027-01-01T10:00:00",
                                        "endTime": "2027-01-01T12:00:00",
                                        "capacity": 30
                                      }
                                    }
                                    """)
                    )
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "잘못된 수정 요청",
                    content = @Content(
                            mediaType = "application/json",
                            examples = {
                                    @ExampleObject(name = "잘못된 시간", value = """
                                            {
                                              "success": false,
                                              "code": "SL002",
                                              "message": "슬롯 종료 시간은 시작 시간보다 늦어야 합니다.",
                                              "data": null
                                            }
                                            """),
                                    @ExampleObject(name = "예약 정원 오류", value = """
                                            {
                                              "success": false,
                                              "code": "SL003",
                                              "message": "예약 정원은 현재 예약 인원보다 작을 수 없습니다.",
                                              "data": null
                                            }
                                            """)
                            }
                    )
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "예약 슬롯을 찾을 수 없음",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": false,
                                      "code": "SL001",
                                      "message": "존재하지 않는 슬롯입니다.",
                                      "data": null
                                    }
                                    """)
                    )
            )
    })
    ResponseEntity<ApiResponse<SlotUpdateResponseDto>> updateSlot(
            @Parameter(
                    name = "slotId",
                    description = "수정할 예약 슬롯 ID",
                    required = true,
                    in = ParameterIn.PATH,
                    example = "550e8400-e29b-41d4-a716-446655440000"
            )
            UUID slotId,

            @RequestBody(
                    description = "예약 슬롯 수정 정보",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = SlotUpdateRequestDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                      "startTime": "2027-01-01T10:00:00",
                                      "endTime": "2027-01-01T12:00:00",
                                      "capacity": 30
                                    }
                                    """)
                    )
            )
            SlotUpdateRequestDto request
    );

    // 예약 슬롯 삭제
    @Operation(
            summary = "예약 슬롯 삭제",
            description = "특정 예약 슬롯을 삭제합니다."
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "예약 슬롯 삭제 성공",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": true,
                                      "code": "000",
                                      "message": "예약 슬롯이 삭제되었습니다.",
                                      "data": null
                                    }
                                    """)
                    )
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "예약 슬롯을 찾을 수 없음",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": false,
                                      "code": "SL001",
                                      "message": "존재하지 않는 슬롯입니다.",
                                      "data": null
                                    }
                                    """)
                    )
            )
    })
    ResponseEntity<ApiResponse<Void>> deleteSlot(
            @Parameter(
                    name = "slotId",
                    description = "삭제할 예약 슬롯 ID",
                    required = true,
                    in = ParameterIn.PATH,
                    example = "550e8400-e29b-41d4-a716-446655440000"
            )
            UUID slotId
    );
}