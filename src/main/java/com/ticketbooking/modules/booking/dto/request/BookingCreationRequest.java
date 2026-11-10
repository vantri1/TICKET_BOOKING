package com.ticketbooking.modules.booking.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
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
public class BookingCreationRequest {
    @NotBlank(message = "BOOKING_TICKET_TYPE_NOT_FOUND")
    String ticketTypeId;

    @NotNull(message = "BOOKING_TICKET_TYPE_QUANTITY_REQUIRED")
    @Positive(message = "BOOKING_TICKET_TYPE_QUANTITY_INVALID")
    int quantity;
}
