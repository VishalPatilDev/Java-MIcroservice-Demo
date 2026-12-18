package com.techpulse.orderservice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.techpulse.orderservice.dto.UserDto;
import com.techpulse.orderservice.dto.ProductDto;
import com.techpulse.orderservice.dto.res.OrderRes;
import com.techpulse.orderservice.service.OrderService;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;


import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private OrderService orderService;

    @Test
    void createOrder_success() throws Exception {

        OrderRes response = OrderRes.builder()
                .id(1L)
                .userDto(new UserDto())
                .productDto(new ProductDto())
                .build();

        when(orderService.createOrder(10L, 20L))
                .thenReturn(response);

        mockMvc.perform(post("/orders")
                        .param("userId", "10")
                        .param("productId", "20")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.id").value(1));

        verify(orderService).createOrder(10L, 20L);
    }

    @Test
    void createOrder_whenUserIdMissing_shouldReturnBadRequest()
            throws Exception {

        mockMvc.perform(post("/orders")
                        .param("productId", "20"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(orderService);
    }

    @Test
    void createOrder_whenProductIdMissing_shouldReturnBadRequest()
            throws Exception {

        mockMvc.perform(post("/orders")
                        .param("userId", "10"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(orderService);
    }

    @Test
    void greet_success() throws Exception {

        mockMvc.perform(get("/orders"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("healthy"));
    }
}