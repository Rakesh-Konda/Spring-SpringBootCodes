package com.item.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderItemResponseDTO {
	
	private long orderItemId;
	
	private String orderItemName;
	
	private double orderItemPrice;
	
	private double orerItemQuantity;
	
	private  double discount;
	

	
}
