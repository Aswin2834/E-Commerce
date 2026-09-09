package com.example.Payment.Service.Event;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class PaymentFailedEvent 
{
	  private Long orderId;

	    private String paymentId;

	    private Double amount;

	    private String reason;

	    private String status;

		public PaymentFailedEvent(Long orderId, String paymentId, Double amount, String reason, String status) {
			super();
			this.orderId = orderId;
			this.paymentId = paymentId;
			this.amount = amount;
			this.reason = reason;
			this.status = status;
		}
	    
}
