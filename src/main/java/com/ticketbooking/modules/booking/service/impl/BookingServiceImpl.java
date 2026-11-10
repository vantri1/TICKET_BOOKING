package com.ticketbooking.modules.booking.service.impl;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ticketbooking.common.exception.BusinessException;
import com.ticketbooking.common.exception.ErrorCode;
import com.ticketbooking.modules.booking.dto.request.BookingCreationRequest;
import com.ticketbooking.modules.booking.dto.response.BookingResponse;
import com.ticketbooking.modules.booking.entity.Booking;
import com.ticketbooking.modules.booking.entity.BookingItem;
import com.ticketbooking.modules.booking.enums.BookingStatusEnum;
import com.ticketbooking.modules.booking.mapper.BookingMapper;
import com.ticketbooking.modules.booking.repository.BookingRepository;
import com.ticketbooking.modules.booking.service.BookingService;
import com.ticketbooking.modules.event.entity.Event;
import com.ticketbooking.modules.event.repository.EventRepository;
import com.ticketbooking.modules.ticket.entity.TicketType;
import com.ticketbooking.modules.ticket.enums.TicketTypeStatusEnum;
import com.ticketbooking.modules.ticket.repository.TicketTypeRepository;
import com.ticketbooking.modules.user.entity.User;
import com.ticketbooking.modules.user.repository.UserRepository;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class BookingServiceImpl implements BookingService {

        BookingRepository bookingRepository;

        EventRepository eventRepository;

        TicketTypeRepository ticketTypeRepository;

        UserRepository userRepository;

        BookingMapper bookingMapper;

        @Override
        @Transactional
        public BookingResponse createBooking(String eventId, String userId, BookingCreationRequest request) {
                Event event = eventRepository.findById(eventId)
                                .orElseThrow(() -> new BusinessException(ErrorCode.EVENT_NOT_FOUND));
                User user = userRepository.findById(userId)
                                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));

                TicketType ticketType = ticketTypeRepository.findById(request.getTicketTypeId())
                                .orElseThrow(() -> new BusinessException(ErrorCode.TICKET_TYPE_NOT_FOUND));

                if (!ticketType.getStatus().equals(TicketTypeStatusEnum.ON_SALE)) {
                        throw new BusinessException(ErrorCode.BOOKING_TICKET_TYPE_NOT_ON_SALE);
                }

                if (!ticketType.getEvent().getId().equals(eventId)) {
                        throw new BusinessException(ErrorCode.BOOKING_TICKET_TYPE_NOT_BELONG_TO_EVENT);
                }

                if (ticketType.getRemainingQuantity() < request.getQuantity()) {
                        throw new BusinessException(ErrorCode.BOOKING_TICKET_TYPE_QUANTITY_NOT_ENOUGH);
                }

                ticketType.setRemainingQuantity(ticketType.getRemainingQuantity() - request.getQuantity());
                ticketTypeRepository.save(ticketType);

                BigDecimal totalAmount = ticketType.getPrice().multiply(BigDecimal.valueOf(request.getQuantity()));

                BookingItem bookingItem = BookingItem.builder()
                                .ticketType(ticketType)
                                .quantity(request.getQuantity())
                                .unitPrice(ticketType.getPrice())
                                .subTotal(totalAmount)
                                .build();

                Booking booking = Booking.builder()
                                .user(user)
                                .event(event)
                                .totalAmount(totalAmount)
                                .expiredAt(LocalDateTime.now().plusMinutes(10))
                                .bookingItems(new HashSet<>(Set.of(bookingItem)))
                                .status(BookingStatusEnum.PENDING_PAYMENT)
                                .build();

                bookingItem.setBooking(booking);
                bookingRepository.save(booking);

                return bookingMapper.toBookingResponse(booking);
        }

        @Override
        public List<BookingResponse> getAllBookingsByUserId(String userId, String eventId) {
                List<Booking> bookings = bookingRepository.findByUserIdAndEventId(userId, eventId);
                return bookings.stream().map(bookingMapper::toBookingResponse).collect(Collectors.toList());
        }

        @Override
        public BookingResponse getBookingById(String id) {
                Booking booking = bookingRepository.findById(id)
                                .orElseThrow(() -> new BusinessException(ErrorCode.BOOKING_NOT_FOUND));
                return bookingMapper.toBookingResponse(booking);
        }

}
