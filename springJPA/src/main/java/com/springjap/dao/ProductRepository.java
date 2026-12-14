package com.springjap.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.springjap.model.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {

	@Query("select p from Product p where name = :name")
	public Product getProductByName(@Param("name") String name);
	
	@Query(nativeQuery = true, value = "select * from Product")
	public List<Product> getAllProductsWithNativeQuery();
	
	public List<Product> findByPrice(int price);
	
}
