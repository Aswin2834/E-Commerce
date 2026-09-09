package com.example.Order.Service.Event;

import lombok.Data;

@Data
public class OrderCancelledEvent {

	private Long orderId;

    private Long customerId;

    private Double totalAmount;

    private String eventType;

	public OrderCancelledEvent(Long orderId, Long customerId, Double totalAmount, String eventType) {
		super();
		this.orderId = orderId;
		this.customerId = customerId;
		this.totalAmount = totalAmount;
		this.eventType = eventType;
	}
    
}
