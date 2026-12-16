package com.techpulse.productservice.dto.res;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductRes {
    private Long id;
    private String name;
    private Double price;
    private Integer quantity;
}
