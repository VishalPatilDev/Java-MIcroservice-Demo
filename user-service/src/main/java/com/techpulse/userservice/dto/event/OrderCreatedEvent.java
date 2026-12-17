package com.techpulse.userservice.dto.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderCreatedEvent {
    private Long order_id;
    private Long user_id;
    private Long product_id;
    private String message;
}
