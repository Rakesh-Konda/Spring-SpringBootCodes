package com.springjap.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.springjap.model.Product;
import com.springjap.service.ProductService;

@RestController
public class ProductController {
	
	@Autowired
	ProductService productService;

	@GetMapping("/save")
	public String saveProduct() {
		
		productService.saveProduct();
		
		return "saved.";
		
	}
	
	@GetMapping("/byid")
	public Product getById() {
		return productService.getById();
	}
	
	@GetMapping("/all")
	public  List<Product> getAllProducts(){
		
		return productService.getAllProducts();
	}
	
	@GetMapping("/delete")
	public String deleteProduct() {
		 
		productService.deleteProduct();
		
		return "deleted";
	}
	
	@GetMapping("/update")
	public String updateProduct() {
		
		productService.updateProduct();
		
		return "updated";
	}
	
	@GetMapping("/name")
	public Product  getProductByName() {
		return productService.getByName();
	}
	
	@GetMapping("/allnq")
	public List<Product> getAllProductsWithNativeQuery(){
		return productService.getAllProductswithNAtiveQuery();
	}
	
	
	@GetMapping("/price/{price}")
	public List<Product> getProductByPrice(@PathVariable int price){
		return productService.getProductByPrice(price);
	}
}
