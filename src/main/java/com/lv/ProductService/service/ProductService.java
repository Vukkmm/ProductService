package com.lv.ProductService.service;

import com.lv.ProductService.dto.base.PageResponse;
import com.lv.ProductService.dto.request.ProductRequest;
import com.lv.ProductService.dto.response.ProductListResponse;
import com.lv.ProductService.dto.response.ProductResponse;

public interface ProductService {
    ProductResponse create(ProductRequest request);

    ProductResponse update(Long id, ProductRequest request);

    ProductResponse getDetail(Long id);

    void delete(Long id);

    PageResponse<ProductListResponse> getList(int size, int page, ProductRequest request);
}
