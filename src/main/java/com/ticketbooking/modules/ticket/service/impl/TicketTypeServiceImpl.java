package com.ticketbooking.modules.ticket.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ticketbooking.common.exception.BusinessException;
import com.ticketbooking.common.exception.ErrorCode;
import com.ticketbooking.modules.event.entity.Event;
import com.ticketbooking.modules.event.repository.EventRepository;
import com.ticketbooking.modules.ticket.dto.request.TicketTypeCreationRequest;
import com.ticketbooking.modules.ticket.dto.request.TicketTypeUpdateRequest;
import com.ticketbooking.modules.ticket.dto.response.TicketTypeResponse;
import com.ticketbooking.modules.ticket.entity.TicketType;
import com.ticketbooking.modules.ticket.mapper.TicketTypeMapper;
import com.ticketbooking.modules.ticket.repository.TicketTypeRepository;
import com.ticketbooking.modules.ticket.service.TicketTypeService;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TicketTypeServiceImpl implements TicketTypeService {

    TicketTypeRepository ticketTypeRepository;

    EventRepository eventRepository;

    TicketTypeMapper ticketTypeMapper;

    @Override
    public TicketTypeResponse createTicketType(String eventId, TicketTypeCreationRequest request) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new BusinessException(ErrorCode.EVENT_NOT_FOUND));
        TicketType ticketType = ticketTypeMapper.toTicketType(request);
        ticketType.setEvent(event);
        ticketType.setRemainingQuantity(request.getTotalQuantity());

        ticketTypeRepository.save(ticketType);

        return ticketTypeMapper.toTicketTypeResponse(ticketType);
    }

    @Override
    public TicketTypeResponse updateTicketType(String id, TicketTypeUpdateRequest request) {
        TicketType ticketType = ticketTypeRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.TICKET_TYPE_NOT_FOUND));

        int sold = ticketType.getTotalQuantity() - ticketType.getRemainingQuantity();

        ticketTypeMapper.updateTicketType(ticketType, request);
        ticketType.setRemainingQuantity(request.getTotalQuantity() - sold);

        ticketTypeRepository.save(ticketType);

        return ticketTypeMapper.toTicketTypeResponse(ticketType);
    }

    @Override
    public List<TicketTypeResponse> getAllTicketTypeByEventId(String eventId) {
        if (!eventRepository.existsById(eventId))
            throw new BusinessException(ErrorCode.EVENT_NOT_FOUND);

        return ticketTypeRepository.findAllByEventId(eventId).stream()
                .map(ticketTypeMapper::toTicketTypeResponse)
                .toList();
    }

    @Override
    public TicketTypeResponse getTicketTypeById(String id) {
        TicketType ticketType = ticketTypeRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.TICKET_TYPE_NOT_FOUND));
        return ticketTypeMapper.toTicketTypeResponse(ticketType);
    }

    @Override
    public void deleteTicketType(String id) {
        if (!ticketTypeRepository.existsById(id))
            throw new BusinessException(ErrorCode.TICKET_TYPE_NOT_FOUND);
        ticketTypeRepository.deleteById(id);
    }
}
