package com.ticketbooking.modules.booking.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.ticketbooking.modules.booking.enums.BookingStatusEnum;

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
public class BookingResponse {
    String id;

    String userName;

    String eventName;

    BigDecimal totalAmount;

    BookingStatusEnum status;

    LocalDateTime expiredAt;

    List<BookingItemResponse> bookingItems;
}
