package com.ticketbooking.modules.ticket.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

import com.ticketbooking.modules.ticket.entity.TicketType;

@Repository
public interface TicketTypeRepository extends JpaRepository<TicketType, String> {
    List<TicketType> findAllByEventId(String eventId);
}
