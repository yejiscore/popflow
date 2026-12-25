package com.popflow.popflow.domain.user.entity;

import com.popflow.popflow.global.entity.BaseEntity;
import com.popflow.popflow.global.enums.UserRole;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.util.UUID;

@Entity
@Table(name = "users")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID userId;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private UserRole role;

    @Column(nullable = false)
    private boolean isDeleted = false;

    @Builder
    public User(String email, String password, UserRole role) {
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public void update(String email, String password, UserRole role) {
        if (email != null) {
            this.email = email;
        }

        if (password != null) {
            this.password = password;
        }

        if (role != null) {
            this.role = role;
        }
    }

    public void delete() {
        this.isDeleted = true;
    }
}