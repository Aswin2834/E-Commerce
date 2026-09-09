package com.example.Order.Service.Entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.example.Order.Service.Enum.OrderStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="orders")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Order {

	     @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(nullable = false)
	    private Long customerId;

	    @Column(nullable = false)
	    private double totalAmount;

	    @Enumerated(EnumType.STRING)
	    @Column(nullable = false)
	    private OrderStatus status;

	    @Column(nullable = false)
	    private LocalDateTime createdAt;

	    @OneToMany(
	            mappedBy = "order",
	            cascade = CascadeType.ALL
	    )
	    @Builder.Default
	    private List<OrderItem> items = new ArrayList<>();
}
