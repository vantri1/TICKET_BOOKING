package com.ticketbooking.modules.ticket.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.ticketbooking.common.entity.BaseEntity;
import com.ticketbooking.modules.event.entity.Event;
import com.ticketbooking.modules.ticket.enums.TicketTypeStatusEnum;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
public class TicketType extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    String id;

    @ManyToOne(fetch = FetchType.LAZY)
    Event event;

    String name;
    String description;
    BigDecimal price;
    int totalQuantity;
    int remainingQuantity;
    LocalDateTime saleStartTime;
    LocalDateTime saleEndTime;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    TicketTypeStatusEnum status = TicketTypeStatusEnum.OFF_SALE;
    int sortOrder;
}
