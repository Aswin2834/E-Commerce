package com.example.Order.Service.Service;


import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.Order.Service.DTO.InventoryResponse;
import com.example.Order.Service.DTO.OrderItemRequest;
import com.example.Order.Service.DTO.OrderItemResponse;
import com.example.Order.Service.DTO.OrderRequest;
import com.example.Order.Service.DTO.OrderResponse;
import com.example.Order.Service.DTO.ProductResponse;
import com.example.Order.Service.Entity.Order;
import com.example.Order.Service.Entity.OrderItem;
import com.example.Order.Service.Enum.OrderStatus;
import com.example.Order.Service.Event.OrderCancelledEvent;
import com.example.Order.Service.Event.OrderCreatedEvent;
import com.example.Order.Service.Exception.OrderNotFoundException;
import com.example.Order.Service.Repository.OrderRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    private final OrderIntegrationService integrationService;

    // Kafka producer only
    private final KafkaOrderProducer kafkaOrderProducer;

    @Override
    @Transactional
    public OrderResponse createOrder(OrderRequest request) {

        Order order = Order.builder()

                .customerId( request.getCustomerId() )
              .status( OrderStatus.CREATED)
         
                .createdAt(
                        LocalDateTime.now()
                )

                .totalAmount(0)

                .items(
                        new ArrayList<>()
                )

                .build();


        double total = 0;


        for (OrderItemRequest item :
                request.getItems()) {

            // Get Product using OpenFeign
          

            ProductResponse product =integrationService.getProductWithCircuitBreaker(
                    item.getProductId());

            if (!product.isActive()) {

           throw new IllegalArgumentException( "Product unavailable: "+ item.getProductId());
               
            }
           
            // Check Inventory
           
            InventoryResponse inventory =
                    integrationService
                            .getInventory(
                                    item.getProductId()
                            );


            if (!inventory.isAvailable()
                    ||
                    inventory.getAvailableQuantity()
                            < item.getQuantity()) {

                throw new IllegalArgumentException(
                        "Insufficient inventory for product: "
                                + item.getProductId()
                );
            }


            // ---------------------------------------------
            // Create Order Item
            // ---------------------------------------------

            OrderItem orderItem =
                    OrderItem.builder().productId( product.getId())
                         .quantity(  item.getQuantity())
                            .price( product.getPrice())
                            .order(order)

                            .build();

            order.getItems().add(orderItem);
                    
            total += product.getPrice() * item.getQuantity();
                                      
        }


        order.setTotalAmount(total);


        // ---------------------------------------------
        // Save Order
        // ---------------------------------------------

        Order savedOrder =
                orderRepository.save(order);


        // ---------------------------------------------
        // Publish Kafka Event
        // ---------------------------------------------

        OrderCreatedEvent event =
                new OrderCreatedEvent(

                        savedOrder.getId(),

                        savedOrder.getCustomerId(),

                        savedOrder.getTotalAmount(),

                        "ORDER_CREATED"
                );


       kafkaOrderProducer.sendOrderCreated(event);


        return mapToResponse(savedOrder);
    }


    // =====================================================
    // GET BY ID
    // =====================================================

    @Override
    @Transactional(readOnly = true)
    public OrderResponse getOrderById(
            Long id) {

        Order order =
                orderRepository
                        .findById(id)

                        .orElseThrow(() ->
                                new OrderNotFoundException(
                                        "Order not found: "
                                                + id
                                )
                        );

        return mapToResponse(order);
    }


    // =====================================================
    // GET ALL
    // =====================================================

    @Override
    @Transactional(readOnly = true)
    public List<OrderResponse>getAllOrders() {

        return orderRepository
                .findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    // =====================================================
    // CUSTOMER ORDERS
    // =====================================================

    @Override
    @Transactional(readOnly = true)
    public List<OrderResponse>getOrdersByCustomer(Long customerId) {

        return orderRepository
                .findByCustomerId(customerId)

                .stream()

                .map(this::mapToResponse)

                .toList();
    }


    // =====================================================
    // CANCEL ORDER
    // =====================================================

    @Override
    @Transactional
    public void cancelOrder(Long id) {

        Order order =
                orderRepository
                        .findById(id)

                        .orElseThrow(() ->
                                new OrderNotFoundException(
                                        "Order not found: "
                                                + id));

        order.setStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);

        OrderCancelledEvent event =
                new OrderCancelledEvent(

                        order.getId(),

                        order.getCustomerId(),

                        order.getTotalAmount(),

                        "ORDER_CANCELLED");

        kafkaOrderProducer.sendOrderCancelled(event);
    }


    private OrderResponse mapToResponse(
            Order order) {

        List<OrderItemResponse> items =
                order.getItems()

                        .stream()

                        .map(item ->
                                new OrderItemResponse(

                                        item.getProductId(),

                                        item.getQuantity(),

                                        item.getPrice()
                                )
                        )

                        .toList();


        return new OrderResponse(

                order.getId(),

                order.getCustomerId(),

                order.getTotalAmount(),

                order.getStatus(),

                order.getCreatedAt(),

                items
        );
    }


	
}