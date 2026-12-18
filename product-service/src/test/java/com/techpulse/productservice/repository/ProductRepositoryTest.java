
package com.techpulse.productservice.repository;

import com.techpulse.productservice.model.Product;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Test
    void saveProduct_success() {

        Product product = new Product();

        Product savedProduct = productRepository.save(product);

        assertNotNull(savedProduct);
        assertNotNull(savedProduct.getId());
    }

    @Test
    void findById_success() {

        Product product = new Product();

        Product savedProduct = productRepository.save(product);

        Optional<Product> result =
                productRepository.findById(savedProduct.getId());

        assertTrue(result.isPresent());
        assertEquals(savedProduct.getId(), result.get().getId());
    }

    @Test
    void findById_whenNotFound_shouldReturnEmpty() {

        Optional<Product> result =
                productRepository.findById(999L);

        assertTrue(result.isEmpty());
    }

    @Test
    void findAll_success() {

        productRepository.save(new Product());
        productRepository.save(new Product());

        List<Product> products = productRepository.findAll();

        assertEquals(2, products.size());
    }

    @Test
    void deleteProduct_success() {

        Product product = productRepository.save(new Product());

        Long id = product.getId();

        productRepository.deleteById(id);

        assertFalse(productRepository.findById(id).isPresent());
    }
}
