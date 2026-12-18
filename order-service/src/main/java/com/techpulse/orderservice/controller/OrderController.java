package com.techpulse.orderservice.controller;

import com.techpulse.orderservice.dto.ApiResponse;
import com.techpulse.orderservice.dto.req.OrderReq;
import com.techpulse.orderservice.dto.res.OrderRes;
import com.techpulse.orderservice.service.OrderService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("orders")
@AllArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<ApiResponse<OrderRes>> createOrder(@RequestParam Long userId,
                                                             @RequestParam Long productId){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Order Created",orderService.createOrder(userId, productId)));
    }
    @GetMapping
    public ResponseEntity<ApiResponse<String>> greet(){
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success("healthy",null));
    }
}
