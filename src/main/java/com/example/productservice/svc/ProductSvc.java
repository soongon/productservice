package com.example.productservice.svc;

import com.example.productservice.biz.ProductBiz;
import com.example.productservice.dao.ProductDao;
import com.example.productservice.dto.ProductDto;
import com.example.productservice.dto.ProductResponse;
import com.example.productservice.vo.ProductVo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductSvc {

    private final ProductDao productDao;
    private final ProductBiz productBiz;

    public ProductDto getProduct(String id) {
        ProductVo vo = productDao.findById(id);
        if (vo == null) return null;

        double finalRate = productBiz.calculateFinalRate(vo.getInterestRate(), id);
        return new ProductDto(vo.getId(), vo.getName(), finalRate, vo.getDescription());
    }

    public ProductResponse registerProduct(ProductDto dto) {
//        if (productBiz.isDuplicateId(dto.getId())) {
//            return new ProductResponse(false, "이미 존재하는 상품 ID입니다.");
//        }
//
//        if (!productBiz.validateNameWithBio(dto.getName())) {
//            return new ProductResponse(false, "상품명이 외부 정책에 위배됩니다.");
//        }

        ProductVo vo = productBiz.convertDtoToVo(dto);
        productDao.insert(vo);
        return new ProductResponse(true, "상품이 정상 등록되었습니다.");
    }

    public ProductResponse updateProduct(ProductDto dto) {
        if (!productBiz.exists(dto.getId())) {
            return new ProductResponse(false, "존재하지 않는 상품 ID입니다.");
        }

        if (!productBiz.validateNameWithBio(dto.getName())) {
            return new ProductResponse(false, "상품명이 외부 정책에 위배됩니다.");
        }

        ProductVo vo = productBiz.convertDtoToVo(dto);
        //boolean result = productDao.update(vo);
        boolean result = true;
        return result
                ? new ProductResponse(true, "상품 정보가 성공적으로 수정되었습니다.")
                : new ProductResponse(false, "상품 수정 실패");
    }
}