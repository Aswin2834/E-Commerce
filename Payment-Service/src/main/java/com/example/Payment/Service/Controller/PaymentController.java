package com.example.Payment.Service.Controller;



import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.example.Payment.Service.DTO.PaymentResponse;
import com.example.Payment.Service.Service.PaymentService;

import java.util.List;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {


    private final PaymentService paymentService;

    @PostMapping("/process")
    public PaymentResponse processPayment(@RequestParam Long orderId, @RequestParam Long customerId,
    		@RequestParam Double amount, @RequestParam String paymentMethod) {

        return paymentService.processPayment(orderId,customerId,amount,paymentMethod );
                
    }

    @GetMapping("/{id}")
    public PaymentResponse getPayment(
            @PathVariable Long id) {

        return paymentService.getPaymentById(id);
    }


    @GetMapping("/order/{orderId}")
    public PaymentResponse getPaymentByOrder(
            @PathVariable Long orderId) {

        return paymentService.getPaymentByOrderId(orderId);
                
    }

    @GetMapping("/all")
    public List<PaymentResponse> getAllPayments() {

        return paymentService.getAllPayments();
    }
}