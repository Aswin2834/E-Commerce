package com.example.Order.Service.DTO;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class ProductResponse {

	private  Long id;

     private String name;

     private String description;

     private double price;

     private String category;

     private Integer stock;

     private boolean active;

	public ProductResponse(Long id, String name, String description, double price, String category, Integer stock,
			boolean active) {
		super();
		this.id = id;
		this.name = name;
		this.description = description;
		this.price = price;
		this.category = category;
		this.stock = stock;
		this.active = active;
	}
     
}
