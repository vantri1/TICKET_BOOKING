package com.ticketbooking.modules.event.service;

import java.util.List;

import com.ticketbooking.modules.event.dto.request.EventCreationRequest;
import com.ticketbooking.modules.event.dto.request.EventUpdateRequest;
import com.ticketbooking.modules.event.dto.response.EventResponse;

public interface EventService {

    EventResponse createEvent(EventCreationRequest request, String userId);

    List<EventResponse> getListEvents();

    EventResponse getEventById(String id);

    EventResponse updateEvent(String id, EventUpdateRequest request);

    void deleteEvent(String id);
}
