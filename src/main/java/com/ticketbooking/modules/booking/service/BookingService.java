package com.ticketbooking.modules.booking.service;

import java.util.List;

import com.ticketbooking.modules.booking.dto.request.BookingCreationRequest;
import com.ticketbooking.modules.booking.dto.response.BookingResponse;

public interface BookingService {
    BookingResponse createBooking(String eventId, String userId, BookingCreationRequest request);

    List<BookingResponse> getAllBookingsByUserId(String userId, String eventId);

    BookingResponse getBookingById(String id);
}
