package com.lv.ProductService.service;

import com.lv.ProductService.dto.base.PageResponse;
import com.lv.ProductService.dto.request.CategoryRequest;
import com.lv.ProductService.dto.response.CategoryListResponse;
import com.lv.ProductService.dto.response.CategoryResponse;


public interface CategoryService {
    CategoryResponse create(CategoryRequest request);

    CategoryResponse update(Long id, CategoryRequest request);

    CategoryResponse getDetail(Long id);

    void delete(Long id);

    PageResponse<CategoryListResponse> getList (int size, int page, CategoryRequest request) ;
}
