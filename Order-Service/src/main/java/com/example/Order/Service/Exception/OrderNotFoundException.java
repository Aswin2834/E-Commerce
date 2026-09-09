package com.example.Order.Service.Exception;

public class OrderNotFoundException extends RuntimeException {
	public OrderNotFoundException(String message)
	{
		super(message);
	}

}
