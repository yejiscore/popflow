package com.popflow.popflow.domain.user.repository;

import com.popflow.popflow.domain.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    boolean existsByEmail(String email);
    boolean existsByEmailAndUserIdNot(String email, UUID userId);

    // 탈퇴하지 않은 유저 전체 조회
    List<User> findAllByIsDeletedFalse();

    // 탈퇴하지 않은 특정 유저 조회
    Optional<User> findByUserIdAndIsDeletedFalse(UUID userId);
}