package com.event_driven_architecture.INVENTORY_MANAGEMENT.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.event_driven_architecture.INVENTORY_MANAGEMENT.DTO.StockDTO;
import com.event_driven_architecture.INVENTORY_MANAGEMENT.service.StockService;
import com.event_driven_architecture.INVENTORY_MANAGEMENT.serviceIMPL.StockServiceImpl;
import com.event_driven_architecture.INVENTORY_MANAGEMENT.utill.Result;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class OrderEventConsumer {

	
	private final StockService stockService;
	
	private final static Logger LOG = LoggerFactory.getLogger(OrderEventConsumer.class);
	
	  @KafkaListener(topics = "${kafka.topic.order}", groupId = "inventory-service", containerFactory = "orderEventKafkaListenerContainerFactory")
	    public void consume(OrderEvent event,
	                        @org.springframework.messaging.handler.annotation.Headers java.util.Map<String, Object> headers) {

	        String correlationId = headers.getOrDefault("correlationId", "").toString();
	        String source = headers.getOrDefault("source", "").toString();

	        LOG.info("📥 Received OrderEvent: {} | headers: correlationId={}, source={}", event, correlationId, source);

	        if (event.getSkuId() == null || event.getQuantity() == null) {
	        	LOG.warn("Invalid event payload: {}", event);
	            return;
	        }

	        Result result = stockService.deductStock(event.getSkuId(), event.getQuantity());

	        if ("SUC_2003".equals(result.getCode())) {
	            LOG.info("✅ Stock deducted successfully: {}", result.getData());
	        } else {
	            LOG.warn("⚠️ Failed to deduct stock: {}", result.getMessage());
	        }

	    }
}
