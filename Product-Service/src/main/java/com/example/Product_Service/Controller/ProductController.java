package com.example.Product_Service.Controller;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.Product_Service.DTO.InventoryResponse;
import com.example.Product_Service.DTO.ProductResponse;
import com.example.Product_Service.DTO.Productrequest;
import com.example.Product_Service.Service.InventoryIntegrationService;
import com.example.Product_Service.Service.ProductService;

import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/products")
public class ProductController {

	@Autowired
	private ProductService productService;
	@Autowired
	private InventoryIntegrationService inventoryIntegrationService;
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping("/save")
    
    public ProductResponse createProduct(
            @Valid @RequestBody Productrequest request) {

        return productService.createProduct(request);
    }

    // GET BY ID
	
    @GetMapping("/{id}")
    public ProductResponse getProductById(
            @PathVariable Long id) {

        return productService.getProductById(id);
    }
    @GetMapping("/all")
    public List<ProductResponse> getAllProducts() {

        return productService.getAllProducts();
    }

    // GET BY CATEGORY
    @GetMapping("/category/{category}")
    public List<ProductResponse>
    getProductsByCategory(
            @PathVariable String category) {

        return productService
                .getProductsByCategory(category);
    }

    // SEARCH
    @GetMapping("/search")
    public List<ProductResponse> searchProducts(
            @RequestParam String name) {

        return productService
                .searchProducts(name);
    }

    // UPDATE
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/update/{id}")
    public ProductResponse updateProduct(

            @PathVariable Long id,

            @Valid @RequestBody Productrequest request) {

        return productService
                .updateProduct(id, request);
    }

    // DELETE
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/delete/{id}")
   
    public void deleteProduct(
            @PathVariable Long id) {

        productService.deleteProduct(id);
    }
    
    @GetMapping("/inventory/{id}")
    public InventoryResponse getInventory(
            @PathVariable Long id) {

        return inventoryIntegrationService
                .getInventory(id);
    }

    @GetMapping("/inventory/circuit-breaker/{id}")
    public InventoryResponse
    getInventoryWithCircuitBreaker(
            @PathVariable Long id) {

        return inventoryIntegrationService
                .getInventoryWithCircuitBreaker(id);
    }


  
    @GetMapping("/inventory/retry/{id}")
    public InventoryResponse
    getInventoryWithRetry(
            @PathVariable Long id) {

        return inventoryIntegrationService
                .getInventoryWithRetry(id);
    }


   
    @GetMapping("/inventory/rate-limit/{id}")
    public InventoryResponse
    getInventoryWithRateLimiter(
            @PathVariable Long id) {

        return inventoryIntegrationService
                .getInventoryWithRateLimiter(id);
    }
}
