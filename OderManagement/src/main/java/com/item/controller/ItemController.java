package com.item.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.item.dto.AddItemRequestDTO;
import com.item.dto.ItemResponseDTO;
import com.item.dto.OrderResponseDTO;
import com.item.dto.UpdateItemRequestDTO;
import com.item.model.Item;
import com.item.service.impl.ItemServiceImpl;

import io.micrometer.core.annotation.Counted;
import io.micrometer.core.annotation.Timed;
import lombok.extern.slf4j.Slf4j;

@RestController()
@RequestMapping("/items")
public class ItemController {
	
	private static final Logger logger = LoggerFactory.getLogger(ItemController.class);
	
	@Autowired
	ItemServiceImpl itemServiceImpl;
	
//	@PostMapping("/add")
//	public Item addItem(@RequestBody Item item) {
//		return itemServiceImpl.saveItem(item);
//	}
	
	
	
	@PostMapping("/add")
	public ResponseEntity<ItemResponseDTO> addItem(@RequestBody AddItemRequestDTO addItemRequestDTO) {
		
		logger.trace("Request received to controller");
		
		logger.info("Item recived to  controller");
		
		logger.debug("item received to controller {}" + addItemRequestDTO);
		
		
		
		ItemResponseDTO saveItem = itemServiceImpl.saveItem(addItemRequestDTO);
		
		logger.trace("item returend from service");
		
		logger.debug("Item received from service {}"+ saveItem);
		
		logger.info("Item sent to client");
		
		return new ResponseEntity<>(saveItem, HttpStatus.CREATED);
		
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ItemResponseDTO> getItemById(@PathVariable long id) {
		
		ItemResponseDTO itemById = itemServiceImpl.getItemById(id);
		
		return ResponseEntity.ok(itemById);
	}
	
	@GetMapping
	@Timed(value = "item.com.time")
	@Counted(value = "item.com.count")
	public ResponseEntity<List<ItemResponseDTO>> getAllItems(){
		
		 List<ItemResponseDTO> allItems = itemServiceImpl.getAllItems();
		
		return new ResponseEntity<>(allItems, HttpStatus.OK);
	
	}
	
	@PutMapping("/update/{id}")
	public ItemResponseDTO updateItem(@PathVariable long id, @RequestBody UpdateItemRequestDTO updateItemRequestDTO) {
		
		return itemServiceImpl.updateItem(id,updateItemRequestDTO);
		
		
	}
	
	
	@DeleteMapping("/delete/{id}")	
	public ResponseEntity<Void> deleteItem(@PathVariable long id) {
		
		itemServiceImpl.deleteItem(id);
		
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}
	
	
	@GetMapping("nameSW/{name}")
	public List<ItemResponseDTO> getItemsStartingWithName(@PathVariable String name){
		
		return itemServiceImpl.getItemsStartingWithName(name);
		
	}
	
	@GetMapping("/nameContain/{name}")
	public List<ItemResponseDTO> getItemsContainingName(@PathVariable String name){
		
		return itemServiceImpl.getItemsContainingName(name);
		
	} 
	
	
	@GetMapping("/price/{price1}/{price2}")
	public List<ItemResponseDTO> getItemsByPriceRange(@PathVariable long price1, @PathVariable long price2){
		
		return itemServiceImpl.getItemsByPriceRange(price1,price2);
		
	}

}
