package com.example.order_service.dto;

import com.example.order_service.model.OrderLineItems;
import lombok.*;

import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class orderRequest {
    private List<OrderLineItemsRequest> orderlineitems;
}
