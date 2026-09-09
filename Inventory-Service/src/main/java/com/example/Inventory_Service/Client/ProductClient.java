package com.example.Inventory_Service.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.Inventory_Service.DTO.ProductResponse;

@FeignClient(name = "PRODUCT-SERVICE")
public interface ProductClient {


    @GetMapping("/products/{id}")
    ProductResponse getProduct(
            @PathVariable Long id
    );
}
