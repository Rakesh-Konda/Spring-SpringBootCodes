package com.item.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.item.model.Item;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
	
	@Query
	public List<Item> findByitemNameStartingWith(String name);
	
	@Query
	public List<Item> findByitemNameContaining(String name);

	@Query
	public List<Item> findBypriceBetween(long price1, long price2);
}
