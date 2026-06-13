package com.ticketbooking.modules.user.dto.request;

import java.util.Set;

import com.ticketbooking.modules.user.enums.RoleEnum;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
public class UserUpdateRequest {
    @Size(min = 3, max = 255, message = "FIRST_NAME_INVALID")
    String firstName;

    @Size(min = 3, max = 255, message = "LAST_NAME_INVALID")
    String lastName;

    @NotBlank(message = "PASSWORD_REQUIRED")
    String password;

    @Email(message = "EMAIL_INVALID")
    @NotBlank(message = "EMAIL_REQUIRED")
    String email;

    @NotNull(message = "ROLE_REQUIRED")
    Set<RoleEnum> roles;

    @NotBlank(message = "STATUS_REQUIRED")
    String status;
}
