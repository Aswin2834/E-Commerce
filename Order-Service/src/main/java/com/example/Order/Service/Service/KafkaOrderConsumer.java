package com.example.Order.Service.Service;


import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.Order.Service.Event.PaymentFailedEvent;
import com.example.Order.Service.Event.PaymentSuccessEvent;

@Service
@Slf4j
public class KafkaOrderConsumer {

    @KafkaListener( topics = "payment-success", groupId = "order-service-payment-group")
                     
    public void consumePaymentSuccess(PaymentSuccessEvent event) {
            
        log.info( "Payment success event received: {}", event );           
       

        log.info( "Order ID: {}", event.getOrderId() );
        log.info("Payment ID: {}", event.getPaymentId() );

        log.info("Payment Status: {}",event.getStatus());
                
    }


    @KafkaListener(topics = "payment-failed",
            
            groupId = "order-service-payment-group"
    )
    public void consumePaymentFailed( PaymentFailedEvent event) {
           

        log.info("Payment failed event received: {}",event);

        log.info("Order ID: {}",event.getOrderId());
                
        log.info( "Reason: {}", event.getReason());

    }
}