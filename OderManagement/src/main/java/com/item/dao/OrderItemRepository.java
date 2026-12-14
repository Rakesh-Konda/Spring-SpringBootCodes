package com.item.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.item.model.OderItem;

@Repository
public interface OrderItemRepository extends JpaRepository<OderItem, Long> {

}
