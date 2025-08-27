package com.event_driven_architecture.INVENTORY_MANAGEMENT.kafka;

import lombok.Data;

@Data
public class OrderEvent {
    private String orderId;
    private String product;
    private String skuId;
    private Integer quantity; 
}