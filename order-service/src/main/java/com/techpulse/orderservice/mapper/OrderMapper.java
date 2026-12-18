package com.techpulse.orderservice.mapper;

import com.techpulse.orderservice.dto.req.OrderReq;
import com.techpulse.orderservice.dto.res.OrderRes;
import com.techpulse.orderservice.model.Order;
import com.techpulse.orderservice.model.OrderStatus;
import org.springframework.stereotype.Component;

@Component
public class OrderMapper {

    public Order toOrder(Long userId, Long productId){
        return Order.builder().
                userId(userId).
                productId(productId).
                orderStatus(OrderStatus.PENDING)
                .build();
    }


}