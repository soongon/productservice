package com.example.productservice.product.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductVo {
    private String id;
    private String name;
    private double interestRate;
    private String description;
}