package com.example.Order.Service.DTO;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class OrderRequest {

	  @NotNull(message = "Customer ID is required")
     private Long customerId;

      @NotEmpty(message = "Order must contain items")
      @Valid
      List<OrderItemRequest> items;
}
