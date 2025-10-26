package com.example.productservice.product.util;

import org.springframework.stereotype.Component;

@Component
public class BizUtil {

    // 예시: 금리 변환(단위 보정 등)
    public double adjustRate(double rate) {
        return Math.round(rate * 100.0) / 100.0;
    }

    public String trimDescription(String desc) {
        return desc != null ? desc.strip() : "";
    }

    public double roundRate(double rate) {
        return Math.round(rate * 100.0) / 100.0;
    }
}