package com.ticketbooking.modules.event.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ticketbooking.common.exception.BusinessException;
import com.ticketbooking.common.exception.ErrorCode;
import com.ticketbooking.modules.event.dto.request.EventCreationRequest;
import com.ticketbooking.modules.event.dto.request.EventUpdateRequest;
import com.ticketbooking.modules.event.dto.response.EventResponse;
import com.ticketbooking.modules.event.entity.Event;
import com.ticketbooking.modules.event.mapper.EventMapper;
import com.ticketbooking.modules.event.repository.EventRepository;
import com.ticketbooking.modules.event.service.EventService;
import com.ticketbooking.modules.user.entity.User;
import com.ticketbooking.modules.user.repository.UserRepository;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class EventServiceImpl implements EventService {

    EventRepository eventRepository;

    UserRepository userRepository;

    EventMapper eventMapper;

    @Override
    public EventResponse createEvent(EventCreationRequest request, String userId) {

        User organizer = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));
        Event event = eventMapper.toEvent(request);
        event.setOrganizer(organizer);
        eventRepository.save(event);

        EventResponse eventResponse = eventMapper.toEventResponse(event);
        eventResponse.setOrganizerName(getOrganizerName(event));

        return eventResponse;
    }

    @Override
    public List<EventResponse> getListEvents() {
        return eventRepository.findAll().stream().map(event -> {
            EventResponse eventResponse = eventMapper.toEventResponse(event);
            eventResponse.setOrganizerName(getOrganizerName(event));
            return eventResponse;
        }).collect(Collectors.toList());
    }

    @Override
    public EventResponse getEventById(String id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.EVENT_NOT_FOUND));

        EventResponse eventResponse = eventMapper.toEventResponse(event);
        eventResponse.setOrganizerName(getOrganizerName(event));

        return eventResponse;
    }

    @Override
    public EventResponse updateEvent(String id, EventUpdateRequest request) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.EVENT_NOT_FOUND));
        eventMapper.updateEvent(event, request);
        eventRepository.save(event);

        EventResponse eventResponse = eventMapper.toEventResponse(event);
        eventResponse.setOrganizerName(getOrganizerName(event));
        return eventResponse;
    }

    @Override
    public void deleteEvent(String id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.EVENT_NOT_FOUND));
        eventRepository.delete(event);
    }

    private String getOrganizerName(Event event) {
        return event.getOrganizer().getFirstName() + " " + event.getOrganizer().getLastName();
    }
}
