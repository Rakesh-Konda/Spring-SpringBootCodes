package com.item.builder;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.item.dto.NewOrderItemRequestDTO;
import com.item.dto.NewOrderRequestDTO;
import com.item.dto.OrderItemResponseDTO;
import com.item.dto.OrderResponseDTO;
import com.item.model.OderItem;
import com.item.model.Order;

public class OrderBuilder {
	
	public static Order buildOrderFromOderRequestDTO(NewOrderRequestDTO newOrderRequestDTO) {
		
		List<NewOrderItemRequestDTO> orderItemRequestDTO = newOrderRequestDTO.getOrderItemRequestDTO();
		
		List<OderItem> orderItemList = new ArrayList<>();
		
		for (NewOrderItemRequestDTO ordetItemDto : orderItemRequestDTO) {
			
			OderItem oderItem = OderItemBuilder.buildOderItemFromOderItemRequestDTO(ordetItemDto);
			
			orderItemList.add(oderItem);
		}
		
		return Order.builder()
					.name(newOrderRequestDTO.getName())
					.numberOfItems(newOrderRequestDTO.getNumberOfItems())
					.dateOfOrder(LocalDate.now())
					.orderStatus("PLACED")
					.totalPrice(newOrderRequestDTO.getTotalPrice())
					.orderItems(orderItemList)
					.build();
		
	}
	
	
	public static OrderResponseDTO buildOrderResponseDTOFromOrder(Order order) {
		
		List<OderItem> orderItemsList = order.getOrderItems();
		
		List<OrderItemResponseDTO> responseItemDTOList = new ArrayList<>();
		
		for (OderItem item : orderItemsList) {
			
			OrderItemResponseDTO item2 = OderItemBuilder.buildOrderItemResposneDTOFromOrderItem(item);
		
			responseItemDTOList.add(item2);
		}
		
		
		
		return OrderResponseDTO.builder()
		.orderId(order.getOrderId())
		.name(order.getName())
		.dateOfOrder(order.getDateOfOrder())
		.numberOfItems(order.getNumberOfItems())
		.totalPrice(order.getTotalPrice())
		.orderStatus(order.getOrderStatus())
		.orderItemsResponseDTO(responseItemDTOList)
		.build();
		
	}

}
