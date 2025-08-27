package com.event_driven_architecture.INVENTORY_MANAGEMENT.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "stocks")
public class StockDO {

	@Id
	private String id;
	private String skuId;	
	private String product;
	private String category;
	private Integer quantity;	

}
