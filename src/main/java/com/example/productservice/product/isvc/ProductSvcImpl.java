package com.example.productservice.product.isvc;

import com.example.productservice.product.dto.ProductDto;
import com.example.productservice.product.dto.ProductResponse;
import com.example.productservice.product.svc.ProductSvc;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductSvcImpl implements IProductSvc {

    private final ProductSvc productSvc;

    @Override
    public List<ProductDto> getAllProducts() {
        return productSvc.getAllProducts();
    }

    @Override
    public ProductDto getProduct(String id) {
        return productSvc.getProduct(id);
    }

    @Override
    public ProductResponse registerProduct(ProductDto dto) {
        return productSvc.registerProduct(dto);
    }

    @Override
    public ProductResponse registWithAccount(ProductDto dto) {
        return productSvc.registWithAccount(dto);
    }

    @Override
    public ProductResponse updateProduct(ProductDto dto) {
        return productSvc.updateProduct(dto);
    }
}