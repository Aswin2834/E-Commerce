package com.example.Inventory_Service.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.Inventory_Service.DTO.InventoryRequest;
import com.example.Inventory_Service.DTO.InventoryResponse;
import com.example.Inventory_Service.Entity.Inventory;
import com.example.Inventory_Service.Exception.InSufficientStockException;
import com.example.Inventory_Service.Exception.InventoryNotFoundException;
import com.example.Inventory_Service.Repository.InventoryRepository;
@Service
public class InventoryServiceImpl implements InventoryService{

	@Autowired
	 private  InventoryRepository inventoryRepository;
	@Override
	public InventoryResponse createInventory(InventoryRequest request) {
		// TODO Auto-generated method stub
		
		 if (inventoryRepository
	                .findByProductId(request.getProductid())
	                .isPresent()) {

	            throw new IllegalArgumentException(
	                    "Inventory already exists for product: "
	                            + request.getProductid()
	            );
	        }

	        Inventory inventory = Inventory.builder()
	                .productId(
	                        request.getProductid()
	                ).availableQuantity(
	                        request.getAvailableQuantity()
	                        )

	                        .reservedQuantity(
	                                request.getReservedQuantity()
	                        )
	                        .build();
	                Inventory saved = inventoryRepository.save(inventory);
          return mapToResponse(saved);
	}

	@Override
	@Transactional(readOnly = true)
	public InventoryResponse getInventoryByProductId(Long productId) {
		// TODO Auto-generated method stub
		Inventory inventory =
                inventoryRepository
                        .findByProductId(productId)
                        .orElseThrow(() ->
                                new InventoryNotFoundException(
                                        "Inventory not found for product: "
                                                + productId
                                )
                        );
        return mapToResponse(inventory);
		 
	}

	@Override
	@Transactional(readOnly = true)
	public List<InventoryResponse> getAllInventory() {
		// TODO Auto-generated method stub
		return inventoryRepository
        .findAll()
        .stream()
        .map(this::mapToResponse)
        .toList();
	}

	@Override
	public InventoryResponse updateInventory(Long productId, InventoryRequest request) {
		// TODO Auto-generated method stub
		 Inventory inventory =
	                inventoryRepository
	                        .findByProductId(productId)

	                        .orElseThrow(() ->
	                                new InventoryNotFoundException(
	                                        "Inventory not found for product: "
	                                                + productId));
	                              
	        inventory.setAvailableQuantity(
	                request.getAvailableQuantity()
	        );

	        inventory.setReservedQuantity(
	                request.getReservedQuantity()
	        );

	        Inventory updated =inventoryRepository.save(inventory);
	               
	        return mapToResponse(updated);
	}

	@Override
	@Transactional
	public InventoryResponse reserveStock(Long productId, int quantity) {
		// TODO Auto-generated method stub
		if (quantity <= 0) {

            throw new IllegalArgumentException(
                    "Quantity must be greater than 0"
            );
        }

        Inventory inventory =
                inventoryRepository
                        .findByProductId(productId)

                        .orElseThrow(() ->
                                new InventoryNotFoundException(
                                        "Inventory not found for product: "
                                                + productId
                                )
                        );

        if (inventory.getAvailableQuantity()
                < quantity) {

            throw new InSufficientStockException(
                    "Insufficient stock for product: "
                            + productId
            );
        }

        inventory.setAvailableQuantity(
                inventory.getAvailableQuantity()
                        - quantity
        );

        inventory.setReservedQuantity(
                inventory.getReservedQuantity()
                        + quantity
        );

        Inventory updated =inventoryRepository.save(inventory);
                
        return mapToResponse(updated);
	}

	@Override
	@Transactional
	public InventoryResponse releaseStock(Long productId, int quantity) {
		// TODO Auto-generated method stub
		   if (quantity <= 0) {

	            throw new IllegalArgumentException(
	                    "Quantity must be greater than 0"
	            );
	        }

	        Inventory inventory =
	                inventoryRepository
	                        .findByProductId(productId)

	                        .orElseThrow(() ->
	                                new InventoryNotFoundException(
	                                        "Inventory not found for product: "
	                                                + productId
	                                )
	                        );

	        if (inventory.getReservedQuantity()
	                < quantity) {

	            throw new IllegalArgumentException(
	                    "Cannot release more stock than reserved"
	            );
	        }

	        inventory.setReservedQuantity(
	                inventory.getReservedQuantity()
	                        - quantity
	        );

	        inventory.setAvailableQuantity(
	                inventory.getAvailableQuantity()
	                        + quantity
	        );

	        Inventory updated =
	                inventoryRepository.save(inventory);

	        return mapToResponse(updated);
	}

	@Override
	public void deleteInventory(Long productId) {
		// TODO Auto-generated method stub
		Inventory inventory =
                inventoryRepository
                        .findByProductId(productId)
                        .orElseThrow(() ->
                                new InventoryNotFoundException(
                                        "Inventory not found for product: "
                                                + productId
                                ));
                        
        inventoryRepository.delete(inventory);
		
	}
	private InventoryResponse mapToResponse(Inventory inventory) {

        boolean available =inventory.getAvailableQuantity() > 0;

        return new InventoryResponse(

                inventory.getProductId(),

                inventory.getAvailableQuantity(),

                inventory.getReservedQuantity(),

                available);
    }

}
