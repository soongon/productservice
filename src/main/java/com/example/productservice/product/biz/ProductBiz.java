package com.example.productservice.product.biz;

import com.example.productservice.product.bio.ProductBio;
import com.example.productservice.product.dao.ProductDao;
import com.example.productservice.product.dto.ProductDto;
import com.example.productservice.product.util.BizUtil;
import com.example.productservice.product.vo.ProductVo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductBiz {

    private final BizUtil bizUtil;
    private final ProductBio productBio;
    private final ProductDao productDao;

    public double calculateFinalRate(double baseRate, String productId) {
        double boost = productBio.getExternalRateBoost(productId);
        return bizUtil.adjustRate(baseRate + boost);
    }

    public void beforeInsertLog(ProductVo vo) {
        System.out.println("📦 상품 등록 전 로그: " + vo);
    }

    public boolean isDuplicateId(String id) {
        return productDao.exists(id);
    }

    public boolean validateNameWithBio(String name) {
        return productBio.isValidProductName(name);
    }

    public ProductVo convertDtoToVo(ProductDto dto) {
        return new ProductVo(
                dto.getId(),
                dto.getName(),
                bizUtil.roundRate(dto.getInterestRate()),
                bizUtil.trimDescription(dto.getDescription())
        );
    }

    // 이미 존재하므로 validate만 수행 (중복 체크 생략)
    public boolean exists(String id) {
        return productDao.exists(id);
    }

    public List<ProductDto> convertListVoToListDto(List<ProductVo> productVos) {
        return productVos.stream()
                .map(vo -> new ProductDto(
                        vo.getId(),
                        vo.getName(),
                        bizUtil.roundRate(vo.getInterestRate()),
                        bizUtil.trimDescription(vo.getDescription())
                ))
                .toList();
    }
}