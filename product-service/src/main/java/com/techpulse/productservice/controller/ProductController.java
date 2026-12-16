package com.techpulse.productservice.controller;

import com.techpulse.productservice.dto.ApiResponse;
import com.techpulse.productservice.dto.req.ProductReq;
import com.techpulse.productservice.dto.res.ProductRes;
import com.techpulse.productservice.service.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("products")
@AllArgsConstructor
public class ProductController {


    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ApiResponse<ProductRes>> createProduct(@RequestBody ProductReq productReq){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Product Created", productService.createProduct(productReq)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ProductRes>>> getAll(){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Products fetched", productService.getAll()));
    }

    @GetMapping("{id}")
    public ResponseEntity<ApiResponse<ProductRes>> getById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Product fetched", productService.getById(id)));
    }
}
