package com.example.Inventory_Service.Service;


import com.example.Inventory_Service.Client.ProductClient;
import com.example.Inventory_Service.DTO.InventoryResponse;
import com.example.Inventory_Service.DTO.ProductResponse;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductIntegrationService {

    private final ProductClient productClient;
    private final InventoryService inventoryService;


    @CircuitBreaker(
            name = "productServiceCircuitBreaker",
            fallbackMethod = "productFallback"
    )
    public ProductResponse getProduct(
            Long productId) {

        return productClient.getProduct(productId);
    }


    public ProductResponse productFallback(
            Long productId,
            Throwable throwable) {

    	   System.out.println(
                   "Circuit Breaker fallback executed"
           );

           System.out.println(
                   "Reason: " + throwable.getMessage()
           );
        return new ProductResponse(
                productId,
                "UNKNOWN",
                "Product service unavailable",
                0.0,
                "UNKNOWN"
        );
    }
    @Retry(
            name = "productServiceRetry",
            fallbackMethod = "retryFallback"
    )
    public ProductResponse getProductWithRetry(
            Long productId) {

        return productClient.getProduct(productId);
    }


    public ProductResponse retryFallback(
            Long productId,
            Throwable throwable) {

        return new ProductResponse(
                productId,
                "UNKNOWN",
                "Product service failed after retries",
                0.0,
                "UNKNOWN"
        );
    }
    @RateLimiter(
            name = "inventoryRateLimiter",
            fallbackMethod = "rateLimiterFallback"
    )
    public InventoryResponse checkInventory(
            Long productId) {

        return inventoryService
                .getInventoryByProductId(productId);
    }


    public InventoryResponse rateLimiterFallback(
            Long productId,
            Throwable throwable) {

        System.out.println(
                "Rate Limiter fallback executed"
        );

        System.out.println(
                "Request rejected because rate limit exceeded"
        );

        return new InventoryResponse(
                productId,
                0,
                0,
                false
        );
    }
}