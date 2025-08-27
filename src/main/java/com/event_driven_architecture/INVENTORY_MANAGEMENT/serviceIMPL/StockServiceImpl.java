package com.event_driven_architecture.INVENTORY_MANAGEMENT.serviceIMPL;

import java.util.List;
import java.util.Optional;

import org.apache.kafka.common.Uuid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import com.event_driven_architecture.INVENTORY_MANAGEMENT.DTO.CreateStockDTO;
import com.event_driven_architecture.INVENTORY_MANAGEMENT.entity.StockDO;
import com.event_driven_architecture.INVENTORY_MANAGEMENT.repo.StockRepository;
import com.event_driven_architecture.INVENTORY_MANAGEMENT.service.StockService;
import com.event_driven_architecture.INVENTORY_MANAGEMENT.utill.Result;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StockServiceImpl implements StockService {

	private final StockRepository stockRepository;

	private final static Logger LOG = LoggerFactory.getLogger(StockServiceImpl.class);

	private final MongoTemplate mongoTemplate;

	@Override
	public Result createStock(CreateStockDTO createStockDTO) {

		LOG.info("Create stock method executed :{}" + createStockDTO);

		// Step 1: Call validation helper
		Result validationResult = validateStock(createStockDTO);

		if (validationResult != null) {

			return validationResult;
		}

		// Step 2 : GENERATE THE ID & SKUID
		String generatedId = Uuid.randomUuid().toString();

		String generatedskuId = Uuid.randomUuid().toString();

		// Step 3 : COPY THE DATA FROM DTO TO DO & ALSO WRITE THE ID &SKUID TO DO FOR
		// SAVING IN DB
		StockDO stockDO = new StockDO();

		BeanUtils.copyProperties(createStockDTO, stockDO);
		// Step 4 : SET THE GENERATED ID & SKUID TO DO FOR SAVING IN DB
		stockDO.setId(generatedId);
		stockDO.setSkuId(generatedskuId);

		// Step 4 : SAVE THE DO TO DB
		stockRepository.save(stockDO);

		LOG.info("STOCK SAVED TO DATABASE : {}" + stockDO);

		// Step 5: Return success result
		return new Result("SUC_2001", "Stock created successfully", createStockDTO);
	}

	// HELPER METHOD FOR CHECKING ALL VALIDATIONS
	private Result validateStock(CreateStockDTO dto) {

		return null;
	}


	

	@Override
	public Result getStocksBySkuIdOrProduct(String skuId, String product) {

	    Query query = new Query();

	    if (skuId != null) {
	        query.addCriteria(Criteria.where("skuId").is(skuId));
	        LOG.info("Request for fetching stock with skuId: {}", skuId);

	        StockDO stock = mongoTemplate.findOne(query, StockDO.class, "stocks");
	        return stock != null
	                ? new Result("SUC_2002", "Stock fetched successfully", stock)
	                : new Result("ERR_4001", "Stock not found", null);

	    } else if (product != null) {
	        query.addCriteria(Criteria.where("product").is(product));
	        LOG.info("Request for fetching stock with product: {}", product);

	        StockDO stock = mongoTemplate.findOne(query, StockDO.class, "stocks");
	        return stock != null
	                ? new Result("SUC_2002", "Stock fetched successfully", stock)
	                : new Result("ERR_4001", "Stock not found", null);

	    } else {
	        // fetch all stocks
	        List<StockDO> stocks = mongoTemplate.findAll(StockDO.class, "stocks");
	        LOG.info("Request for fetching list of stocks: {}", stocks);

	        return stocks.isEmpty()
	                ? new Result("ERR_4002", "No stocks found", null)
	                : new Result("SUC_2002", "Stock fetched successfully", stocks);
	    }
	}




	@Override
	public Result deductStock(String skuId, int quantity) {
		Optional<StockDO> stockOpt = stockRepository.findBySkuId(skuId);

		if (stockOpt.isEmpty()) {
			return new Result("ERR_4002", "Stock not found for skuId: ", skuId);
		}

		StockDO stock = stockOpt.get();

		if (stock.getQuantity() < quantity) {
			return new Result("ERR_4003", "Not enough stock available", stock);
		}

		stock.setQuantity(stock.getQuantity() - quantity);
		stockRepository.save(stock);

		return new Result("SUC_2003", "Stock deducted successfully. Remaining: " + stock.getQuantity(), stock);

	}

}