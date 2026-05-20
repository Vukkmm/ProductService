package com.lv.ProductService.service;

import com.lv.ProductService.dto.base.PageResponse;
import com.lv.ProductService.dto.request.BrandRequest;
import com.lv.ProductService.dto.response.BrandListResponse;
import com.lv.ProductService.dto.response.BrandResponse;

public interface BrandService {
    BrandResponse create(BrandRequest request);
    BrandResponse update(Long id, BrandRequest request);

    BrandResponse getDetail(Long id);

    void delete(Long id);

    PageResponse<BrandListResponse> getList(int size, int page, BrandRequest request);
}
