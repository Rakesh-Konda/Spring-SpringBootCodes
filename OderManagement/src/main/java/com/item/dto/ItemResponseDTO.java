package com.item.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ItemResponseDTO {
	
	private long itemId;

	private String itemName;
	
	private String category;
	
	private double price;
	
	private String brand;
	
	private int quantity;
	
	private double discount;

}
