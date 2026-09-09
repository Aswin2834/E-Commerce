package com.example.Payment.Service.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Payment.Service.Entity.Payment;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> 
{
	Optional<Payment>findByOrderId (Long orderId);
}
