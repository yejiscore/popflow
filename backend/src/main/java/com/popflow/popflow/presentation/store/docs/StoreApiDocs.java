package com.popflow.popflow.presentation.store.docs;

import com.popflow.popflow.global.response.ApiResponse;
import com.popflow.popflow.presentation.store.dto.StoreCreateRequestDto;
import com.popflow.popflow.presentation.store.dto.StoreDetailResponseDto;
import com.popflow.popflow.presentation.store.dto.StoreListResponseDto;
import com.popflow.popflow.presentation.store.dto.StoreUpdateRequestDto;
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

public interface StoreApiDocs {

    // 팝업스토어 등록
    @Operation(
            summary = "팝업스토어 등록",
            description = "새로운 팝업스토어를 등록합니다."
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "팝업스토어 등록 성공",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ApiResponse.class),
                            examples = @ExampleObject(value = """
                                    {
                                      "success": true,
                                      "code": "000",
                                      "message": "팝업스토어가 등록되었습니다.",
                                      "data": "550e8400-e29b-41d4-a716-446655440000"
                                    }
                                    """)
                    )
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "잘못된 요청",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": false,
                                      "code": "ST003",
                                      "message": "팝업스토어 기간이 올바르지 않습니다.",
                                      "data": null
                                    }
                                    """)
                    )
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "409",
                    description = "중복된 팝업스토어",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": false,
                                      "code": "ST002",
                                      "message": "이미 등록된 팝업스토어입니다.",
                                      "data": null
                                    }
                                    """)
                    )
            )
    })
    ApiResponse<UUID> createStore(
            @RequestBody(
                    description = "팝업스토어 등록 정보",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = StoreCreateRequestDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                      "name": "성수 팝업스토어",
                                      "description": "신규 브랜드 팝업스토어",
                                      "location": "서울특별시 성동구 성수동",
                                      "startDate": "2027-01-01",
                                      "endDate": "2027-01-31"
                                    }
                                    """)
                    )
            )
            StoreCreateRequestDto request
    );

    // 전체 조회
    @Operation(
            summary = "팝업스토어 전체 조회",
            description = "등록된 모든 팝업스토어를 조회합니다."
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "팝업스토어 전체 조회 성공",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": true,
                                      "code": "000",
                                      "message": "모든 팝업스토어 정보를 조회했습니다.",
                                      "data": [
                                        {
                                          "storeId": "550e8400-e29b-41d4-a716-446655440000",
                                          "name": "성수 팝업스토어",
                                          "description": "신규 브랜드 팝업스토어",
                                          "location": "서울특별시 성동구 성수동",
                                          "startDate": "2027-01-01",
                                          "endDate": "2027-01-31"
                                          "status": "UPCOMING"
                                        }
                                      ]
                                    }
                                    """)
                    )
            )
    })
    ResponseEntity<ApiResponse<List<StoreListResponseDto>>> findAllStores();

    // 상세 조회
    @Operation(
            summary = "팝업스토어 상세 조회",
            description = "특정 팝업스토어의 상세 정보를 조회합니다."
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "팝업스토어 상세 조회 성공",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": true,
                                      "code": "000",
                                      "message": "팝업스토어 정보를 조회했습니다.",
                                      "data": {
                                        "storeId": "550e8400-e29b-41d4-a716-446655440000",
                                        "name": "성수 팝업스토어",
                                        "description": "신규 브랜드 팝업스토어",
                                        "location": "서울특별시 성동구 성수동",
                                        "startDate": "2027-01-01",
                                        "endDate": "2027-01-31",
                                        "status": "UPCOMING",
                                        "createdAt": "2026-12-27T10:00:00"
                                      }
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
    ResponseEntity<ApiResponse<StoreDetailResponseDto>> findStore(
            @Parameter(
                    name = "storeId",
                    description = "팝업스토어 ID",
                    required = true,
                    in = ParameterIn.PATH,
                    example = "550e8400-e29b-41d4-a716-446655440000"
            )
            UUID storeId
    );

    // 수정
    @Operation(
            summary = "팝업스토어 수정",
            description = "특정 팝업스토어의 정보를 수정합니다."
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "팝업스토어 수정 성공",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": true,
                                      "code": "000",
                                      "message": "팝업스토어가 수정되었습니다.",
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
    ResponseEntity<ApiResponse<Void>> updateStore(
            @Parameter(
                    name = "storeId",
                    description = "수정할 팝업스토어 ID",
                    required = true,
                    in = ParameterIn.PATH,
                    example = "550e8400-e29b-41d4-a716-446655440000"
            )
            UUID storeId,

            @RequestBody(
                    description = "팝업스토어 수정 정보",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = StoreUpdateRequestDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                      "name": "수정된 팝업스토어",
                                      "description": "수정된 설명",
                                      "location": "서울특별시 강남구",
                                      "startDate": "2027-02-01",
                                      "endDate": "2027-02-28"
                                    }
                                    """)
                    )
            )
            StoreUpdateRequestDto request
    );

    // 삭제
    @Operation(
            summary = "팝업스토어 삭제",
            description = "특정 팝업스토어를 삭제합니다."
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "팝업스토어 삭제 성공",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": true,
                                      "code": "000",
                                      "message": "팝업스토어가 삭제되었습니다.",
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
    ResponseEntity<ApiResponse<Void>> deleteStore(
            @Parameter(
                    name = "storeId",
                    description = "삭제할 팝업스토어 ID",
                    required = true,
                    in = ParameterIn.PATH,
                    example = "550e8400-e29b-41d4-a716-446655440000"
            )
            UUID storeId
    );
}