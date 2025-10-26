package com.example.productservice.product.bio;

import org.springframework.stereotype.Component;

@Component
public class ProductBio {

    // 외부 시스템에서 금리 보정 받아오는 흉내
    public double getExternalRateBoost(String productId) {
        if ("1001".equals(productId)) return 0.1;
        return 0.0;
    }

    // 외부 도메인에서 상품명을 검증하는 함수
    public boolean isValidProductName(String name) {
        // 실제 외부 검증이라고 가정
        return !name.toLowerCase().contains("금지");
    }
}