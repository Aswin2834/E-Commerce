package com.example.Payment.Service.Kafka;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaProducerConfig {

	 @Bean
	    public NewTopic orderCreatedTopic() {

	        return new NewTopic("order-created",3,(short) 1 );
	               	       
	    }

	    @Bean
	    public NewTopic paymentSuccessTopic() {

	        return new NewTopic( "payment-success",3,(short) 1);
	                	        
	    }

	    @Bean
	    public NewTopic paymentFailedTopic() {

	        return new NewTopic("payment-failed", 3,(short) 1);	        
	    }
	    @Bean
	    public NewTopic orderCancelledTopic() {

	        return new NewTopic( "order-cancelled",  3,(short) 1);
	        
	    }
}