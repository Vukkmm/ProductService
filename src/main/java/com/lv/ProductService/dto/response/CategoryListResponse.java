package com.lv.ProductService.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryListResponse {
    private Long id;
    private String name;
    private String slug;
    private Long parentId;
    private Boolean isActive;
    private Integer sortOrder;
    private String parentName;
}
