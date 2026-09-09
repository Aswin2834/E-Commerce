package com.example.Product_Service.Service;


import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Product_Service.Client.InventoryClient;
import com.example.Product_Service.DTO.InventoryResponse;

@Service
@RequiredArgsConstructor
public class InventoryIntegrationService {
	@Autowired
    private  InventoryClient inventoryClient;


    // =====================================================
    // 1. NORMAL OPENFEIGN API
    // =====================================================

    public InventoryResponse getInventory(Long productId) {

        return inventoryClient.getInventory(productId);
    }


    // =====================================================
    // 2. CIRCUIT BREAKER API
    // =====================================================

    @CircuitBreaker(
            name = "inventoryCircuitBreaker",
            fallbackMethod = "circuitBreakerFallback"
    )
    public InventoryResponse getInventoryWithCircuitBreaker(
            Long productId) {

        return inventoryClient.getInventory(productId);
    }


    // CIRCUIT BREAKER FALLBACK

    public InventoryResponse circuitBreakerFallback(
            Long productId,
            Throwable throwable) {

        System.out.println(
                "Circuit Breaker fallback executed"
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
    // 3. RETRY API
    // =====================================================

    @Retry(
            name = "inventoryRetry",
            fallbackMethod = "retryFallback"
    )
    public InventoryResponse getInventoryWithRetry(
            Long productId) {

        return inventoryClient.getInventory(productId);
    }


    // RETRY FALLBACK

    public InventoryResponse retryFallback(
            Long productId,
            Throwable throwable) {

        System.out.println(
                "Retry fallback executed"
        );

        System.out.println(
                "All retry attempts failed"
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
    // 4. RATE LIMITER API
    // =====================================================

    @RateLimiter(
            name = "inventoryRateLimiter",
            fallbackMethod = "rateLimiterFallback"
    )
    public InventoryResponse getInventoryWithRateLimiter(
            Long productId) {

        return inventoryClient.getInventory(productId);
    }


    // RATE LIMITER FALLBACK

    public InventoryResponse rateLimiterFallback(
            Long productId,
            Throwable throwable) {

        System.out.println(
                "Rate Limiter fallback executed"
        );

        System.out.println(
                "Request rejected because rate limit exceeded"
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
}