package com.item.dto;

import com.item.model.Item;
import com.item.model.Order;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class NewOrderItemRequestDTO {

	
	private long itemId;
	
	private double orderItemPrice;
	
	private double orerItemQuantity;
	
	private  double discount;


}
