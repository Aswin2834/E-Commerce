package com.example.Payment.Service.Event;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class OrderCreatedEvent {

	private Long orderId;

    private Long customerId;

    private Double totalAmount;

    private String eventType;

	public OrderCreatedEvent(Long orderId, Long customerId, Double totalAmount, String eventType) {
		super();
		this.orderId = orderId;
		this.customerId = customerId;
		this.totalAmount = totalAmount;
		this.eventType = eventType;
	}
    
}
