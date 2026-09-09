package com.example.Payment.Service.Event;

import lombok.Data;

@Data

public class PaymentSuccessEvent 
{
	    private Long orderId;

	    private String paymentId;

	    private Double amount;

	    private String status;

		public PaymentSuccessEvent(Long orderId, String paymentId, Double amount, String status) {
			super();
			this.orderId = orderId;
			this.paymentId = paymentId;
			this.amount = amount;
			this.status = status;
		}
	    
}
