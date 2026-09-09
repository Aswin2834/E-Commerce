package com.example.Inventory_Service.Service;

import java.util.List;

import com.example.Inventory_Service.DTO.InventoryRequest;
import com.example.Inventory_Service.DTO.InventoryResponse;

public interface InventoryService 
{
	  InventoryResponse createInventory(InventoryRequest request);

	    InventoryResponse getInventoryByProductId(Long productId);

	    List<InventoryResponse> getAllInventory();

	    InventoryResponse updateInventory( Long productId,InventoryRequest request);
	           
	    InventoryResponse reserveStock(
	            Long productId,
	            int quantity
	    );

	    InventoryResponse releaseStock(
	            Long productId,
	            int quantity
	    );

	    void deleteInventory( Long productId );
	          
}
