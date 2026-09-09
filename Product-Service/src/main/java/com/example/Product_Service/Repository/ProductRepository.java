package com.example.Product_Service.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Product_Service.Entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> 
{
	List<Product>findByCategory(String category);
	List<Product>findByActiveTrue();
	List<Product> findByNameContainingIgnoreCase(String name);
}
