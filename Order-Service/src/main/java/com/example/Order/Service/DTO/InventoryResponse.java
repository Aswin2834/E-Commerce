package com.example.Order.Service.DTO;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class InventoryResponse 
{
	 private Long productId;

     private Integer availableQuantity;

     private Integer reservedQuantity;

     private boolean available;

	public InventoryResponse(Long productId, Integer availableQuantity, Integer reservedQuantity, boolean available) {
		super();
		this.productId = productId;
		this.availableQuantity = availableQuantity;
		this.reservedQuantity = reservedQuantity;
		this.available = available;
	}
     
}
