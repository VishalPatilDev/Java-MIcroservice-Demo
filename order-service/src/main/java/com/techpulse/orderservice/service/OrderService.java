package com.techpulse.orderservice.service;

import com.techpulse.orderservice.dto.ApiResponse;
import com.techpulse.orderservice.dto.ProductDto;
import com.techpulse.orderservice.dto.UserDto;
import com.techpulse.orderservice.dto.event.OrderCreatedEvent;
import com.techpulse.orderservice.dto.res.OrderRes;
import com.techpulse.orderservice.exception.RemoteServiceUnavailableException;
import com.techpulse.orderservice.exception.ResourceNotFoundException;
import com.techpulse.orderservice.fiegn.ProductClient;
import com.techpulse.orderservice.fiegn.UserClient;
import com.techpulse.orderservice.kafka.OrderProducer;
import com.techpulse.orderservice.mapper.OrderMapper;
import com.techpulse.orderservice.model.Order;
import com.techpulse.orderservice.repository.OrderRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.AllArgsConstructor;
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

    public OrderRes createOrder(Long userId, Long productId) {
        UserDto user = getUser(userId);
        ProductDto product = getProduct(productId);
        Order o =  mapper.toOrder(userId,productId);
        Order order = orderRepository.save(o);

        //Kafka
        OrderCreatedEvent orderCreatedEvent = OrderCreatedEvent.builder().orderId(order.getId())
                .userId(order.getUserId())
                .productId(order.getProductId())
                .message("Order Created Successully")
                        .build();

        //Send Event to Kafka
        orderProducer.sendOrderEvent(orderCreatedEvent);
        return OrderRes.builder().id(order.getId()).userDto(user).productDto(product).build();
    }


    @CircuitBreaker(name = "productService",
    fallbackMethod = "productFallback")
    public ProductDto getProduct(Long productId) {
        ResponseEntity<ApiResponse<ProductDto>> productResponse = productClient.getById(productId);
        if(productResponse.getBody() ==null ||
        productResponse.getBody().getData()==null){
            throw new ResourceNotFoundException("Product Not found");
        }
        return productResponse.getBody().getData();

    }

    public ProductDto productFallback(Long productId, Throwable exception){
        throw new RemoteServiceUnavailableException(
                "Product Service is currently unavailable",
                exception
        );
    }

    @CircuitBreaker(name = "userService",
    fallbackMethod = "userFallback")
    public UserDto getUser(Long userId) {
        ResponseEntity<ApiResponse<UserDto>> userResponse = userClient.getUserById(userId);

        if (userResponse.getBody() == null ||
                userResponse.getBody().getData() == null) {
            throw new ResourceNotFoundException("User not found");
        }
        return userResponse.getBody().getData();
    }

    public UserDto userFallback(
            Long userId, Throwable exception) {

        throw new RemoteServiceUnavailableException(
                "User Service is currently unavailable",
                exception
        );
    }
}
