package com.example.Payment.Service.Kafka;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.Payment.Service.DTO.PaymentResponse;
import com.example.Payment.Service.Event.OrderCreatedEvent;
import com.example.Payment.Service.Event.PaymentFailedEvent;
import com.example.Payment.Service.Event.PaymentSuccessEvent;
import com.example.Payment.Service.Service.PaymentService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class KafkaPaymentConsumer 
{
	@Autowired
	private PaymentService paymentservice;
	@Autowired
	private  KafkaPaymentproducer kafkapaymentproducer;
	
	 @KafkaListener(
	            topics = "order-created",
	            groupId = "payment-service-group",
	            containerFactory = "kafkaListenerContainerFactory"
	    )
	    public void consumeOrderCreated(
	            OrderCreatedEvent event) {

	        log.info("OrderCreatedEvent received: {}",event );
	                
	        PaymentResponse paymentResponse =
	                paymentservice.processPayment(

	                        event.getOrderId(),

	                        event.getCustomerId(),

	                        event.getTotalAmount(),

	                        "CARD");

	        if (paymentResponse.getStatus().name()
	                
	                .equals("SUCCESS")) {


	            PaymentSuccessEvent successEvent =new PaymentSuccessEvent(
	                            event.getOrderId(),

	                            paymentResponse.getTransactionId(),

	                            paymentResponse.getAmount(),"SUCCESS");

	            kafkapaymentproducer.sendPaymentSuccess(successEvent);

	            log.info("Payment SUCCESS for orderId: {}",event.getOrderId());

	        }

	        else {
	            PaymentFailedEvent failedEvent = new PaymentFailedEvent(
	                   
	                            event.getOrderId(),

	                            paymentResponse.getTransactionId(),

	                            paymentResponse.getAmount(),

	                            paymentResponse.getFailureReason(),"FAILED");

	            kafkapaymentproducer.sendPaymentFailed( failedEvent);
 
	            log.info("Payment FAILED for orderId: {}",event.getOrderId());

	        }
	    }
}
