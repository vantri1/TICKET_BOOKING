package com.ticketbooking.modules.ticket.dto.request;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.ticketbooking.modules.ticket.enums.TicketTypeStatusEnum;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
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
public class TicketTypeUpdateRequest {
    @NotBlank(message = "TICKET_TYPE_NAME_REQUIRED")
    @Size(min = 3, max = 255, message = "TICKET_TYPE_NAME_INVALID")
    String name;

    @NotBlank(message = "TICKET_TYPE_DESCRIPTION_REQUIRED")
    @Size(min = 3, max = 255, message = "TICKET_TYPE_DESCRIPTION_INVALID")
    String description;

    @NotNull(message = "TICKET_TYPE_PRICE_REQUIRED")
    @DecimalMin(value = "0.0", inclusive = false, message = "TICKET_TYPE_PRICE_INVALID")
    BigDecimal price;

    @NotNull(message = "TICKET_TYPE_TOTAL_QUANTITY_REQUIRED")
    @Min(value = 1, message = "TICKET_TYPE_TOTAL_QUANTITY_INVALID")
    Integer totalQuantity;

    // @NotNull(message = "TICKET_TYPE_STATUS_REQUIRED")
    // TicketTypeStatusEnum status;

    LocalDateTime saleStartTime;
    LocalDateTime saleEndTime;
    Integer sortOrder;
}
