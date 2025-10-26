package com.example.productservice.account.vo;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AccountVo {
    private String id;
    private String productId;
    private String accountName;
}
