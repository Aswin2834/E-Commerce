package com.example.Product_Service.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

@Entity
@Data
@Builder
@Table(name="products")
public class Product 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	@NotBlank(message = "Name should be filled")
	private String name;
	private String description;
	
	private double price;
	private String category;
	private int stock;
    private boolean active;
	public Product(long id, @NotBlank(message = "Name should be filled") String name, String description, double price,
			String category, int stock, boolean active) {
		super();
		this.id = id;
		this.name = name;
		this.description = description;
		this.price = price;
		this.category = category;
		this.stock = stock;
		this.active = active;
		
	}
	public Product() {
		super();
	}
	
    
}
