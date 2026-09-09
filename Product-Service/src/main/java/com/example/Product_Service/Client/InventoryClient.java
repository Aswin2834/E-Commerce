package com.example.Product_Service.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.Product_Service.DTO.InventoryResponse;

@FeignClient(name="inventory-service")
public interface InventoryClient 
{
	   @GetMapping("/product/{productId}")
	    InventoryResponse getInventory(
	            @PathVariable Long productId
	    );
}
