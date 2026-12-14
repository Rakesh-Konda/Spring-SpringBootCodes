package com.item.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Table(name ="items")
public class Item {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long itemId;
	
	@Column(nullable = false)
	private String itemName;
	
	private String category;
	
	@Column(nullable = false)
	private double price;
	
	private String brand;
	
	private int quantity;
	
	private double discount;

	public Item(String itemName, String category, double price, String brand, int quantity, double discount) {
		super();
		this.itemName = itemName;
		this.category = category;
		this.price = price;
		this.brand = brand;
		this.quantity = quantity;
		this.discount = discount;
	}

	@Override
	public String toString() {
		return "Item [itemId=" + itemId + ", itemName=" + itemName + ", category=" + category + ", price=" + price
				+ ", brand=" + brand + ", quantity=" + quantity + ", discount=" + discount + "]";
	}
	
	
	
	
}
