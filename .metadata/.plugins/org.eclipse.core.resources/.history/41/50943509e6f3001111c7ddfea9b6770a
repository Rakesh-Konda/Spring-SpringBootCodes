package com.item.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name="oderItems")
public class OderItem {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private double orderItemId;
	
	@ManyToOne
	@JoinColumn(name = "item_id")
	private Item item;
	
	private double orderItemPrice;
	
	private double orerItemQuantity;
	
	private  double discount;
	
	@ManyToOne
	@JoinColumn(name ="order_id")
	private Order order;

	@Override
	public String toString() {
		return "OderItem [orderItemId=" + orderItemId + ", orderItemPrice=" + orderItemPrice + ", orerItemQuantity="
				+ orerItemQuantity + ", discount=" + discount + "]";
	}

	public OderItem(double orderItemId, double orderItemPrice, double orerItemQuantity, double discount) {
		super();
		this.orderItemId = orderItemId;
		this.orderItemPrice = orderItemPrice;
		this.orerItemQuantity = orerItemQuantity;
		this.discount = discount;
	}
	
	
	
	

}
