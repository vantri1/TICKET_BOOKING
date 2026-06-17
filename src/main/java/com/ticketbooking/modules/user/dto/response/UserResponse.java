package com.ticketbooking.modules.user.dto.response;

import java.time.LocalDateTime;
import java.util.Set;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserResponse {
    String id;
    String firstName;
    String lastName;
    String email;
    Set<RoleResponse> roles;
    // Lấy password tạm để test, sau này xoá
    String password;
    String status;
    LocalDateTime createdAt;
    LocalDateTime updatedAt;
}