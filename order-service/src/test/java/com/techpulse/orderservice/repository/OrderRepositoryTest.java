package com.techpulse.orderservice.repository;

import com.techpulse.orderservice.model.Order;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class OrderRepositoryTest {

    @Autowired
    private OrderRepository orderRepository;

    @Test
    void saveOrder_success() {

        Order order = Order.builder()
                .userId(10L)
                .productId(20L)
                .build();

        Order savedOrder = orderRepository.save(order);

        assertNotNull(savedOrder.getId());
        assertEquals(10L, savedOrder.getUserId());
        assertEquals(20L, savedOrder.getProductId());
    }

    @Test
    void findById_success() {

        Order order = Order.builder()
                .userId(10L)
                .productId(20L)
                .build();

        Order savedOrder = orderRepository.save(order);

        Optional<Order> result =
                orderRepository.findById(savedOrder.getId());

        assertTrue(result.isPresent());
        assertEquals(10L, result.get().getUserId());
    }

    @Test
    void findById_whenNotFound_shouldReturnEmpty() {

        Optional<Order> result =
                orderRepository.findById(999L);

        assertTrue(result.isEmpty());
    }

    @Test
    void deleteOrder_success() {

        Order order = orderRepository.save(
                Order.builder()
                        .userId(10L)
                        .productId(20L)
                        .build()
        );

        orderRepository.deleteById(order.getId());

        assertFalse(
                orderRepository.findById(order.getId()).isPresent()
        );
    }
}