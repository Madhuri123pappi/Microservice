package com.example.order_service.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
@Getter
@Setter
public class OrderLineItemsRequest {
    private String order_number;
    private String sku_code;
    private BigDecimal Price;
    private BigDecimal quantity;
}
