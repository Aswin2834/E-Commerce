package com.example.Inventory_Service.Controller;


import com.example.Inventory_Service.DTO.InventoryRequest;
import com.example.Inventory_Service.DTO.InventoryResponse;
import com.example.Inventory_Service.DTO.ProductResponse;
import com.example.Inventory_Service.Service.InventoryService;
import com.example.Inventory_Service.Service.ProductIntegrationService;
import com.example.Inventory_Service.Client.ProductClient;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;
    private final ProductIntegrationService product;
    private final ProductClient productClient;


    // =====================================================
    // CREATE INVENTORY
    // =====================================================

    @PostMapping("/save")
    public InventoryResponse createInventory(
            @Valid @RequestBody InventoryRequest request) {

        return inventoryService.createInventory(request);
    }


    // =====================================================
    // GET INVENTORY BY PRODUCT ID
    // =====================================================

    @GetMapping("/product/{productId}")
    public InventoryResponse getInventory(
            @PathVariable("productId") Long productId) {

        return inventoryService.getInventoryByProductId(productId);
    }


    // =====================================================
    // GET ALL INVENTORY
    // =====================================================

    @GetMapping("/all")
    public List<InventoryResponse> getAllInventory() {

        return inventoryService.getAllInventory();
    }


    // =====================================================
    // UPDATE INVENTORY
    // =====================================================

    @PutMapping("/product/{productId}")
    public InventoryResponse updateInventory(
            @PathVariable("productId") Long productId,
            @Valid @RequestBody InventoryRequest request) {

        return inventoryService.updateInventory(
                productId,
                request
        );
    }


    // =====================================================
    // RESERVE STOCK
    // =====================================================

    @PutMapping("/product/reserve/{productId}")
    public InventoryResponse reserveStock(
            @PathVariable("productId") Long productId,
            @RequestParam("quantity") int quantity) {

        return inventoryService.reserveStock(
                productId,
                quantity
        );
    }


    // =====================================================
    // RELEASE STOCK
    // =====================================================

    @PutMapping("/product/release/{productId}")
    public InventoryResponse releaseStock(
            @PathVariable("productId") Long productId,
            @RequestParam("quantity") int quantity) {

        return inventoryService.releaseStock(
                productId,
                quantity
        );
    }


    // =====================================================
    // DELETE INVENTORY
    // =====================================================

    @DeleteMapping("/product/{productId}")
    public void deleteInventory(
            @PathVariable("productId") Long productId) {

        inventoryService.deleteInventory(productId);
    }


    // =====================================================
    // PRODUCT SERVICE - CIRCUIT BREAKER
    // =====================================================

    @GetMapping("/integration/{productId}/circuit-breaker")
    public ProductResponse getProductWithCircuitBreaker(
            @PathVariable("productId") Long productId) {

        return product.getProduct(productId);
    }


    // =====================================================
    // PRODUCT SERVICE - RETRY
    // =====================================================

    @GetMapping("/integration/{productId}/retry")
    public ProductResponse getProductWithRetry(
            @PathVariable("productId") Long productId) {

        return product.getProductWithRetry(productId);
    }


    // =====================================================
    // INVENTORY - RATE LIMITER
    // =====================================================

    @GetMapping("/integration/{productId}/rate-limit")
    public InventoryResponse checkInventoryWithRateLimiter(
            @PathVariable("productId") Long productId) {

        return product.checkInventory(productId);
    }


    // =====================================================
    // PRODUCT SERVICE DIRECT FEIGN TEST
    // =====================================================

    @GetMapping("/product-service/{id}")
    public ProductResponse getProduct(
            @PathVariable("id") Long id) {

        return productClient.getProduct(id);
    }
}