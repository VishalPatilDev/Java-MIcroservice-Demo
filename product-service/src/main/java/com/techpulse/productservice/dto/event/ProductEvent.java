package com.techpulse.productservice.dto.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductEvent {
    private Long productId;
    private Long orderId;
    private String name;
    private Double price;
    private Integer quantity;
    private OrderStatus orderStatus;
}
