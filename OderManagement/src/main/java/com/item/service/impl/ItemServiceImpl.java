package com.item.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import com.item.controller.ItemController;
import com.item.dao.ItemRepository;
import com.item.dto.AddItemRequestDTO;
import com.item.dto.ItemResponseDTO;
import com.item.dto.UpdateItemRequestDTO;
import com.item.exceptions.ItemNotFoundException;
import com.item.model.Item;
import com.item.service.ItemService;

import ch.qos.logback.classic.pattern.Util;

@Service
public class ItemServiceImpl implements ItemService {
	
	private static final Logger logger = LoggerFactory.getLogger(ItemController.class);
	
	@Autowired
	ItemRepository itemRepository;

	@Override
	public ItemResponseDTO saveItem(AddItemRequestDTO addItemRequestDTO) {
		
		logger.trace("Item reached to service");
		
		logger.info("Item received at service layer");
		
		logger.debug("Item successfully reached to service {}" + addItemRequestDTO);
		
		Item item = new Item();
		
		item.setBrand(addItemRequestDTO.getBrand());
		item.setCategory(addItemRequestDTO.getCategory());
		item.setItemName(addItemRequestDTO.getItemName());
		item.setPrice(addItemRequestDTO.getPrice());
		item.setQuantity(addItemRequestDTO.getQuantity());
		item.setDiscount(0);
		
		logger.trace("converting dto to itme");
		
		
		
		Item saveItem = itemRepository.save(item);
		
		logger.trace("saved Item to DB");
		logger.info("Item save to DB");
		
		ItemResponseDTO itemResponseDTO = new ItemResponseDTO();
		
		logger.trace("converting Item to DTO");
		
		itemResponseDTO.setItemId(saveItem.getItemId());
		itemResponseDTO.setBrand(saveItem.getBrand());
		itemResponseDTO.setCategory(saveItem.getCategory());
		itemResponseDTO.setItemName(saveItem.getItemName());
		itemResponseDTO.setPrice(saveItem.getPrice());
		itemResponseDTO.setQuantity(saveItem.getQuantity());
		itemResponseDTO.setDiscount(saveItem.getDiscount());
		
		logger.trace("converted Item to DTO");
		
		logger.info("returnin the DTO from DB after converted");
		
		logger.debug("converting DTO from DB {}" + itemResponseDTO);
		
		return itemResponseDTO;
	}

	public ItemResponseDTO getItemById(long id) {
		
		Item item = itemRepository.findById(id)
				.orElseThrow(() -> new ItemNotFoundException("Item not found with id : "+id));
		
		ItemResponseDTO itemResponseDTO = new ItemResponseDTO();
		
		BeanUtils.copyProperties(item, itemResponseDTO);
		
		return itemResponseDTO;
		
	}

	public List<ItemResponseDTO> getAllItems() {
		
		List<Item> items = itemRepository.findAll();
		
		List<ItemResponseDTO> ResponseList = new ArrayList<>();
		
		for (Item item : items ) {
			
			ItemResponseDTO itemResponseDTO = new ItemResponseDTO();
			
			BeanUtils.copyProperties(item, itemResponseDTO); // source ,   destination
			
			ResponseList.add(itemResponseDTO);
		}
		

		return ResponseList;
		
	}

	public ItemResponseDTO updateItem(long id, UpdateItemRequestDTO updateItemRequestDTO) {
		
		Item item = itemRepository.findById(id).get();
		
		BeanUtils.copyProperties(updateItemRequestDTO, item);
		
		itemRepository.save(item);
		
		ItemResponseDTO itemResponseDTO = new ItemResponseDTO();
		
		BeanUtils.copyProperties(item, itemResponseDTO);
		
		return itemResponseDTO ;
		
		
	}

	public void deleteItem(long id) {
		
		itemRepository.deleteById(id);
		
	}

	public List<ItemResponseDTO> getItemsStartingWithName(String name) {
		
		List<Item> nameStartingWithItems = itemRepository.findByitemNameStartingWith(name);
		
		List<ItemResponseDTO> itemResponseDTO = new ArrayList<>();
		
		for (Item  item : nameStartingWithItems) {
			
			ItemResponseDTO itemResponseDTOObj = new ItemResponseDTO();
			
			BeanUtils.copyProperties(item, itemResponseDTOObj);
			
			itemResponseDTO.add(itemResponseDTOObj);
			
		}

		return itemResponseDTO;
		
		
	}

	public List<ItemResponseDTO> getItemsContainingName(String name) {
			
		List<Item> nameStartingWithItems = itemRepository.findByitemNameContaining(name);
		
		List<ItemResponseDTO> itemResponseDTO = new ArrayList<>();
		
		for (Item  item : nameStartingWithItems) {
			
			ItemResponseDTO itemResponseDTOObj = new ItemResponseDTO();
			
			BeanUtils.copyProperties(item, itemResponseDTOObj);
			
			itemResponseDTO.add(itemResponseDTOObj);
			
		}

		return itemResponseDTO;
	}

	public List<ItemResponseDTO> getItemsByPriceRange(long price1, long price2) {
		
		List<Item> nameStartingWithItems = itemRepository.findBypriceBetween(price1,  price2);
		
		List<ItemResponseDTO> itemResponseDTO = new ArrayList<>();
		
		for (Item  item : nameStartingWithItems) {
			
			ItemResponseDTO itemResponseDTOObj = new ItemResponseDTO();
			
			BeanUtils.copyProperties(item, itemResponseDTOObj);
			
			itemResponseDTO.add(itemResponseDTOObj);
			
		}

		return itemResponseDTO;
		
	}

}
