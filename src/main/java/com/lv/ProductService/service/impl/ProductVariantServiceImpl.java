package com.lv.ProductService.service.impl;

import com.lv.ProductService.dto.base.PageResponse;
import com.lv.ProductService.dto.request.ProductVariantRequest;
import com.lv.ProductService.dto.response.ProductVariantListResponse;
import com.lv.ProductService.dto.response.ProductVariantResponse;
import com.lv.ProductService.entity.ProductVariant;
import com.lv.ProductService.exception.BadRequestException;
import com.lv.ProductService.repository.ProductRepository;
import com.lv.ProductService.repository.ProductVariantRepository;
import com.lv.ProductService.service.ProductVariantService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class ProductVariantServiceImpl implements ProductVariantService {
    private final ProductRepository productRepository;
    private final ProductVariantRepository productVariantRepository;


    @Override
    public ProductVariantResponse create(ProductVariantRequest request) {
        checkExists(null, request.getProductId(), request.getSku());

        ProductVariant productVariant = new ProductVariant();
        productVariant.setProductId(request.getProductId());
        productVariant.setSize(request.getSize());
        productVariant.setColor(request.getColor());
        productVariant.setColorCode(request.getColorCode());
        productVariant.setSku(request.getSku());
        productVariant.setPrice(request.getPrice());
        productVariant.setOriginalPrice(request.getOriginalPrice());
        productVariant.setStockQuantity(request.getStockQuantity());
        productVariant.setIsActive(request.getIsActive());

        productVariantRepository.save(productVariant);
        return convertResponse(productVariant);
    }

    @Override
    public ProductVariantResponse update(Long id, ProductVariantRequest request) {
        ProductVariant productVariant = productVariantRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("ID Product BAD REQUEST"));

        checkExists(id, request.getProductId(), request.getSku());

        productVariant.setProductId(request.getProductId());
        productVariant.setSize(request.getSize());
        productVariant.setColor(request.getColor());
        productVariant.setColorCode(request.getColorCode());
        productVariant.setSku(request.getSku());
        productVariant.setPrice(request.getPrice());
        productVariant.setOriginalPrice(request.getOriginalPrice());
        productVariant.setStockQuantity(request.getStockQuantity());
        productVariant.setIsActive(request.getIsActive());

        productVariantRepository.save(productVariant);
        return convertResponse(productVariant);
    }

    @Override
    public ProductVariantResponse getDetail(Long id) {
        ProductVariant productVariant = productVariantRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("ID Product BAD REQUEST"));
        return convertResponse(productVariant);
    }

    @Override
    public void delete(Long id) {
        ProductVariant productVariant = productVariantRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("ID Product BAD REQUEST"));
        productVariantRepository.delete(productVariant);
    }

    @Override
    public PageResponse<ProductVariantListResponse> getList(int size, int page, ProductVariantRequest request) {
        Page<ProductVariantListResponse> responses =
                productVariantRepository.search(
                        PageRequest.of(page, size),

                        request.getProductId(),
                        request.getSize(),
                        request.getColor(),
                        request.getColorCode(),
                        request.getSku(),
                        request.getPrice(),
                        request.getOriginalPrice(),
                        request.getStockQuantity(),
                        request.getIsActive()
                );

        return PageResponse.of(
                responses.getContent(),
                responses.getNumberOfElements()
        );
    }


    private void checkExists(Long id, Long productId, String sku) {

        boolean isUpdate = id != null;

        boolean exist = isUpdate
                ? productVariantRepository.existsBySkuAndIdNot(sku, id)
                : productVariantRepository.findBySku(sku).isPresent();
        if (exist) {
            throw new BadRequestException("Sku product already exists");
        }

        productRepository.findById(productId)
                .orElseThrow(() -> new BadRequestException("product variant not found"));

    }

    private ProductVariantResponse convertResponse(ProductVariant pv) {
        return new ProductVariantResponse(
                pv.getId(),
                pv.getProductId(),
                pv.getSize(),
                pv.getColor(),
                pv.getColorCode(),
                pv.getSku(),
                pv.getPrice(),
                pv.getOriginalPrice(),
                pv.getStockQuantity(),
                pv.getIsActive()
        );
    }
}
