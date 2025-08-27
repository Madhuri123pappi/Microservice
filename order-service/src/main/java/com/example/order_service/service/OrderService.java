package com.example.order_service.service;

import com.example.order_service.Repository.OrderRepository;
import com.example.order_service.dto.OrderLineItemsRequest;
import com.example.order_service.dto.orderRequest;
import com.example.order_service.model.Order;
import com.example.order_service.model.OrderLineItems;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderService {

    private final OrderRepository orderRepositoty;

    public void CreateOrder(orderRequest orderRequest)
    {
        Order order=new Order();
        order.setOrdernumber(UUID.randomUUID().toString());
        List<OrderLineItems> orderLineItemsList=orderRequest.getOrderlineitems().stream().map(x->objectToMap(x)).toList();
        order.setOrserlineitems(orderLineItemsList);
    }


    private OrderLineItems objectToMap(OrderLineItemsRequest orderLineItemsrequest)
    {
        OrderLineItems orderLineItems=new OrderLineItems();
        orderLineItems.setPrice(orderLineItemsrequest.getPrice());
        orderLineItems.setSku_code(orderLineItemsrequest.getSku_code());
        orderLineItems.setQuantity(orderLineItemsrequest.getQuantity());
        return orderLineItems;
    }
}
