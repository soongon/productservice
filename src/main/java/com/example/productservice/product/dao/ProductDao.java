package com.example.productservice.product.dao;

import com.example.productservice.product.vo.ProductVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


@Mapper
public interface ProductDao {

    List<ProductVo> findAll();
    // 상품 조회 (상품번호로 단건 조회)
    ProductVo findById(String id);
    // 상품등록
    void insert(ProductVo vo);
    // 상품이 존재하는지 체크하는 함수
    boolean exists(String id);
    // 상품 업데이트
    void update(ProductVo vo);
}