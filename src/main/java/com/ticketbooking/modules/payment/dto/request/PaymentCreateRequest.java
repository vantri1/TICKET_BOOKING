package com.ticketbooking.modules.payment.dto.request;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import com.ticketbooking.modules.payment.enums.PaymentMethodEnum;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PaymentCreateRequest {
    @NotBlank(message = "BOOKING_ID_REQUIRED")
    String bookingId;

    @NotNull(message = "PAYMENT_METHOD_REQUIRED")
    PaymentMethodEnum paymentMethod;
}
