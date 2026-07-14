package com.ticketbooking.modules.ticket.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ticketbooking.common.response.ApiResponse;
import com.ticketbooking.modules.ticket.dto.request.TicketTypeCreationRequest;
import com.ticketbooking.modules.ticket.dto.request.TicketTypeUpdateRequest;
import com.ticketbooking.modules.ticket.dto.response.TicketTypeResponse;
import com.ticketbooking.modules.ticket.service.TicketTypeService;

import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@RestController
@RequestMapping("/events/{eventId}/ticket-types")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TicketTypeController {

    TicketTypeService ticketTypeService;

    @PostMapping
    public ApiResponse<TicketTypeResponse> createTicketType(@PathVariable String eventId,
            @RequestBody @Valid TicketTypeCreationRequest request) {
        return ApiResponse.<TicketTypeResponse>builder()
                .result(ticketTypeService.createTicketType(eventId, request))
                .build();
    }

    @GetMapping
    public ApiResponse<List<TicketTypeResponse>> getAllTicketTypeByEventId(@PathVariable String eventId) {
        return ApiResponse.<List<TicketTypeResponse>>builder()
                .result(ticketTypeService.getAllTicketTypeByEventId(eventId))
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<TicketTypeResponse> getTicketTypeById(@PathVariable String id) {
        return ApiResponse.<TicketTypeResponse>builder()
                .result(ticketTypeService.getTicketTypeById(id))
                .build();
    }

    @PutMapping("/{id}")
    public ApiResponse<TicketTypeResponse> updateTicketType(@PathVariable String id,
            @RequestBody @Valid TicketTypeUpdateRequest request) {
        return ApiResponse.<TicketTypeResponse>builder()
                .result(ticketTypeService.updateTicketType(id, request))
                .build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteTicketType(@PathVariable String id) {
        ticketTypeService.deleteTicketType(id);
        return ApiResponse.<Void>builder()
                .build();
    }
}
