package com.popflow.popflow.presentation.user.docs;

import com.popflow.popflow.global.response.ApiResponse;
import com.popflow.popflow.presentation.user.dto.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.UUID;

@Tag(name = "User", description = "사용자 관리 API")
public interface UserApiDocs {

    // 사용자 생성
    @Operation(summary = "사용자 생성", description = "새로운 사용자를 등록한다.")
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "201",
                    description = "사용자 생성 성공",
                    content = @Content(mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": true,
                                      "code": "000",
                                      "message": "사용자가 생성됐습니다.",
                                      "data": {
                                        "userId": "550e8400-e29b-41d4-a716-446655440000"
                                      }
                                    }
                                    """))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "잘못된 요청",
                    content = @Content(mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": false,
                                      "code": "400",
                                      "message": "잘못된 요청입니다.",
                                      "data": null
                                    }
                                    """))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "409",
                    description = "이미 등록된 이메일",
                    content = @Content(mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": false,
                                      "code": "US001",
                                      "message": "이미 등록된 유저입니다.",
                                      "data": null
                                    }
                                    """))
            )
    })
    ResponseEntity<ApiResponse<UserCreateResponseDto>> createUser(UserCreateRequestDto request);


    // 사용자 전체 조회
    @Operation(summary = "사용자 전체 조회", description = "삭제되지 않은 모든 사용자 정보를 조회한다.")
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "사용자 전체 조회 성공",
                    content = @Content(mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": true,
                                      "code": "000",
                                      "message": "사용자 전체 조회 성공",
                                      "data": [
                                        {
                                          "userId": "550e8400-e29b-41d4-a716-446655440000",
                                          "email": "user01@example.com",
                                          "role": "USER",
                                          "createdAt": "2026-12-27T10:00:00"
                                        }
                                      ]
                                    }
                                    """))
            )
    })
    ResponseEntity<ApiResponse<List<UserListResponseDto>>> findAllUsers();


    // 사용자 상세 조회
    @Operation(summary = "사용자 상세 조회", description = "사용자 ID를 통해 특정 사용자의 정보를 조회한다.")
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "사용자 조회 성공",
                    content = @Content(mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": true,
                                      "code": "000",
                                      "message": "사용자 조회 성공",
                                      "data": {
                                        "userId": "550e8400-e29b-41d4-a716-446655440000",
                                        "email": "user01@example.com",
                                        "role": "USER",
                                        "createdAt": "2026-12-27T10:00:00",
                                        "updatedAt": "2026-12-27T11:00:00"
                                      }
                                    }
                                    """))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "사용자를 찾을 수 없음",
                    content = @Content(mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": false,
                                      "code": "US002",
                                      "message": "존재하지 않는 유저입니다.",
                                      "data": null
                                    }
                                    """))
            )
    })
    ResponseEntity<ApiResponse<UserDetailResponseDto>> findUser(
            @Parameter(description = "사용자 UUID") UUID userId
    );


    // 사용자 정보 수정
    @Operation(summary = "사용자 정보 수정", description = "사용자 ID를 통해 이메일, 비밀번호, 권한 정보를 수정한다.")
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "사용자 수정 성공",
                    content = @Content(mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": true,
                                      "code": "000",
                                      "message": "사용자 정보가 수정됐습니다.",
                                      "data": {
                                        "userId": "550e8400-e29b-41d4-a716-446655440000",
                                        "email": "updated01@example.com",
                                        "role": "USER"
                                      }
                                    }
                                    """))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "사용자를 찾을 수 없음",
                    content = @Content(mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": false,
                                      "code": "US002",
                                      "message": "존재하지 않는 유저입니다.",
                                      "data": null
                                    }
                                    """))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "409",
                    description = "이미 등록된 이메일",
                    content = @Content(mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": false,
                                      "code": "US001",
                                      "message": "이미 등록된 유저입니다.",
                                      "data": null
                                    }
                                    """))
            )
    })
    ResponseEntity<ApiResponse<UserUpdateResponseDto>> updateUser(
            @Parameter(description = "사용자 UUID") UUID userId,
            UserUpdateRequestDto request
    );


    // 사용자 삭제
    @Operation(summary = "사용자 삭제", description = "사용자 ID를 통해 사용자를 소프트 삭제한다.")
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "사용자 삭제 성공",
                    content = @Content(mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": true,
                                      "code": "000",
                                      "message": "사용자가 삭제됐습니다.",
                                      "data": null
                                    }
                                    """))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "사용자를 찾을 수 없음",
                    content = @Content(mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "success": false,
                                      "code": "US002",
                                      "message": "존재하지 않는 유저입니다.",
                                      "data": null
                                    }
                                    """))
            )
    })
    ResponseEntity<ApiResponse<Void>> deleteUser(
            @Parameter(description = "사용자 UUID") UUID userId
    );
}