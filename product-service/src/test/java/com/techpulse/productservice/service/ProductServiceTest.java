
package com.techpulse.productservice.service;

import com.techpulse.productservice.dto.req.ProductReq;
import com.techpulse.productservice.dto.res.ProductRes;
import com.techpulse.productservice.mapper.ProductMapper;
import com.techpulse.productservice.model.Product;
import com.techpulse.productservice.repository.ProductRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ProductMapper mapper;

    @InjectMocks
    private ProductService productService;

    private ProductReq productReq;
    private Product product;
    private ProductRes productRes;

    @BeforeEach
    void setUp() {

        productReq = new ProductReq();

        product = new Product();

        productRes = new ProductRes();
    }

    @Test
    void createProduct_success() {

        when(mapper.toProduct(productReq))
                .thenReturn(product);

        when(productRepository.save(product))
                .thenReturn(product);

        when(mapper.toDto(product))
                .thenReturn(productRes);

        ProductRes result =
                productService.createProduct(productReq);

        assertNotNull(result);
        assertEquals(productRes, result);

        verify(mapper).toProduct(productReq);
        verify(productRepository).save(product);
        verify(mapper).toDto(product);
    }

    @Test
    void getAll_success() {

        Product product1 = new Product();
        Product product2 = new Product();

        ProductRes response1 = new ProductRes();
        ProductRes response2 = new ProductRes();

        when(productRepository.findAll())
                .thenReturn(List.of(product1, product2));

        when(mapper.toDto(product1))
                .thenReturn(response1);

        when(mapper.toDto(product2))
                .thenReturn(response2);

        List<ProductRes> result = productService.getAll();

        assertNotNull(result);
        assertEquals(2, result.size());

        assertEquals(response1, result.get(0));
        assertEquals(response2, result.get(1));

        verify(productRepository).findAll();
        verify(mapper, times(2)).toDto(any(Product.class));
    }

    @Test
    void getAll_whenNoProducts_shouldReturnEmptyList() {

        when(productRepository.findAll())
                .thenReturn(List.of());

        List<ProductRes> result = productService.getAll();

        assertNotNull(result);
        assertTrue(result.isEmpty());

        verify(productRepository).findAll();
        verifyNoInteractions(mapper);
    }

    @Test
    void getById_success() {

        Long productId = 1L;

        when(productRepository.findById(productId))
                .thenReturn(Optional.of(product));

        when(mapper.toDto(product))
                .thenReturn(productRes);

        ProductRes result = productService.getById(productId);

        assertNotNull(result);
        assertEquals(productRes, result);

        verify(productRepository).findById(productId);
        verify(mapper).toDto(product);
    }

    @Test
    void getById_whenProductNotFound_shouldThrowException() {

        Long productId = 100L;

        when(productRepository.findById(productId))
                .thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> productService.getById(productId)
        );

        assertEquals("Product Not found", exception.getMessage());

        verify(productRepository).findById(productId);
        verifyNoInteractions(mapper);
    }
}
