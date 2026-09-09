package com.example.Payment.Service.Exception;

public class PaymentNotFoundException extends RuntimeException 
{
	public PaymentNotFoundException(String message)
	{
		super(message);
	}

}
