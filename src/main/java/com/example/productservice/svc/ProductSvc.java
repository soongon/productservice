package com.example.productservice.svc;

import com.example.productservice.biz.ProductBiz;
import com.example.productservice.dao.ProductDao;
import com.example.productservice.dto.ProductDto;
import com.example.productservice.dto.ProductResponse;
import com.example.productservice.vo.ProductVo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductSvc {

    private final ProductDao productDao;
    private final ProductBiz productBiz;

    public List<ProductDto> getAllProducts() {
        // dao를 통해 전체 상품 목록 가져온다.
        List<ProductVo> productVos = productDao.findAll();

        // vo 를 dto 로 변경 (biz 를 사용)
        return productBiz.convertListVoToListDto(productVos);
    }

    public ProductDto getProduct(String id) {
        ProductVo vo = productDao.findById(id);
        if (vo == null) return null;

        double finalRate = productBiz.calculateFinalRate(vo.getInterestRate(), id);
        return new ProductDto(vo.getId(), vo.getName(), finalRate, vo.getDescription());
    }

    public ProductResponse registerProduct(ProductDto dto) {
        if (productBiz.isDuplicateId(dto.getId())) {
            return new ProductResponse(false, "이미 존재하는 상품 ID입니다.");
        }

        if (!productBiz.validateNameWithBio(dto.getName())) {
            return new ProductResponse(false, "상품명이 외부 정책에 위배됩니다.");
        }

        ProductVo vo = productBiz.convertDtoToVo(dto);
        productDao.insert(vo);
        return new ProductResponse(true, "상품이 정상 등록되었습니다.");
    }

    public ProductResponse updateProduct(ProductDto dto) {

        // 존재 여부 확인
        if (!productBiz.exists(dto.getId())) {
            return new ProductResponse(false, "존재하지 않는 상품 ID입니다.");
        }

        // 상품명 유효성 검사
        if (!productBiz.validateNameWithBio(dto.getName())) {
            return new ProductResponse(false, "상품명이 외부 정책에 위배됩니다.");
        }

        // DTO -> VO 변환
        ProductVo vo = productBiz.convertDtoToVo(dto);

        try {
            // 업데이트 실행 (MyBatis 매퍼 리턴타입: void)
            productDao.update(vo);
            return new ProductResponse(true, "상품 정보가 성공적으로 수정되었습니다.");

        } catch (Exception e) {
            // 예외 발생 시 실패 처리
            return new ProductResponse(false, "상품 수정 중 오류가 발생했습니다: " + e.getMessage());
        }
    }
}