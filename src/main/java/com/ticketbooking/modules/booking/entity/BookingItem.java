package com.ticketbooking.modules.booking.entity;

import java.math.BigDecimal;

import com.ticketbooking.common.entity.BaseEntity;
import com.ticketbooking.modules.ticket.entity.TicketType;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BookingItem extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    String id;

    @ManyToOne(fetch = FetchType.LAZY)
    Booking booking;

    @ManyToOne(fetch = FetchType.LAZY)
    TicketType ticketType;

    int quantity;

    BigDecimal unitPrice;

    BigDecimal subTotal;
}
