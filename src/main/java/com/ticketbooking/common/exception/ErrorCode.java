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

        // Authentication error codes
        UNAUTHENTICATED(401, "Unauthenticated", HttpStatus.UNAUTHORIZED),
        UNAUTHORIZED(403, "You do not have permission", HttpStatus.FORBIDDEN),
        USERNAME_OR_PASSWORD_INVALID(401, "Username or password invalid", HttpStatus.UNAUTHORIZED),

        // Cloudflare R2 error codes
        CLOUDFLARE_R2_UPLOAD_FILE_IS_EMPTY(400, "File is empty", HttpStatus.BAD_REQUEST),
        CLOUDFLARE_R2_UPLOAD_FILE_INVALID_CONTENT_TYPE(400, "File content type is invalid",
                        HttpStatus.BAD_REQUEST),
        CLOUDFLARE_R2_UPLOAD_FILE_FAILED(500, "Failed to upload file to Cloudflare R2",
                        HttpStatus.INTERNAL_SERVER_ERROR),
        CLOUDFLARE_R2_DELETE_FILE_FAILED(500, "Failed to delete file from Cloudflare R2",
                        HttpStatus.INTERNAL_SERVER_ERROR),
        UPLOAD_FILE_TOO_LARGE(400, "File too large", HttpStatus.BAD_REQUEST),

        // Media file error codes
        MEDIA_FILE_NOT_FOUND(404, "Media file not found", HttpStatus.NOT_FOUND),
        MEDIA_FILE_REQUIRED(400, "Media file is required", HttpStatus.BAD_REQUEST),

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

        // Event error codes
        EVENT_NAME_REQUIRED(400, "Event name is required", HttpStatus.BAD_REQUEST),
        EVENT_NAME_INVALID(400, "Event name must be at least 3 characters", HttpStatus.BAD_REQUEST),
        EVENT_DESCRIPTION_REQUIRED(400, "Event description is required", HttpStatus.BAD_REQUEST),
        EVENT_DESCRIPTION_INVALID(400, "Event description must be at least 3 characters", HttpStatus.BAD_REQUEST),
        EVENT_LOCATION_REQUIRED(400, "Event location is required", HttpStatus.BAD_REQUEST),
        EVENT_LOCATION_INVALID(400, "Event location must be at least 3 characters", HttpStatus.BAD_REQUEST),
        EVENT_START_TIME_REQUIRED(400, "Event start time is required", HttpStatus.BAD_REQUEST),
        EVENT_END_TIME_REQUIRED(400, "Event end time is required", HttpStatus.BAD_REQUEST),
        EVENT_SALE_START_TIME_REQUIRED(400, "Event sale start time is required", HttpStatus.BAD_REQUEST),
        EVENT_SALE_END_TIME_REQUIRED(400, "Event sale end time is required", HttpStatus.BAD_REQUEST),
        EVENT_NOT_FOUND(404, "Event not found", HttpStatus.NOT_FOUND),

        // TicketType error codes
        TICKET_TYPE_NAME_REQUIRED(400, "Ticket type name is required", HttpStatus.BAD_REQUEST),
        TICKET_TYPE_NAME_INVALID(400, "Ticket type name must be at least 3 characters", HttpStatus.BAD_REQUEST),
        TICKET_TYPE_DESCRIPTION_REQUIRED(400, "Ticket type description is required", HttpStatus.BAD_REQUEST),
        TICKET_TYPE_DESCRIPTION_INVALID(400, "Ticket type description must be at least 3 characters",
                        HttpStatus.BAD_REQUEST),
        TICKET_TYPE_PRICE_REQUIRED(400, "Ticket type price is required", HttpStatus.BAD_REQUEST),
        TICKET_TYPE_PRICE_INVALID(400, "Ticket type price must be greater than 0", HttpStatus.BAD_REQUEST),
        TICKET_TYPE_TOTAL_QUANTITY_REQUIRED(400, "Ticket type total quantity is required", HttpStatus.BAD_REQUEST),
        TICKET_TYPE_TOTAL_QUANTITY_INVALID(400, "Ticket type total quantity must be greater than 0",
                        HttpStatus.BAD_REQUEST),
        TICKET_TYPE_NOT_FOUND(404, "Ticket type not found", HttpStatus.NOT_FOUND),
        TICKET_TYPE_STATUS_REQUIRED(400, "Ticket type status is required", HttpStatus.BAD_REQUEST),

        // Booking error codes
        BOOKING_NOT_FOUND(404, "Booking not found", HttpStatus.NOT_FOUND),
        BOOKING_TICKET_TYPE_NOT_FOUND(404, "Booking ticket type not found", HttpStatus.NOT_FOUND),
        BOOKING_TICKET_TYPE_QUANTITY_INVALID(400, "Booking ticket type quantity is invalid", HttpStatus.BAD_REQUEST),
        BOOKING_TICKET_TYPE_QUANTITY_REQUIRED(400, "Booking ticket type quantity is required", HttpStatus.BAD_REQUEST),
        BOOKING_TICKET_TYPE_NOT_ON_SALE(400, "Booking ticket type not on sale", HttpStatus.BAD_REQUEST),
        BOOKING_TICKET_TYPE_QUANTITY_NOT_ENOUGH(400, "Booking ticket type quantity not enough", HttpStatus.BAD_REQUEST),
        BOOKING_TICKET_TYPE_NOT_BELONG_TO_EVENT(400, "Booking ticket type not belong to event", HttpStatus.BAD_REQUEST),
        ;

        private int code;
        private String message;
        private HttpStatusCode statusCode;
}
