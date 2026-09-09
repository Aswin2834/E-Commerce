package com.example.Order.Service.Controller;



import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;

import org.springframework.web.bind.annotation.*;

import com.example.Order.Service.DTO.OrderRequest;
import com.example.Order.Service.DTO.OrderResponse;
import com.example.Order.Service.Service.OrderIntegrationService;
import com.example.Order.Service.Service.OrderService;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    private final OrderIntegrationService
            integrationService;


    // =====================================================
    // CREATE ORDER
    // =====================================================

    @PostMapping("/save")
    
    public OrderResponse createOrder(

            @Valid
            @RequestBody OrderRequest request) {

        return orderService
                .createOrder(request);
    }


    // =====================================================
    // GET ORDER
    // =====================================================

    @GetMapping("/{id}")
    public OrderResponse getOrder(
            @PathVariable Long id) {

        return orderService
                .getOrderById(id);
    }


    // =====================================================
    // GET ALL
    // =====================================================

    @GetMapping("/all")
    public List<OrderResponse> getAllOrders() {

        return orderService
                .getAllOrders();
    }


    // =====================================================
    // CUSTOMER ORDERS
    // =====================================================

    @GetMapping("/customer/{customerId}")
    public List<OrderResponse>
    getCustomerOrders(
            @PathVariable Long customerId) {

        return orderService
                .getOrdersByCustomer(customerId);
    }


    // =====================================================
    // CANCEL
    // =====================================================

    @PutMapping("/cancel/{id}")
   
    public void cancelOrder(
            @PathVariable Long id) {

        orderService.cancelOrder(id);
    }


    // =====================================================
    // CIRCUIT BREAKER
    // =====================================================

    @GetMapping(
            "/product/circuit-breaker/{productId}"
    )
    public Object productCircuitBreaker(
            @PathVariable Long productId) {

        return integrationService
                .getProductWithCircuitBreaker(
                        productId
                );
    }


    // =====================================================
    // RETRY
    // =====================================================

    @GetMapping(
            "/product/retry/{productId}"
    )
    public Object productRetry(
            @PathVariable Long productId) {

        return integrationService
                .getProductWithRetry(
                        productId
                );
    }


    // =====================================================
    // RATE LIMITER
    // =====================================================

    @GetMapping(
            "/inventory/rate-limit/{productId}"
    )
    public Object inventoryRateLimiter(
            @PathVariable Long productId) {

        return integrationService
                .getInventoryWithRateLimiter(
                        productId
                );
    }
}