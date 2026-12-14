package com.item.service;

import com.item.dto.NewOrderRequestDTO;
import com.item.dto.OrderResponseDTO;

public interface OrderService {
	
	public OrderResponseDTO placeOrder(NewOrderRequestDTO newOrderRequestDTO);

}
