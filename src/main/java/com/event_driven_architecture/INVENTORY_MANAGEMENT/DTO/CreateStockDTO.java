package com.event_driven_architecture.INVENTORY_MANAGEMENT.DTO;

import lombok.Data;

@Data
public class CreateStockDTO {

	private String product;
	private String category;
	private Integer quantity;
}
