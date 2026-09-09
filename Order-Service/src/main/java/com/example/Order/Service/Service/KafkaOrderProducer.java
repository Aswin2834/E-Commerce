package com.example.Order.Service.Service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.example.Order.Service.Event.OrderCancelledEvent;
import com.example.Order.Service.Event.OrderCreatedEvent;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaOrderProducer {

	private static final String TOPIC = "order-created";
           
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void sendOrderCreated(OrderCreatedEvent event) {

        log.info("Sending OrderCreatedEvent: {}", event);

        kafkaTemplate.send("order-created", String.valueOf(event.getOrderId()),event);
 
        log.info("OrderCreatedEvent sent for orderId: {}",event.getOrderId() );
                              
    }

    public void sendPaymentRequest(OrderCreatedEvent event) {

        log.info( "Sending payment request for orderId: {}",event.getOrderId());

        kafkaTemplate.send( "order-created",  String.valueOf(event.getOrderId()),event);
  
    }
    public void sendOrderCancelled(OrderCancelledEvent event) {

        kafkaTemplate.send("order-cancelled", String.valueOf(event.getOrderId()),event );
 
        log.info( "Order cancelled event sent for orderId: {}",event.getOrderId());
                
               
        
    }
}
