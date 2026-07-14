package com.ticketbooking.modules.event.entity;

import java.time.LocalDateTime;

import com.ticketbooking.common.entity.BaseEntity;
import com.ticketbooking.modules.event.enums.EventStatusEnum;
import com.ticketbooking.modules.user.entity.User;

import jakarta.persistence.Entity;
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
public class Event extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    String id;
    String name;
    String description;

    @ManyToOne
    User organizer;

    String location;
    LocalDateTime startTime;
    LocalDateTime endTime;
    LocalDateTime saleStartTime;
    LocalDateTime saleEndTime;

    @Builder.Default
    EventStatusEnum status = EventStatusEnum.DRAFT;
}
