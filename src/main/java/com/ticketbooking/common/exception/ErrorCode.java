package com.ticketbooking.common.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ErrorCode {

    // Common error codes
    INVALID_KEY(400, "Invalid message key"),
    UNCATEGORIZED_ERROR(500, "Uncategorized error"),

    // User error codes
    USER_NOT_FOUND(404, "User not found"),
    EMAIL_ALREADY_EXISTS(400, "Email already exists"),
    FIRST_NAME_INVALID(400, "First name must be at least 3 characters"),
    LAST_NAME_INVALID(400, "Last name must be at least 3 characters"),
    EMAIL_INVALID(400, "Email should be valid"),
    EMAIL_REQUIRED(400, "Email is required"),
    PASSWORD_REQUIRED(400, "Password is required"),
    ROLE_REQUIRED(400, "Role is required"),
    STATUS_REQUIRED(400, "Status is required"),

    ;

    private int code;
    private String message;
}
