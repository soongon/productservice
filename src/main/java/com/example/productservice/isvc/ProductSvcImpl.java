package com.example.productservice.isvc;

import com.example.productservice.dto.ProductDto;
import com.example.productservice.dto.ProductResponse;
import com.example.productservice.svc.ProductSvc;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductSvcImpl implements IProductSvc {

    private final ProductSvc productSvc;

    @Override
    public ProductDto getProduct(String id) {
        return productSvc.getProduct(id);
    }

    @Override
    public ProductResponse registerProduct(ProductDto dto) {
        return productSvc.registerProduct(dto);
    }

    @Override
    public ProductResponse updateProduct(ProductDto dto) {
        return productSvc.updateProduct(dto);
    }
}