package com.example.Order.Service.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.Order.Service.DTO.InventoryResponse;

@FeignClient(name="inventory-service")
public interface InventoryClient 
{
	   @GetMapping("/inventory/product/{productId}")
	    InventoryResponse getInventory(
	            @PathVariable Long productId
	    );

	    @PutMapping(
	            "/inventory/product/reserve/{productId}"
	    )
	    InventoryResponse reserveStock(

	            @PathVariable Long productId,

	            @RequestParam int quantity
	    );

	    @PutMapping(
	            "/inventory/product/release/{productId}"
	    )
	    InventoryResponse releaseStock(

	            @PathVariable Long productId,

	            @RequestParam int quantity
	    );
}
