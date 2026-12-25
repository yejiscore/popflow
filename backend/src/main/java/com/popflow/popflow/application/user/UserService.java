package com.popflow.popflow.application.user;

import com.popflow.popflow.domain.user.entity.User;
import com.popflow.popflow.domain.user.repository.UserRepository;
import com.popflow.popflow.global.enums.UserRole;
import com.popflow.popflow.global.exception.BusinessException;
import com.popflow.popflow.global.response.ResponseCode;
import com.popflow.popflow.presentation.user.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    // 생성
    @Transactional
    public UserCreateResponseDto createUser(UserCreateRequestDto request) {

        if (userRepository.existsByEmail(request.email())) {
            throw new BusinessException(ResponseCode.USER_ALREADY_EXISTS);
        }

        User user = User.builder()
                .email(request.email())
                .password(passwordEncoder.encode(request.password()))
                .role(request.role())
                .build();

        User savedUser = userRepository.save(user);

        return new UserCreateResponseDto(savedUser.getUserId());
    }

    // 전체 조회
    public List<UserListResponseDto> findAllUsers() {
        return userRepository.findAllByIsDeletedFalse()
                .stream()
                .map(UserListResponseDto::from)
                .toList();
    }

    // 상세 조회
    public UserDetailResponseDto findUser(UUID userId) {
        User user = userRepository.findByUserIdAndIsDeletedFalse(userId)
                .orElseThrow(() ->
                        new BusinessException(ResponseCode.USER_NOT_FOUND)
                );

        return UserDetailResponseDto.from(user);
    }

    // 수정
    @Transactional
    public UserUpdateResponseDto updateUser(
            UUID userId,
            UserUpdateRequestDto request
    ) {
        User user = userRepository.findByUserIdAndIsDeletedFalse(userId)
                .orElseThrow(() ->
                        new BusinessException(ResponseCode.USER_NOT_FOUND)
                );

        if (request.email() != null
                && userRepository.existsByEmailAndUserIdNot(
                request.email(), userId
        )) {
            throw new BusinessException(ResponseCode.USER_ALREADY_EXISTS);
        }

        String encodedPassword = request.password() != null
                ? passwordEncoder.encode(request.password())
                : null;

        user.update(
                request.email(),
                encodedPassword,
                request.role()
        );

        return UserUpdateResponseDto.from(user);
    }

    // 삭제
    @Transactional
    public void deleteUser(UUID userId) {
        User user = userRepository.findByUserIdAndIsDeletedFalse(userId)
                .orElseThrow(() ->
                        new BusinessException(ResponseCode.USER_NOT_FOUND)
                );

        user.delete();
    }
}