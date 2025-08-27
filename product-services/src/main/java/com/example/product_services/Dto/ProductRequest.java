package com.example.product_services.Dto;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
public class ProductRequest {
    public String name;
    public String description;
    public BigDecimal price;
}
