package com.example.Product_Service.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.Product_Service.Client.InventoryClient;
import com.example.Product_Service.DTO.ProductResponse;
import com.example.Product_Service.DTO.Productrequest;
import com.example.Product_Service.Entity.Product;
import com.example.Product_Service.Exception.ProductNotFoundException;
import com.example.Product_Service.Repository.ProductRepository;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

	private final ProductRepository productrepository ;
	@Autowired
	private InventoryClient inventoryClient;
	@Override
	@Transactional
	public ProductResponse createProduct(Productrequest request) {
		// TODO Auto-generated method stub

        Product product = Product.builder()

                .name(request.getName())

                .description(request.getDescription())

                .price(request.getPrice())

                .category(request.getCategory())

                .stock(request.getStock())

                .active(true)

                .build();

        Product savedProduct =
                productrepository.save(product);

        return mapToResponse(savedProduct);
	}

	@Override
	  @Transactional(readOnly = true)
    @Cacheable(
            value = "products",
            key = "#id"
    )
	public ProductResponse getProductById(Long id) {
		// TODO Auto-generated method stub
		 Product product =
	                productrepository.findById(id)
	                        .orElseThrow(() ->
	                                new ProductNotFoundException(
	                                        "Product not found with id: "  + id));
         return mapToResponse(product);
	}

	@Override
	@Transactional(readOnly = true)
	public List<ProductResponse> getAllProducts() {
		// TODO Auto-generated method stub
		 return productrepository
	                .findAll()
	                .stream()
	                .map(this::mapToResponse)
	                .toList();
	}

	@Override
	@Transactional(readOnly = true)
	public List<ProductResponse> getProductsByCategory(String category) {
		// TODO Auto-generated method stub
		   return productrepository
	                .findByCategory(category)
	                .stream()
	                .map(this::mapToResponse)
	                .toList();
	}

	@Override
	@Transactional(readOnly = true)
	public List<ProductResponse> searchProducts(String name) {
		// TODO Auto-generated method stub
		 return productrepository
	                .findByNameContainingIgnoreCase(name)
	                .stream()
	                .map(this::mapToResponse)
	                .toList();
	}

	@Override
	 @Transactional
	    @CacheEvict(
	            value = "products",
	            key = "#id")
	public ProductResponse updateProduct(Long id, Productrequest request) {
		// TODO Auto-generated method stub
		 Product product =
	                productrepository.findById(id)
	                        .orElseThrow(() ->
	                                new ProductNotFoundException(
	                                        "Product not found with id: "
	                                                + id));
        product.setName(request.getName());

	        product.setDescription(
	                request.getDescription()
	        );

	        product.setPrice(
	                request.getPrice()
	        );
	       

	        product.setCategory(
	                request.getCategory()
	        );

	        product.setStock(
	                request.getStock()
	        );

	        Product updatedProduct =
	                productrepository.save(product);

	        return mapToResponse(updatedProduct);
	}

	@Override
	public void deleteProduct(Long id) {
		// TODO Auto-generated method stub
		Product product =
                productrepository.findById(id)
                        .orElseThrow(() ->
                                new ProductNotFoundException(
                                        "Product not found with id: "
                                                + id));                               
        productrepository.delete(product);
		
	}
	private ProductResponse mapToResponse(
            Product product) {

        return new ProductResponse(

                product.getId(),

                product.getName(),

                product.getDescription(),

                product.getPrice(),

                product.getCategory(),

                product.getStock(),

                product.isActive()
        );
    }

}
