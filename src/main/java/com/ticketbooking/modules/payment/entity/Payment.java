package com.ticketbooking.modules.payment.entity;

import java.math.BigDecimal;

import org.hibernate.annotations.UuidGenerator;

import com.ticketbooking.common.entity.BaseEntity;
import com.ticketbooking.modules.booking.entity.Booking;
import com.ticketbooking.modules.payment.enums.PaymentMethodEnum;
import com.ticketbooking.modules.payment.enums.PaymentStatusEnum;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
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
public class Payment extends BaseEntity {
    @Id
    @UuidGenerator(style = UuidGenerator.Style.TIME)
    String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false)
    Booking booking;

    @Column(nullable = false)
    BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    PaymentStatusEnum status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    PaymentMethodEnum paymentMethod;

    String transactionNo;

    String bankCode;
}
