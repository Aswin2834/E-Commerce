package com.example.Inventory_Service.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class InventoryRequest {

	@NotNull(message="product id is required")
	private Long productid;
	@Min(value=0,message="Available quantity can't be negative")
	private Integer availableQuantity;
	@Min(value=0,message="Reserved quantity can't be negative")
	private Integer  reservedQuantity;
}
