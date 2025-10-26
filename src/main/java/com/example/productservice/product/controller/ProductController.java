package com.example.productservice.product.controller;

import com.example.productservice.product.dto.ProductDto;
import com.example.productservice.product.dto.ProductResponse;
import com.example.productservice.product.isvc.IProductSvc;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final IProductSvc productSvc;

    @GetMapping
    public List<ProductDto> getProducts() {
        return productSvc.getAllProducts();
    }

    @GetMapping("/{id}")
    public ProductDto getProduct(@PathVariable String id) {
        return productSvc.getProduct(id);
    }

    @PostMapping
    public ProductResponse registerProduct(@RequestBody ProductDto dto) {
        return productSvc.registerProduct(dto);
    }

    @PostMapping("/regist-with-account")
    public ProductResponse registWithAccount(@RequestBody ProductDto dto) {
        return productSvc.registWithAccount(dto);
    }

    @PutMapping
    public ProductResponse updateProduct(@RequestBody ProductDto dto) {
        return productSvc.updateProduct(dto);
    }
}