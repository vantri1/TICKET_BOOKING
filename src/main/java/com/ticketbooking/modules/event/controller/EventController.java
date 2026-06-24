package com.ticketbooking.modules.event.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ticketbooking.common.annotation.CurrentUserId;
import com.ticketbooking.common.response.ApiResponse;
import com.ticketbooking.modules.event.dto.request.EventCreationRequest;
import com.ticketbooking.modules.event.dto.request.EventUpdateRequest;
import com.ticketbooking.modules.event.dto.response.EventResponse;
import com.ticketbooking.modules.event.service.EventService;

import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@RestController
@RequestMapping("/events")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class EventController {

    EventService eventService;

    @PostMapping
    public ApiResponse<EventResponse> createEvent(@RequestBody @Valid EventCreationRequest request,
            @CurrentUserId String userId) {
        return ApiResponse.<EventResponse>builder()
                .result(eventService.createEvent(request, userId))
                .build();
    }

    @GetMapping
    public ApiResponse<List<EventResponse>> getListEvents() {
        return ApiResponse.<List<EventResponse>>builder()
                .result(eventService.getListEvents())
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<EventResponse> getEventById(@PathVariable String id) {
        return ApiResponse.<EventResponse>builder()
                .result(eventService.getEventById(id))
                .build();
    }

    @PutMapping("/{id}")
    public ApiResponse<EventResponse> updateEvent(@PathVariable String id,
            @RequestBody @Valid EventUpdateRequest request) {
        return ApiResponse.<EventResponse>builder()
                .result(eventService.updateEvent(id, request))
                .build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteEvent(@PathVariable String id) {
        eventService.deleteEvent(id);
        return ApiResponse.<Void>builder()
                .build();
    }
}
