package com.example.productservice.account.isvc;

import com.example.productservice.account.svc.AccountSvc;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountSvcImpl implements IAccountSvc {
    private final AccountSvc accountSvc;

    @Override
    public boolean openAccount(String productId, String productName) {
        return accountSvc.openAccount(productId, productName);
    }
}
