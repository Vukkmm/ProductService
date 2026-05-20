package com.lv.ProductService.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductListResponse {
    private Long id;
    private String name;
    private String slug;
    private String description;
    private Long categoryId;
    private Long brandId;
    private String status;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;
    private String categoryName;
    private String brandName;
}
