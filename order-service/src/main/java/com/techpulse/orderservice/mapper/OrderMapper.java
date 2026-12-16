package com.techpulse.orderservice.mapper;

import com.techpulse.orderservice.dto.req.OrderReq;
import com.techpulse.orderservice.dto.res.OrderRes;
import com.techpulse.orderservice.model.Order;
import org.springframework.stereotype.Component;

@Component
public class OrderMapper {

    public Order toOrder(Long user_id, Long product_id){
        return Order.builder().user_id(user_id).product_id(product_id).build();
    }


}