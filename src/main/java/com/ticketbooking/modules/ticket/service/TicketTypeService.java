package com.ticketbooking.modules.ticket.service;

import java.util.List;

import com.ticketbooking.modules.ticket.dto.request.TicketTypeCreationRequest;
import com.ticketbooking.modules.ticket.dto.request.TicketTypeUpdateRequest;
import com.ticketbooking.modules.ticket.dto.response.TicketTypeResponse;

public interface TicketTypeService {
    TicketTypeResponse createTicketType(String eventId, TicketTypeCreationRequest request);

    TicketTypeResponse updateTicketType(String id, TicketTypeUpdateRequest request);

    List<TicketTypeResponse> getAllTicketTypeByEventId(String eventId);

    TicketTypeResponse getTicketTypeById(String id);

    void deleteTicketType(String id);
}
