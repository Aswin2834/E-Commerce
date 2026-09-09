package com.example.Payment.Service.Entity;

import java.time.LocalDateTime;

import com.example.Payment.Service.Enum.PaymentStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="payments")
@Data
@NoArgsConstructor
public class Payment 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private Long orderId;
	private Long customerId;
	@NotNull(message="Enter the amount")
	private Double amount; 
	@Enumerated(EnumType.STRING)
	private PaymentStatus status;
	 @NotBlank(message="Enter the payment method")
	private String paymentMethod;
	private String transactionId;
    private String failureReason;
    private LocalDateTime createdAt;
	public Payment(Long id, Long orderId, Long customerId, Double amount, PaymentStatus status, String paymentMethod,
			String transactionId, String failureReason, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.orderId = orderId;
		this.customerId = customerId;
		this.amount = amount;
		this.status = status;
		this.paymentMethod = paymentMethod;
		this.transactionId = transactionId;
		this.failureReason = failureReason;
		this.createdAt = createdAt;
	}
    
	
	
}
