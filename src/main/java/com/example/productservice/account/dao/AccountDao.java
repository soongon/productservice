package com.example.productservice.account.dao;

import com.example.productservice.account.vo.AccountVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface AccountDao {
    void insertAccount(AccountVo vo);
    AccountVo selectById(@Param("id") String id);
    List<AccountVo> selectAllAccounts();
}