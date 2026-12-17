package com.techpulse.orderservice.kafka;

import com.techpulse.orderservice.dto.event.OrderCreatedEvent;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
@AllArgsConstructor
@Slf4j
public class OrderProducer {
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public void sendOrderEvent(OrderCreatedEvent event){
        try{
            String message = objectMapper.writeValueAsString(event);
            kafkaTemplate.send("order-created", event.getOrder_id().toString(), message);
            log.info("order-created Event Produced by order-service !!");
        }catch(Exception ex){
            throw new RuntimeException("Unable to Serialize Order Event",ex);
        }

    }
}
