package com.ticketbooking.modules.booking.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.ticketbooking.modules.booking.dto.response.BookingResponse;
import com.ticketbooking.modules.booking.entity.Booking;

@Mapper(componentModel = "spring", uses = { BookingItemMapper.class })
public interface BookingMapper {
    @Mapping(target = "userName", expression = "java(booking.getUser().getFirstName() + ' ' + booking.getUser().getLastName())")
    @Mapping(target = "eventName", source = "event.name")
    BookingResponse toBookingResponse(Booking booking);
}
