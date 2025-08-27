package com.event_driven_architecture.INVENTORY_MANAGEMENT.utill;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Result {
    private String code;
    private String message;
    private Object Data;
}
