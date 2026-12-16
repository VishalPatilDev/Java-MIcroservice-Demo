package com.techpulse.orderservice.fiegn;

import com.techpulse.orderservice.dto.ApiResponse;
import com.techpulse.orderservice.dto.ProductDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "product-service")
public interface ProductClient {

    @GetMapping("/products/{id}")
    ResponseEntity<ApiResponse<ProductDto>> getById(@PathVariable Long id);
}
