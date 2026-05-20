package com.lv.ProductService.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductVariantListResponse {
    private Long id;
    private Long productId;
    private String size;
    private String color;
    private String colorCode;
    private String sku;
    private BigDecimal price;
    private BigDecimal originalPrice;
    private Integer stockQuantity;
    private Boolean isActive;
    private String productName;
}
