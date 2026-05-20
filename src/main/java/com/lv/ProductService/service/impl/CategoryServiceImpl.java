package com.lv.ProductService.service.impl;

import com.lv.ProductService.dto.base.PageResponse;
import com.lv.ProductService.dto.request.CategoryRequest;
import com.lv.ProductService.dto.response.CategoryListResponse;
import com.lv.ProductService.dto.response.CategoryResponse;
import com.lv.ProductService.entity.Category;
import com.lv.ProductService.exception.BadRequestException;
import com.lv.ProductService.repository.CategoryRepository;
import com.lv.ProductService.service.CategoryService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Transactional
    @Override
    public CategoryResponse create(CategoryRequest request) {
        Category category = new Category();

        checkExists(null, request.getName(), request.getSlug(), request.getParentId());

        category.setName(request.getName());
        category.setSlug(request.getSlug());
        category.setParentId(request.getParentId());

        if(request.getIsActive() != null) {
            category.setIsActive(request.getIsActive());
        }
        if(request.getSortOrder() != null) {
            category.setSortOrder(request.getSortOrder());
        }
        categoryRepository.save(category);
        return convertResponse(category, null);
    }

    @Transactional
    @Override
    public CategoryResponse update(Long id, CategoryRequest request) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("ID BAD REQUEST"));

        checkExists(id, request.getName(), request.getSlug(), null);

        category.setName(request.getName());
        category.setSlug(request.getSlug());

        if(request.getIsActive() != null) {
            category.setIsActive(request.getIsActive());
        }
        if(request.getSortOrder() != null) {
            category.setSortOrder(request.getSortOrder());
        }
        categoryRepository.save(category);
        return convertResponse(category, null);
    }

    @Override
    public CategoryResponse getDetail(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("ID BAD REQUEST"));
        if(category.getParentId() != null) {
            return convertResponse(category, null);
        }
        List<Category> childCategories = categoryRepository.findByParentId(category.getId());
        List<CategoryResponse> childResponses = childCategories.stream()
                .map(item -> convertResponse(item, null))
                .toList();
        return convertResponse(category, childResponses);
    }

    @Transactional
    @Override
    public void delete(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("ID BAD REQUEST"));
        if(category.getParentId() == null) {
            categoryRepository.deleteByParentId(category.getId());
        }
        categoryRepository.delete(category);
    }

    @Override
    public PageResponse<CategoryListResponse> getList( int size, int page, CategoryRequest request) {
//        Page<CategoryResponse> responses = isAll ? categoryRepository.findAllCategory(PageRequest.of(page, size))
//                : categoryRepository.search(PageRequest.of(page, size) , keyword);
        Page<CategoryListResponse> responses = categoryRepository.search(PageRequest.of(page, size),
                request.getName(),
                request.getSlug(),
                request.getParentId(),
                request.getIsActive(),
                request.getSortOrder());
        return PageResponse.of(responses.getContent(),responses.getNumberOfElements());
    }

    private void checkExists(Long id, String name, String slug, Long parentId) {
        boolean isUpdate = id != null;

        if (name != null) {
            boolean exist = isUpdate ?
                    categoryRepository.existsByNameAndIdNot(name, id)
                    : categoryRepository.findByName(name).isPresent();
            if (exist) {
                throw new BadRequestException("Name category already exists");
            }
        }

        if (slug != null) {
            boolean exist = isUpdate ?
                    categoryRepository.existsBySlugAndIdNot(slug, id)
                    : categoryRepository.findBySlug(slug).isPresent();
            if (exist) {
                throw new BadRequestException("Slug category already exists");
            }
        }

        if(parentId != null ) {
            categoryRepository.findById(parentId).orElseThrow(
                    () ->  new BadRequestException("ParentId Bad Request")
            );
        }
    }

    private CategoryResponse convertResponse(
            Category category,
            List<CategoryResponse> child
    ) {

        return new CategoryResponse(
                category.getId(),
                category.getName(),
                category.getSlug(),
                category.getParentId(),
                category.getIsActive(),
                category.getSortOrder(),
                category.getParentId() == null ? child : null
        );
    }
}
