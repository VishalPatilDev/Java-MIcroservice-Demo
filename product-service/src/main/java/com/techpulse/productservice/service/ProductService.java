package com.techpulse.productservice.service;

import com.techpulse.productservice.dto.event.ProductEvent;
import com.techpulse.productservice.dto.req.ProductReq;
import com.techpulse.productservice.dto.res.ProductRes;
import com.techpulse.productservice.kafka.ProductProducer;
import com.techpulse.productservice.mapper.ProductMapper;
import com.techpulse.productservice.model.Product;
import com.techpulse.productservice.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper mapper;
    private final ProductProducer productProducer;

    public ProductRes createProduct(ProductReq productReq) {
        Product product = mapper.toProduct(productReq);
        Product savedProduct = productRepository.save(product);
        return mapper.toDto(savedProduct);
    }
    public List<ProductRes> getAll(){
        List<Product> products = productRepository.findAll();
        return products.stream()
                .map(mapper::toDto)
                .toList();
    }
    public ProductRes getById(Long id){
        Product product = productRepository.findById(id).orElseThrow(()->new RuntimeException("Product Not found"));
        return mapper.toDto(product);
    }
}
