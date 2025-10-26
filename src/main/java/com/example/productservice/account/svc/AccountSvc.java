package com.example.productservice.account.svc;

import com.example.productservice.account.dao.AccountDao;
import com.example.productservice.account.vo.AccountVo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccountSvc {
    private final AccountDao accountDao;

    public boolean openAccount(String productId, String productName) {
        AccountVo vo = new AccountVo(
                UUID.randomUUID().toString(),
                productId,
                "계좌 - " + productName
        );
        accountDao.insertAccount(vo);
        return true;
    }
}
