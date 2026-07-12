package com.ticketbooking.modules.ticket.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.ticketbooking.modules.ticket.enums.TicketTypeStatusEnum;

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
public class TicketTypeResponse {
    String id;
    String name;
    String description;
    BigDecimal price;
    int totalQuantity;
    int remainingQuantity;
    LocalDateTime saleStartTime;
    LocalDateTime saleEndTime;
    TicketTypeStatusEnum status;
    int sortOrder;
}
