package com.example.productservice.isvc;

import com.example.productservice.dto.ProductDto;
import com.example.productservice.dto.ProductResponse;

public interface IProductSvc {
    ProductDto getProduct(String id);
    ProductResponse registerProduct(ProductDto dto);
    ProductResponse updateProduct(ProductDto dto);
}