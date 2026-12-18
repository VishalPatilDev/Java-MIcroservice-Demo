package com.techpulse.productservice.kafka;

import com.techpulse.productservice.dto.event.OrderCreatedEvent;
import com.techpulse.productservice.dto.event.OrderStatus;
import com.techpulse.productservice.dto.event.ProductEvent;
import com.techpulse.productservice.model.Product;
import com.techpulse.productservice.repository.ProductRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
@AllArgsConstructor
@Slf4j
public class OrderConsumer {
    private final ObjectMapper objectMapper;
    private final ProductProducer productProducer;
    private final ProductRepository productRepository;
    @KafkaListener(
            topics = "order-created",
            groupId = "product-service-group"
    )
    public void consumeEvent(String message){
        OrderCreatedEvent orderCreatedEvent = objectMapper.readValue(message, OrderCreatedEvent.class);
        log.info("Kafka Order Event Consumed :{}",orderCreatedEvent);
        Product product = productRepository.findById(orderCreatedEvent.getProductId())
                        .orElseThrow(()->new RuntimeException("Product Not Found"));
        productProducer.produceProductEvent(ProductEvent.builder()
                .orderStatus(OrderStatus.SUCCESSFUL)
                .productId(product.getId())
                .orderId(orderCreatedEvent.getOrderId())
                .name(product.getName())
                .price(product.getPrice())
                .quantity(product.getQuantity())
                .build());
    }
}
