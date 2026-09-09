package com.example.Order.Service.Service;





import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import com.example.Order.Service.Client.InventoryClient;
import com.example.Order.Service.Client.ProductClient;
import com.example.Order.Service.DTO.InventoryResponse;
import com.example.Order.Service.DTO.ProductResponse;

@Service
@RequiredArgsConstructor
public class OrderIntegrationService {

    private final ProductClient productClient;

    private final InventoryClient inventoryClient;


    // =====================================================
    // CIRCUIT BREAKER - PRODUCT
    // =====================================================

    @CircuitBreaker(
            name = "productService",
            fallbackMethod = "productCircuitBreakerFallback"
    )
    public ProductResponse getProductWithCircuitBreaker(
            Long productId) {

        return productClient.getProduct(productId);
    }


    public ProductResponse productCircuitBreakerFallback(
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
                "UNKNOWN",
                0,
                false
        );
    }


    // =====================================================
    // RETRY - PRODUCT
    // =====================================================

    @Retry(
            name = "productService",
            fallbackMethod = "productRetryFallback"
    )
    public ProductResponse getProductWithRetry(
            Long productId) {

        return productClient.getProduct(productId);
    }


    public ProductResponse productRetryFallback(
            Long productId,
            Throwable throwable) {

    	 System.out.println(
    	            "Retry fallback executed"
    	    );

    	    System.out.println(
    	            "Reason: " + throwable.getMessage()
    	    );

        return new ProductResponse(
                productId,
                "UNKNOWN",
                "Product service failed after retry",
                0.0,
                "UNKNOWN",
                0,
                false
        );
    }


    // =====================================================
    // RATE LIMITER - INVENTORY
    // =====================================================

    @RateLimiter(
            name = "inventoryService",
            fallbackMethod = "inventoryRateLimiterFallback"
    )
    public InventoryResponse
    getInventoryWithRateLimiter(
            Long productId) {

        return inventoryClient
                .getInventory(productId);
    }


    public InventoryResponse
    inventoryRateLimiterFallback(
            Long productId,
            Throwable throwable) {

    	 System.out.println(
    	            "RateLimiter fallback executed"
    	    );

    	    System.out.println(
    	            "Reason: " + throwable.getMessage()
    	    );

        return new InventoryResponse(
                productId,
                0,
                0,
                false
        );
    }


    // =====================================================
    // NORMAL INVENTORY
    // =====================================================

    public InventoryResponse getInventory(
            Long productId) {

        return inventoryClient
                .getInventory(productId);
    }


    // =====================================================
    // RESERVE INVENTORY
    // =====================================================

    public InventoryResponse reserveInventory(

            Long productId,

            int quantity) {

        return inventoryClient
                .reserveStock(
                        productId,
                        quantity
                );
    }


    // =====================================================
    // RELEASE INVENTORY
    // =====================================================

    public InventoryResponse releaseInventory(

            Long productId,

            int quantity) {

        return inventoryClient
                .releaseStock(
                        productId,
                        quantity
                );
    }
}