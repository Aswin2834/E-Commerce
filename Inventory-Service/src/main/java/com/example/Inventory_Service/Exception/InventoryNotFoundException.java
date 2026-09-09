package com.example.Inventory_Service.Exception;

public class InventoryNotFoundException extends RuntimeException
{
	public InventoryNotFoundException(String message)
	{
		super(message);
	}
}
