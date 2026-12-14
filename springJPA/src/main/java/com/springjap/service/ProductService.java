package com.springjap.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.springjap.dao.ProductRepository;
import com.springjap.model.Product;

@Component
public class ProductService {
	
	@Autowired
	ProductRepository productRepository;

	public void saveProduct() {
		
		Product product = new Product("AC", 1000);
		
		productRepository.save(product);
		
	}

	public Product getById() {
		
		return productRepository.getById(1);
		
	}

	public List<Product> getAllProducts() {
		
		return productRepository.findAll();
		
	}

	public void deleteProduct() {
		
		productRepository.delete(getById());
		
	}

	public void updateProduct() {

		Product product= productRepository.getById(1);
		product.setPrice(500);
		
		productRepository.save(product);
		
	}
	
	public Product getByName() {
		return productRepository.getProductByName("AC");
	}
	
	public List<Product> getAllProductswithNAtiveQuery(){
		return productRepository.getAllProductsWithNativeQuery();
	}
	
	public List<Product> getProductByPrice( int price){
		return productRepository.findByPrice(price);
	}

}
