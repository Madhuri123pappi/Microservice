package com.example.order_service.controller;

import com.example.order_service.dto.orderRequest;
import com.example.order_service.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
public class orderController {
    private final OrderService orderservice;
    @PostMapping
    public String createOrder(orderRequest OrderRequest)
    {
        orderservice.CreateOrder(OrderRequest);
        return "order places successfully";
    }


}
