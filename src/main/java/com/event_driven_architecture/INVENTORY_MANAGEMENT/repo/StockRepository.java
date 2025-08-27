package com.event_driven_architecture.INVENTORY_MANAGEMENT.repo;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.event_driven_architecture.INVENTORY_MANAGEMENT.entity.StockDO;

public interface StockRepository extends MongoRepository<StockDO, String> {

	Optional<StockDO> findBySkuId(String skuId);

}
