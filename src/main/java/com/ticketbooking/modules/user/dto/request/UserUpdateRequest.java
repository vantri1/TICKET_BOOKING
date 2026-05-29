package com.ticketbooking.modules.user.dto.request;

import com.ticketbooking.modules.user.enums.RoleEnum;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserUpdateRequest {
    @Size(min = 3, max = 255, message = "FIRST_NAME_INVALID")
    private String firstName;

    @Size(min = 3, max = 255, message = "LAST_NAME_INVALID")
    private String lastName;

    @NotBlank(message = "PASSWORD_REQUIRED")
    private String password;

    @Email(message = "EMAIL_INVALID")
    @NotBlank(message = "EMAIL_REQUIRED")
    private String email;

    @NotNull(message = "ROLE_REQUIRED")
    private RoleEnum role;

    @NotBlank(message = "STATUS_REQUIRED")
    private String status;
}
