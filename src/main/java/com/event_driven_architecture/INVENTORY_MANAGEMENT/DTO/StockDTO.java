package com.event_driven_architecture.INVENTORY_MANAGEMENT.DTO;

import lombok.*;

@Data
@Builder
public class StockDTO {
	
	private String id;
    private String skuId;
    private String product;
    private String category;
    private Integer quantity;

}
