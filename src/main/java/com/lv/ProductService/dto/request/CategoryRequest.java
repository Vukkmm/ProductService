package com.lv.ProductService.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryRequest {
    private String name;
    private String slug;
    private Long parentId;
    private Boolean isActive;
    private Integer sortOrder;

    public CategoryRequest(String name, String slug, Boolean isActive, Integer sortOrder) {
        this.name = name;
        this.slug = slug;
        this.isActive = isActive;
        this.sortOrder = sortOrder;
    }
}
