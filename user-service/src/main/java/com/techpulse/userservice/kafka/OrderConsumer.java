package com.techpulse.userservice.kafka;

import com.techpulse.userservice.dto.event.OrderCreatedEvent;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
@AllArgsConstructor
@Slf4j
public class OrderConsumer {
    private final ObjectMapper objectMapper;

    @KafkaListener(
            topics = "order-created",
            groupId = "user-service-group"
    )
    public void consumeOrderEvent(String message){
        try{
            OrderCreatedEvent event = objectMapper.readValue(message, OrderCreatedEvent.class);
            log.info("Kafka Event Consumed with message : {}", event);
        }catch(Exception ex){
            throw new RuntimeException("Error processing order event",ex);
        }
    }
}
