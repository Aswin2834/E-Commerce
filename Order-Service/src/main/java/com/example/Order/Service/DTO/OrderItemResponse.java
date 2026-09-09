package com.example.Order.Service.DTO;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class OrderItemResponse {

	private Long productId;

    private Integer quantity;

    private Double price;

	public OrderItemResponse(Long productId, Integer quantity, Double price) {
		super();
		this.productId = productId;
		this.quantity = quantity;
		this.price = price;
	}
    
}
