package com.ticketbooking.modules.event.dto.request;

import java.time.LocalDateTime;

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
public class EventCreationRequest {
    @NotBlank(message = "EVENT_NAME_REQUIRED")
    @Size(min = 3, max = 255, message = "EVENT_NAME_INVALID")
    String name;

    @NotBlank(message = "EVENT_DESCRIPTION_REQUIRED")
    @Size(min = 3, max = 255, message = "EVENT_DESCRIPTION_INVALID")
    String description;

    @NotBlank(message = "EVENT_LOCATION_REQUIRED")
    @Size(min = 3, max = 255, message = "EVENT_LOCATION_INVALID")
    String location;

    @NotNull(message = "EVENT_START_TIME_REQUIRED")
    LocalDateTime startTime;

    @NotNull(message = "EVENT_END_TIME_REQUIRED")
    LocalDateTime endTime;

    @NotNull(message = "EVENT_SALE_START_TIME_REQUIRED")
    LocalDateTime saleStartTime;

    @NotNull(message = "EVENT_SALE_END_TIME_REQUIRED")
    LocalDateTime saleEndTime;
}
