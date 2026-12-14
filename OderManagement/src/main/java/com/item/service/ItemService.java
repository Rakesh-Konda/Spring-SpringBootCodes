package com.item.service;

import java.util.List;

import com.item.dto.AddItemRequestDTO;
import com.item.dto.ItemResponseDTO;
import com.item.dto.UpdateItemRequestDTO;
import com.item.model.Item;

public interface ItemService {

	public ItemResponseDTO saveItem(AddItemRequestDTO addItemRequestDTO);
	public ItemResponseDTO getItemById(long id) ;
	public List<ItemResponseDTO> getAllItems();
	public ItemResponseDTO updateItem(long id, UpdateItemRequestDTO updateItemRequestDTO);
	public void deleteItem(long id);
	public List<ItemResponseDTO> getItemsStartingWithName(String name);
	public List<ItemResponseDTO> getItemsContainingName(String name);
	public List<ItemResponseDTO> getItemsByPriceRange(long price1, long price2);
	
}
