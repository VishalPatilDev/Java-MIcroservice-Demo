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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.ArgumentCaptor;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private OrderMapper mapper;

    @Mock
    private UserClient userClient;

    @Mock
    private ProductClient productClient;

    @Mock
    private OrderProducer orderProducer;

    @InjectMocks
    private OrderService orderService;

    private UserDto user;
    private ProductDto product;
    private Order order;

    @BeforeEach
    void setUp() {

        user = new UserDto();

        product = new ProductDto();

        order = Order.builder()
                .id(1L)
                .userId(10L)
                .productId(20L)
                .build();
    }

    @Test
    void createOrder_success() {

        when(userClient.getUserById(10L))
                .thenReturn(ResponseEntity.ok(
                        ApiResponse.success("Success", user)));

        when(productClient.getById(20L))
                .thenReturn(ResponseEntity.ok(
                        ApiResponse.success("Success", product)));

        when(mapper.toOrder(10L, 20L))
                .thenReturn(order);

        when(orderRepository.save(order))
                .thenReturn(order);

        OrderRes response = orderService.createOrder(10L, 20L);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals(user, response.getUserDto());
        assertEquals(product, response.getProductDto());

        verify(orderRepository).save(order);

        verify(orderProducer).sendOrderEvent(any(OrderCreatedEvent.class));
    }

    @Test
    void createOrder_shouldPublishCorrectKafkaEvent() {

        when(userClient.getUserById(10L))
                .thenReturn(ResponseEntity.ok(
                        ApiResponse.success("Success", user)));

        when(productClient.getById(20L))
                .thenReturn(ResponseEntity.ok(
                        ApiResponse.success("Success", product)));

        when(mapper.toOrder(10L, 20L))
                .thenReturn(order);

        when(orderRepository.save(order))
                .thenReturn(order);

        orderService.createOrder(10L, 20L);

        ArgumentCaptor<OrderCreatedEvent> captor =
                ArgumentCaptor.forClass(OrderCreatedEvent.class);

        verify(orderProducer).sendOrderEvent(captor.capture());

        OrderCreatedEvent event = captor.getValue();

        assertEquals(1L, event.getOrderId());
        assertEquals(10L, event.getUserId());
        assertEquals(20L, event.getProductId());
        assertEquals("Order Created Successully", event.getMessage());
    }

    @Test
    void getProduct_success() {

        when(productClient.getById(20L))
                .thenReturn(ResponseEntity.ok(
                        ApiResponse.success("Success", product)));

        ProductDto result = orderService.getProduct(20L);

        assertNotNull(result);
        assertEquals(product, result);
    }

    @Test
    void getProduct_whenProductNotFound_shouldThrowException() {

        when(productClient.getById(20L))
                .thenReturn(ResponseEntity.ok(
                        ApiResponse.success("Success", null)));

        assertThrows(
                ResourceNotFoundException.class,
                () -> orderService.getProduct(20L)
        );
    }

    @Test
    void getProduct_whenResponseBodyIsNull_shouldThrowException() {

        when(productClient.getById(20L))
                .thenReturn(ResponseEntity.ok().build());

        assertThrows(
                ResourceNotFoundException.class,
                () -> orderService.getProduct(20L)
        );
    }

    @Test
    void productFallback_shouldThrowRemoteServiceUnavailableException() {

        RuntimeException exception =
                new RuntimeException("Service unavailable");

        assertThrows(
                RemoteServiceUnavailableException.class,
                () -> orderService.productFallback(20L, exception)
        );
    }

    @Test
    void getUser_success() {

        when(userClient.getUserById(10L))
                .thenReturn(ResponseEntity.ok(
                        ApiResponse.success("Success", user)));

        UserDto result = orderService.getUser(10L);

        assertNotNull(result);
        assertEquals(user, result);
    }

    @Test
    void getUser_whenUserNotFound_shouldThrowException() {

        when(userClient.getUserById(10L))
                .thenReturn(ResponseEntity.ok(
                        ApiResponse.success("Success", null)));

        assertThrows(
                ResourceNotFoundException.class,
                () -> orderService.getUser(10L)
        );
    }

    @Test
    void getUser_whenResponseBodyIsNull_shouldThrowException() {

        when(userClient.getUserById(10L))
                .thenReturn(ResponseEntity.ok().build());

        assertThrows(
                ResourceNotFoundException.class,
                () -> orderService.getUser(10L)
        );
    }

    @Test
    void userFallback_shouldThrowRemoteServiceUnavailableException() {

        RuntimeException exception =
                new RuntimeException("Service unavailable");

        assertThrows(
                RemoteServiceUnavailableException.class,
                () -> orderService.userFallback(10L, exception)
        );
    }
}