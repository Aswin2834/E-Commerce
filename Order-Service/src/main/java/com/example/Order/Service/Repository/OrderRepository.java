package com.example.Order.Service.Repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.Order.Service.Entity.Order;
import com.example.Order.Service.Enum.OrderStatus;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> 
{
	List<Order> findByCustomerId(Long customerId);
            
	List<Order> findByStatus(OrderStatus paymentPending);
	@Query("""
		    SELECT o FROM Order o  WHERE o.status = 'PAYMENT_PENDING' AND o.createdAt < :time""")
		   		   
		List<Order> findExpiredOrders( @Param("time") LocalDateTime time);
		       
		
}
