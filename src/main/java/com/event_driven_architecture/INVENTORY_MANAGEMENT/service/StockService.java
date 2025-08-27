package com.event_driven_architecture.INVENTORY_MANAGEMENT.service;

import com.event_driven_architecture.INVENTORY_MANAGEMENT.DTO.CreateStockDTO;
import com.event_driven_architecture.INVENTORY_MANAGEMENT.utill.Result;

public interface StockService {

	Result createStock(CreateStockDTO createStockDTO);

	Result getStocksBySkuIdOrProduct( String skuId,String Product);

	Result deductStock(String skuId, int quantity);

}
