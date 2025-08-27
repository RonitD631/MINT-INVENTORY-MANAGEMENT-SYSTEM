package com.event_driven_architecture.INVENTORY_MANAGEMENT.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.event_driven_architecture.INVENTORY_MANAGEMENT.DTO.CreateStockDTO;
import com.event_driven_architecture.INVENTORY_MANAGEMENT.service.StockService;
import com.event_driven_architecture.INVENTORY_MANAGEMENT.utill.Result;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v3/stocks")
@RequiredArgsConstructor
public class StockController {

	private final StockService stockService;

	@PostMapping("/create")
	public Result createStock(@RequestBody CreateStockDTO createStockDTO) {
		return stockService.createStock(createStockDTO);
	}

	@GetMapping
	public Result getStocksByIdOrSkuid(
	                                   @RequestParam(required = false) String skuId,
	                                   @RequestParam(required = false) String product) {
	    return stockService.getStocksBySkuIdOrProduct( skuId, product);
	}


	@PutMapping("/deduct/{skuId}")
	public Result deductStock(@PathVariable String skuId, @RequestParam int quantity) {
		
	  return stockService.deductStock(skuId,quantity);
	}
}
