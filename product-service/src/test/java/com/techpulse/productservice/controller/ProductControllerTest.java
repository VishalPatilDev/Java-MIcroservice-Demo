
package com.techpulse.productservice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.techpulse.productservice.dto.req.ProductReq;
import com.techpulse.productservice.dto.res.ProductRes;
import com.techpulse.productservice.service.ProductService;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private ProductService productService;

    @Test
    void createProduct_success() throws Exception {

        ProductReq request = new ProductReq();
        ProductRes response = new ProductRes();

        when(productService.createProduct(any(ProductReq.class)))
                .thenReturn(response);

        mockMvc.perform(post("/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.message")
                        .value("Product Created"));

        verify(productService).createProduct(any(ProductReq.class));
    }

    @Test
    void getAll_success() throws Exception {

        when(productService.getAll())
                .thenReturn(List.of(new ProductRes(), new ProductRes()));

        mockMvc.perform(get("/products"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.message")
                        .value("Products fetched"))
                .andExpect(jsonPath("$.data.length()")
                        .value(2));

        verify(productService).getAll();
    }

    @Test
    void getAll_whenNoProducts_shouldReturnEmptyList()
            throws Exception {

        when(productService.getAll())
                .thenReturn(List.of());

        mockMvc.perform(get("/products"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.length()")
                        .value(0));
    }

    @Test
    void getById_success() throws Exception {

        ProductRes response = new ProductRes();

        when(productService.getById(1L))
                .thenReturn(response);

        mockMvc.perform(get("/products/1"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.message")
                        .value("Product fetched"));

        verify(productService).getById(1L);
    }
}
