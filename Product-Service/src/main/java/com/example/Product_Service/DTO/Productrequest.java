package com.example.Product_Service.DTO;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class Productrequest 
{
	 @NotBlank(message = "Product name is required")
	private String name;
	private String description;
	 @NotNull(message = "Price is required")
     @DecimalMin( value = "0.01",message = "Price must be greater than 0")
	private Double price;
	@NotBlank(message = "Category name is required")
	private String category;
	@Min(value = 0,message = "Stock cannot be negative")
	private  Integer stock;
	
}
