package com.example.Product_Service.Service;

import java.util.List;

import com.example.Product_Service.DTO.ProductResponse;
import com.example.Product_Service.DTO.Productrequest;

public interface ProductService {

	 ProductResponse createProduct(Productrequest request);

	    ProductResponse getProductById(Long id);

	    List<ProductResponse> getAllProducts();

	    List<ProductResponse> getProductsByCategory( String category);

	    List<ProductResponse> searchProducts( String name);

	    ProductResponse updateProduct(Long id, Productrequest request);

	    void deleteProduct(Long id);
}
