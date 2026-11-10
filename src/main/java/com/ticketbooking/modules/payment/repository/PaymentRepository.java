package com.ticketbooking.modules.payment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.ticketbooking.modules.payment.entity.Payment;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, String> {

    Optional<Payment> findByTransactionNo(String transactionNo);
}
