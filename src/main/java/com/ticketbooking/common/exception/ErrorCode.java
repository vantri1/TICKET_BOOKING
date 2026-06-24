package com.ticketbooking.common.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ErrorCode {

    // Common error codes
    INVALID_KEY(400, "Invalid message key", HttpStatus.BAD_REQUEST),
    UNCATEGORIZED_ERROR(500, "Uncategorized error", HttpStatus.INTERNAL_SERVER_ERROR),

    // User error codes
    USER_NOT_FOUND(404, "User not found", HttpStatus.NOT_FOUND),
    EMAIL_NOT_FOUND(404, "Email not found", HttpStatus.NOT_FOUND),
    EMAIL_ALREADY_EXISTS(400, "Email already exists", HttpStatus.BAD_REQUEST),
    FIRST_NAME_INVALID(400, "First name must be at least 3 characters", HttpStatus.BAD_REQUEST),
    LAST_NAME_INVALID(400, "Last name must be at least 3 characters", HttpStatus.BAD_REQUEST),
    EMAIL_INVALID(400, "Email should be valid", HttpStatus.BAD_REQUEST),
    EMAIL_REQUIRED(400, "Email is required", HttpStatus.BAD_REQUEST),
    PASSWORD_REQUIRED(400, "Password is required", HttpStatus.BAD_REQUEST),
    ROLE_REQUIRED(400, "Role is required", HttpStatus.BAD_REQUEST),
    STATUS_REQUIRED(400, "Status is required", HttpStatus.BAD_REQUEST),

    // Role errors
    ROLE_NOT_FOUND(404, "Role not found", HttpStatus.NOT_FOUND),

    // Authentication error codes
    UNAUTHENTICATED(401, "Unauthenticated", HttpStatus.UNAUTHORIZED),
    UNAUTHORIZED(403, "You do not have permission", HttpStatus.FORBIDDEN),
    USERNAME_OR_PASSWORD_INVALID(401, "Username or password invalid", HttpStatus.UNAUTHORIZED),

    ;

    private int code;
    private String message;
    private HttpStatusCode statusCode;
}
