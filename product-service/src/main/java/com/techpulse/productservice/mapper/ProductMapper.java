package com.techpulse.productservice.mapper;

import com.techpulse.productservice.dto.req.ProductReq;
import com.techpulse.productservice.dto.res.ProductRes;
import com.techpulse.productservice.model.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {
    public ProductRes toDto(Product product){
        return ProductRes.builder()
                .id(product.getId())
                .name(product.getName())
                .price(product.getPrice())
                .quantity(product.getQuantity())
                .build();
    }
    public Product toProduct(ProductReq productReq){
        return Product.builder()
                .name(productReq.getName())
                .price(productReq.getPrice())
                .quantity(productReq.getQuantity())
                .build();
    }
}
