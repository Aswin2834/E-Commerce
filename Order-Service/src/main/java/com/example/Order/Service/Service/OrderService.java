package com.example.Order.Service.Service;

import java.util.List;

import com.example.Order.Service.DTO.OrderRequest;
import com.example.Order.Service.DTO.OrderResponse;

public interface OrderService {

    OrderResponse createOrder(
            OrderRequest request
    );

    OrderResponse getOrderById(
            Long id
    );

    List<OrderResponse> getAllOrders();

    List<OrderResponse> getOrdersByCustomer(
            Long customerId
    );

    void cancelOrder(
            Long id
    );
}
