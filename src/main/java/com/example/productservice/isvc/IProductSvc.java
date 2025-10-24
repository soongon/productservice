package com.example.productservice.isvc;

import com.example.productservice.dto.ProductDto;
import com.example.productservice.dto.ProductResponse;

import java.util.List;

public interface IProductSvc {
    List<ProductDto> getAllProducts();
    ProductDto getProduct(String id);
    ProductResponse registerProduct(ProductDto dto);
    ProductResponse updateProduct(ProductDto dto);
}