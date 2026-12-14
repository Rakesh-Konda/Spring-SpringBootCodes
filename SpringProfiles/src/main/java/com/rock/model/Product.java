package com.rock.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private String productName;

	public Product(int id, String productName) {
		super();
		this.id = id;
		this.productName = productName;
	}

	public Product(String productName) {
		super();
		this.productName = productName;
	}
	
	
	
}
