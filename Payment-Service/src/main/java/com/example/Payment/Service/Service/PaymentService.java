package com.example.Payment.Service.Service;

import java.util.List;

import com.example.Payment.Service.DTO.PaymentResponse;

public interface PaymentService 
{
	 PaymentResponse processPayment(Long orderId,Long customerId, Double amount,String paymentMethod);

	    PaymentResponse getPaymentById(Long id);

	    PaymentResponse getPaymentByOrderId(Long orderId);

	    List<PaymentResponse> getAllPayments();
}
