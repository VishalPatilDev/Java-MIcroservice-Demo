package com.techpulse.orderservice.dto.res;

import com.techpulse.orderservice.dto.ProductDto;
import com.techpulse.orderservice.dto.UserDto;
import com.techpulse.orderservice.model.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderRes {
    private Long id;
    private UserDto userDto;
    private ProductDto productDto;
    private OrderStatus orderStatus;
}
