package com.techpulse.productservice.kafka;

import com.techpulse.productservice.dto.event.ProductEvent;
import com.techpulse.productservice.dto.res.ProductRes;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@AllArgsConstructor
@Component
@Slf4j
public class ProductProducer {
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public void produceProductEvent(ProductEvent productEvent){
        String message = objectMapper.writeValueAsString(productEvent);
        kafkaTemplate.send("product-event",productEvent.getProductId().toString(),message);
    }
}
