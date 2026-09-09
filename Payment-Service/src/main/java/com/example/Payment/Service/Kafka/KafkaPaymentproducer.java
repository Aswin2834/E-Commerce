package com.example.Payment.Service.Kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.example.Payment.Service.Event.PaymentFailedEvent;
import com.example.Payment.Service.Event.PaymentSuccessEvent;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class KafkaPaymentproducer 
{
	public KafkaPaymentproducer(KafkaTemplate<String, Object> kafkaTemplate) {
		super();
		this.kafkaTemplate = kafkaTemplate;
	}

	private final KafkaTemplate<String,Object>kafkaTemplate;
	public void sendPaymentSuccess(PaymentSuccessEvent event)
	{
		log.info("Sending payment success event",event);
		 kafkaTemplate.send("payment-success",String.valueOf(event.getOrderId()), event );
	        log.info("Payment success event sent for orderId: {}",
	                event.getOrderId());
	                        
	}
	public void sendPaymentFailed(PaymentFailedEvent event)
	{
		log.info("Sending PaymentFailedEvent: {}",event);

        kafkaTemplate.send("payment-failed",String.valueOf(event.getOrderId()),event );
       
        log.info("Payment failed event sent for orderId: {}",event.getOrderId());
                
                
	}
	
}
