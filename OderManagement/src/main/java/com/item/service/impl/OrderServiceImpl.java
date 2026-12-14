package com.item.service.impl;

import com.item.dao.ItemRepository;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.item.builder.OrderBuilder;
import com.item.dao.OrderRepository;
import com.item.dto.NewOrderItemRequestDTO;
import com.item.dto.NewOrderRequestDTO;
import com.item.dto.OrderResponseDTO;
import com.item.model.Item;
import com.item.model.OderItem;
import com.item.model.Order;
import com.item.service.OrderService;

@Service
public class OrderServiceImpl implements OrderService {

	private final ItemRepository itemRepository;
	@Autowired
	OrderRepository orderRepository;

	OrderServiceImpl(ItemRepository itemRepository) {
		this.itemRepository = itemRepository;
	}

	@Override
	public OrderResponseDTO placeOrder(NewOrderRequestDTO newOrderRequestDTO) {
		
		Order order = OrderBuilder.buildOrderFromOderRequestDTO(newOrderRequestDTO);
		
		List<NewOrderItemRequestDTO> orderItemRequestDTO = newOrderRequestDTO.getOrderItemRequestDTO();
		
		List<OderItem> orderItems = order.getOrderItems();
		
		for(int i=0; i<orderItemRequestDTO.size(); i++) {
			
			long itemId = orderItemRequestDTO.get(i).getItemId();
			
			Item item = itemRepository.findById(itemId).get();
			
			OderItem oderItem = orderItems.get(i);
			
			oderItem.setOrder(order);
			
			oderItem.setItem(item);
			
		}
		
//		double orerItemQuantity = order.getOrderItems().get(0).getOrerItemQuantity();
//		
//		OderItem ot= new OderItem();
//		
//		if (orerItemQuantity < ot.getOrerItemQuantity()) {
//			System.out.println("Qunity is not matching");
//		}
		
		Order saveOrder = orderRepository.save(order);
		
		return OrderBuilder.buildOrderResponseDTOFromOrder(saveOrder);
		
	}

}
