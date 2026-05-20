package com.lv.ProductService.service;

import com.lv.ProductService.dto.base.PageResponse;
import com.lv.ProductService.dto.request.ProductVariantRequest;
import com.lv.ProductService.dto.response.ProductVariantListResponse;
import com.lv.ProductService.dto.response.ProductVariantResponse;

public interface ProductVariantService {
    ProductVariantResponse create(ProductVariantRequest request);
    ProductVariantResponse update(Long id, ProductVariantRequest request);
    ProductVariantResponse getDetail(Long id);
    void delete(Long id);

    PageResponse<ProductVariantListResponse> getList(int size, int page, ProductVariantRequest request);
}
