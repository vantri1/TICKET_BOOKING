package com.ticketbooking.modules.event.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ticketbooking.modules.event.entity.Event;

@Repository
public interface EventRepository extends JpaRepository<Event, String> {

}
