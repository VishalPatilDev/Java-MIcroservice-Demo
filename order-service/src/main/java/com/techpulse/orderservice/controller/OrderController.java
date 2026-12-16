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
    public ResponseEntity<ApiResponse<OrderRes>> createOrder(@RequestParam Long user_id,
                                                             @RequestParam Long product_id){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Order Created",orderService.createOrder(user_id, product_id)));
    }
    @GetMapping
    public ResponseEntity<?> greet(){
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success("healthy",null));
    }
}
