package com.item.builder;

import com.item.dto.NewOrderItemRequestDTO;
import com.item.dto.OrderItemResponseDTO;
import com.item.model.OderItem;

public class OderItemBuilder {
	
	public static  OderItem buildOderItemFromOderItemRequestDTO(NewOrderItemRequestDTO orderItemRequestDTO) {
		
		return OderItem.builder()
		.orerItemQuantity(orderItemRequestDTO.getOrerItemQuantity())
		.orderItemPrice(orderItemRequestDTO.getOrderItemPrice())
		.discount(orderItemRequestDTO.getDiscount())
		.build();
		
	}
	
	public static OrderItemResponseDTO buildOrderItemResposneDTOFromOrderItem(OderItem oderItem) {
		
			return	OrderItemResponseDTO.builder()
				.orderItemPrice(oderItem.getOrderItemPrice())
				.orderItemName(oderItem.getItem().getItemName())
				.orderItemPrice(oderItem.getOrderItemPrice())
				.discount(oderItem.getDiscount())
				.orerItemQuantity(oderItem.getOrerItemQuantity())
				.build();
		
	}

}
