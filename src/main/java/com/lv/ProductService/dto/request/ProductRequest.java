package com.lv.ProductService.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequest {
    private String name;
    private String slug;
    private String description;
    private Long categoryId;
    private Long brandId;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public ProductRequest(String name, String slug, String description, Long categoryId, Long brandId, String status) {
        this.name = name;
        this.slug = slug;
        this.description = description;
        this.categoryId = categoryId;
        this.brandId = brandId;
        this.status = status;
    }
}
