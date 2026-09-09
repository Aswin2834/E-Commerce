package com.example.Order.Service.Config;


import java.time.LocalDateTime;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.example.Order.Service.Entity.Order;
import com.example.Order.Service.Enum.OrderStatus;
import com.example.Order.Service.Repository.OrderRepository;



@Component
public class OrderScheduler {
	private final OrderRepository orderrepository;
	 private static final Logger logger =LoggerFactory.getLogger(OrderScheduler.class);
	            
	public OrderScheduler(OrderRepository orderrepository) {
		super();
		this.orderrepository = orderrepository;
	}
	  @Scheduled(fixedRate = 60000)
	    public void checkPendingOrders() {

	        logger.info("Order Scheduler Started");

	        List<Order> pendingOrders =
	                orderrepository.findByStatus(OrderStatus.PAYMENT_PENDING);

	        logger.info(
	                "Pending orders found: {}",
	                pendingOrders.size());
	        

	        for (Order order : pendingOrders) {

	            logger.info("Checking Order ID: {}",  order.getId());
	                    
	                  
	            	         
	        }

	        logger.info("Order Scheduler Completed");
	    }
	  @Scheduled(fixedDelay = 60000)
	  public void cancelExpiredOrders() {

		    LocalDateTime expiryTime =
		            LocalDateTime.now().minusMinutes(1);

		    List<Order> expiredOrders =
		            orderrepository.findExpiredOrders(expiryTime);

		    for (Order order : expiredOrders) {

		        order.setStatus(OrderStatus.CANCELLED);

		        orderrepository.save(order);

		        logger.info(
		                "Order {} automatically cancelled",order.getId()
		                
		        );
		    }
}
	  @Scheduled(cron = "0 */1 * * * *")
	  public void generateDailySalesReport() {

	      logger.info("===== DAILY SALES REPORT =====");

	      long totalOrders = orderrepository.count();
	             
	      logger.info(
	              "Total Orders: {}", totalOrders);
	             
	  }
}