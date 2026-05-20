package com.lv.ProductService.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BrandListResponse {
    private Long id;
    private String name;
    private String slug;
    private String logoUrl;
}
