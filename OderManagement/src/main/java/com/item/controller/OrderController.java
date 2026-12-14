package com.item.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.item.dto.NewOrderRequestDTO;
import com.item.dto.OrderResponseDTO;
import com.item.service.impl.OrderServiceImpl;

@RestController
@RequestMapping("/order")
public class OrderController {
	
	@Autowired
	OrderServiceImpl orderServiceImpl;
	
	@PostMapping("/new")
	public OrderResponseDTO placeOrder(@RequestBody NewOrderRequestDTO newOrderRequestDTO) {
		
		return orderServiceImpl.placeOrder(newOrderRequestDTO);
		
	}

}
