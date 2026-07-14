package com.ticketbooking.modules.ticket.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.ticketbooking.modules.ticket.dto.request.TicketTypeCreationRequest;
import com.ticketbooking.modules.ticket.dto.request.TicketTypeUpdateRequest;
import com.ticketbooking.modules.ticket.dto.response.TicketTypeResponse;
import com.ticketbooking.modules.ticket.entity.TicketType;

@Mapper(componentModel = "spring")
public interface TicketTypeMapper {
    TicketType toTicketType(TicketTypeCreationRequest request);

    TicketTypeResponse toTicketTypeResponse(TicketType ticketType);

    void updateTicketType(@MappingTarget TicketType ticketType, TicketTypeUpdateRequest ticketTypeUpdateRequest);
}
