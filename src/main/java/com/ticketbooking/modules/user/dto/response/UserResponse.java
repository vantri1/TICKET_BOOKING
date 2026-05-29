package com.ticketbooking.modules.user.dto.response;

import java.time.LocalDateTime;

import com.ticketbooking.modules.user.enums.RoleEnum;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private RoleEnum role;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}