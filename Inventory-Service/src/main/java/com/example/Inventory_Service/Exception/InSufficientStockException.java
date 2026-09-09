package com.example.Inventory_Service.Exception;

public class InSufficientStockException extends RuntimeException
{
	public InSufficientStockException(String message)
	{
		super(message);
	}
}
