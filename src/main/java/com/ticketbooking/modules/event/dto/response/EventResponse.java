package com.ticketbooking.modules.event.dto.response;

import java.time.LocalDateTime;

import com.ticketbooking.modules.event.enums.EventStatusEnum;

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
public class EventResponse {
    String id;
    String name;
    String description;
    String organizerName;
    String location;
    LocalDateTime startTime;
    LocalDateTime endTime;
    LocalDateTime saleStartTime;
    LocalDateTime saleEndTime;
    EventStatusEnum status;
}
