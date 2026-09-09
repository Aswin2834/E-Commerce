package com.example.Payment.Service.DTO;

import java.time.LocalDateTime;

import com.example.Payment.Service.Enum.PaymentStatus;
import lombok.Data;

@Data
public class PaymentResponse 
{
	 private Long id;

	    private Long orderId;
	   
	    private Long customerId;
	    
	    private Double amount;

	    private PaymentStatus status;
	   
	    private String paymentMethod;

	    private String transactionId;

	    private String failureReason;

	    private LocalDateTime createdAt;

		public PaymentResponse(Long id, Long orderId, Long customerId, Double amount, PaymentStatus status,
				String paymentMethod, String transactionId, String failureReason, LocalDateTime createdAt) {
			super();
			this.id = id;
			this.orderId = orderId;
			this.customerId = customerId;
			this.amount = amount;
			this.status = status;
			this.paymentMethod = paymentMethod;
			this.transactionId = transactionId;
			this.failureReason = failureReason;
			this.createdAt = createdAt;
		}
	    
}
