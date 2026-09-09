package com.example.Order.Service.DTO;

import java.time.LocalDateTime;
import java.util.List;

import com.example.Order.Service.Enum.OrderStatus;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class OrderResponse {

	private Long id;

    private Long customerId;

    private Double totalAmount;

    private OrderStatus status;

    private LocalDateTime createdAt;

    private List<OrderItemResponse> items;

	public OrderResponse(Long id, Long customerId, Double totalAmount, OrderStatus status, LocalDateTime createdAt,
			List<OrderItemResponse> items) {
		super();
		this.id = id;
		this.customerId = customerId;
		this.totalAmount = totalAmount;
		this.status = status;
		this.createdAt = createdAt;
		this.items = items;
	}
    
}
