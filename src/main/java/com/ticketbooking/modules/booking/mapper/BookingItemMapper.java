package com.ticketbooking.modules.booking.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.ticketbooking.modules.booking.dto.response.BookingItemResponse;
import com.ticketbooking.modules.booking.entity.BookingItem;

@Mapper(componentModel = "spring")
public interface BookingItemMapper {
    @Mapping(target = "ticketTypeName", source = "ticketType.name")
    BookingItemResponse toBookingItemResponse(BookingItem bookingItem);
}
