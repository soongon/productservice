package com.example.productservice.product.bio;

import com.example.productservice.account.isvc.IAccountSvc;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AccountBio {
    private final IAccountSvc accountSvc;

    public boolean createAccountForProduct(String productId, String productName) {
        return accountSvc.openAccount(productId, productName);
    }
}
