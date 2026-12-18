package com.techpulse.orderservice.kafka;

import com.techpulse.orderservice.dto.event.ProductEvent;
import com.techpulse.orderservice.model.Order;
import com.techpulse.orderservice.model.OrderStatus;
import com.techpulse.orderservice.repository.OrderRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@AllArgsConstructor
@Component
@Slf4j
public class ProductConsumer {
    private final ObjectMapper objectMapper;

    private final OrderRepository orderRepository;

    @KafkaListener(topics = "product-event",
    groupId = "order-service-group")
    public void consumeProductEvent(String message){
        ProductEvent productEvent = objectMapper.readValue(message, ProductEvent.class);
        log.info("Product Event Counsumed : {}",productEvent);
        Order order = orderRepository.findById(productEvent.getOrderId())
                .orElseThrow(()->new RuntimeException("Order Not Found"));
        order.setOrderStatus(OrderStatus.SUCCESSFUL);
        orderRepository.save(order);
        log.info("Order Saved with the Successful status");

    }
}
