package com.ticketbooking.modules.booking.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ticketbooking.common.annotation.CurrentUserId;
import com.ticketbooking.common.response.ApiResponse;
import com.ticketbooking.modules.booking.dto.request.BookingCreationRequest;
import com.ticketbooking.modules.booking.dto.response.BookingResponse;
import com.ticketbooking.modules.booking.service.BookingService;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@RestController
@RequiredArgsConstructor
@RequestMapping("/events/{eventId}/bookings")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class BookingController {
    BookingService bookingService;

    @PostMapping
    public ApiResponse<BookingResponse> createBooking(@PathVariable String eventId,
            @RequestBody BookingCreationRequest request, @CurrentUserId String userId) {
        return ApiResponse.<BookingResponse>builder()
                .result(bookingService.createBooking(eventId, userId, request))
                .build();
    }

    @GetMapping
    public ApiResponse<List<BookingResponse>> getAllBookingsByUserId(@PathVariable String eventId,
            @CurrentUserId String userId) {
        return ApiResponse.<List<BookingResponse>>builder()
                .result(bookingService.getAllBookingsByUserId(userId, eventId))
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<BookingResponse> getBookingById(@PathVariable String id) {
        return ApiResponse.<BookingResponse>builder()
                .result(bookingService.getBookingById(id))
                .build();
    }
}
