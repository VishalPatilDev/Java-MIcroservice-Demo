package com.techpulse.orderservice.service;

import com.techpulse.orderservice.dto.ApiResponse;
import com.techpulse.orderservice.dto.ProductDto;
import com.techpulse.orderservice.dto.UserDto;
import com.techpulse.orderservice.dto.event.OrderCreatedEvent;
import com.techpulse.orderservice.dto.req.OrderReq;
import com.techpulse.orderservice.dto.res.OrderRes;
import com.techpulse.orderservice.exception.RemoteServiceUnavailableException;
import com.techpulse.orderservice.fiegn.ProductClient;
import com.techpulse.orderservice.fiegn.UserClient;
import com.techpulse.orderservice.kafka.OrderProducer;
import com.techpulse.orderservice.mapper.OrderMapper;
import com.techpulse.orderservice.model.Order;
import com.techpulse.orderservice.repository.OrderRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.AllArgsConstructor;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper mapper;
    private final UserClient userClient;
    private final ProductClient productClient;
    private final OrderProducer orderProducer;

    public OrderRes createOrder(Long user_id, Long product_id) {
        UserDto user = getUser(user_id);
        ProductDto product = getProduct(product_id);
        Order o =  mapper.toOrder(user_id,product_id);
        Order order = orderRepository.save(o);

        //Kafka
        OrderCreatedEvent orderCreatedEvent = OrderCreatedEvent.builder().order_id(order.getId())
                .user_id(order.getUser_id())
                .product_id(order.getProduct_id())
                .message("Order Created Successully")
                        .build();

        //Send Event to Kafka
        orderProducer.sendOrderEvent(orderCreatedEvent);
        return OrderRes.builder().id(order.getId()).userDto(user).productDto(product).build();
    }


    @CircuitBreaker(name = "productService",
    fallbackMethod = "productFallback")
    public ProductDto getProduct(Long product_id) {
        ResponseEntity<ApiResponse<ProductDto>> productResponse = productClient.getById(product_id);
        if(productResponse.getBody() ==null ||
        productResponse.getBody().getData()==null){
            throw new RuntimeException("Product Not found");
        }
        ProductDto product = productResponse.getBody().getData();
        return product;
    }

    public ProductDto productFallback(Long product_id, Throwable exception){
        throw new RemoteServiceUnavailableException(
                "Product Service is currently unavailable",
                exception
        );
    }

    @CircuitBreaker(name = "userService",
    fallbackMethod = "userFallback")
    public UserDto getUser(Long user_id) {
        ResponseEntity<ApiResponse<UserDto>> userResponse = userClient.getUserById(user_id);

        if (userResponse.getBody() == null ||
                userResponse.getBody().getData() == null) {
            throw new RuntimeException("User not found");
        }
        UserDto user  = userResponse.getBody().getData();
        return user;
    }

    public UserDto userFallback(
            Long userId, Throwable exception) {

        throw new RemoteServiceUnavailableException(
                "User Service is currently unavailable",
                exception
        );
    }
}
