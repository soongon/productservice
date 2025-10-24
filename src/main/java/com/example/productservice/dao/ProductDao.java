package com.example.productservice.dao;

import com.example.productservice.vo.ProductVo;
import org.apache.ibatis.annotations.Mapper;


@Mapper
public interface ProductDao {

    // 상품 조회 (상품번호로 단건 조회)
    ProductVo findById(String id);
    // 상품등록
    void insert(ProductVo vo);
    // 상품이 존재하는지 체크하는 함수
    boolean exists(String id);
    // boolean update(ProductVo vo);
}