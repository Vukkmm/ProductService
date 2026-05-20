package com.lv.ProductService.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryResponse {
    private Long id;
    private String name;
    private String slug;
    private Long parentId;
    private Boolean isActive;
    private Integer sortOrder;
    private List<CategoryResponse> childCategory;

    public CategoryResponse(Long id, String name, String slug, Long parentId, Boolean isActive, Integer sortOrder) {
        this.id = id;
        this.name = name;
        this.slug = slug;
        this.parentId = parentId;
        this.isActive = isActive;
        this.sortOrder = sortOrder;
    }
}
