package com.example.productservice.product.isvc;

import com.example.productservice.product.dto.ProductDto;
import com.example.productservice.product.dto.ProductResponse;

import java.util.List;

public interface IProductSvc {
    List<ProductDto> getAllProducts();
    ProductDto getProduct(String id);
    ProductResponse registerProduct(ProductDto dto);
    ProductResponse registWithAccount(ProductDto dto);
    ProductResponse updateProduct(ProductDto dto);
}