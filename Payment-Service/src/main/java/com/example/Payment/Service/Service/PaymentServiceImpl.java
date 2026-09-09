package com.example.Payment.Service.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Payment.Service.DTO.PaymentResponse;
import com.example.Payment.Service.Entity.Payment;
import com.example.Payment.Service.Enum.PaymentStatus;
import com.example.Payment.Service.Exception.PaymentNotFoundException;
import com.example.Payment.Service.Repository.PaymentRepository;

import jakarta.transaction.Transactional;

@Service
public class PaymentServiceImpl implements PaymentService{

	@Autowired
	private PaymentRepository paymentrepository;
	@Override
	@Transactional
	public PaymentResponse processPayment(Long orderId, Long customerId, Double amount, String paymentMethod) {
		// TODO Auto-generated method stub
		 Payment payment = new Payment();

	        payment.setOrderId(orderId);

	        payment.setCustomerId(customerId);

	        payment.setAmount(amount);

	        payment.setPaymentMethod(paymentMethod);

	        payment.setCreatedAt(LocalDateTime.now());
	        if(amount!=null && amount>0)	        	
	        {
	        	payment.setStatus( PaymentStatus.SUCCESS);	                   	          
	            payment.setTransactionId( "TXN-" + UUID.randomUUID());                   
	        }
	        else {

	            payment.setStatus(   PaymentStatus.FAILED );
	            payment.setFailureReason("Invalid payment amount");
	        }
	        Payment saved= paymentrepository.save(payment);
		return mapToResponse(payment);
	}

	@Override
	public PaymentResponse getPaymentById(Long id) {
		// TODO Auto-generated method stub
		 Payment payment =
	                paymentrepository
	                        .findById(id)
	                        .orElseThrow(() -> new PaymentNotFoundException(
                                    "Payment not found for order: "+ id));
	                               	                               
	        return mapToResponse(payment);
	}

	@Override
	public PaymentResponse getPaymentByOrderId(Long orderId) {
		// TODO Auto-generated method stub
		Payment payment =
                paymentrepository
                        .findById(orderId)
                        .orElseThrow(() -> new PaymentNotFoundException(
                                "Payment not found for order: "+ orderId));
                                                              
        return mapToResponse(payment);
	}

	@Override
	public List<PaymentResponse> getAllPayments() {
		// TODO Auto-generated method stub
		 return paymentrepository
	                .findAll()
	                .stream()
	                .map(this::mapToResponse)
	                .toList();
		
	}
	 private PaymentResponse mapToResponse(Payment payment) 
	 {
		 return new PaymentResponse( payment.getId(),

	                payment.getOrderId(), payment.getCustomerId(),payment.getAmount(),
	                payment.getStatus(),payment.getPaymentMethod(),payment.getTransactionId(),
	                payment.getFailureReason(),payment.getCreatedAt());                
	 }
	          
}
