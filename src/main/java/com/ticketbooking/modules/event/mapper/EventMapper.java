package com.ticketbooking.modules.event.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.ticketbooking.modules.event.dto.request.EventCreationRequest;
import com.ticketbooking.modules.event.dto.request.EventUpdateRequest;
import com.ticketbooking.modules.event.dto.response.EventResponse;
import com.ticketbooking.modules.event.entity.Event;

@Mapper(componentModel = "spring")
public interface EventMapper {

    Event toEvent(EventCreationRequest request);

    @Mapping(target = "organizerName", ignore = true)
    EventResponse toEventResponse(Event event);

    void updateEvent(@MappingTarget Event event, EventUpdateRequest request);
}
