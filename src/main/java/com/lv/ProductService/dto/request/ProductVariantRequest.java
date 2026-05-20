package com.lv.ProductService.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductVariantRequest {
    @NotNull(message = "productId is required")
    private Long productId;

    @Pattern(
            regexp = "S|M|L|XL",
            message = "Size invalid"
    )
    @NotBlank(message = "size is required")
    private String size;

    @NotBlank(message = "color is required")
    private String color;

    @NotBlank(message = "color code is required")
    private String colorCode;

    @NotBlank(message = "sku is required")
    private String sku;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false,
            message = "Price must be greater than 0")
    @Digits(integer = 10, fraction = 2,
            message = "Price invalid")
    private BigDecimal price;

    @NotNull(message = "Original price is required")
    @DecimalMin(value = "0.0", inclusive = false,
            message = "Original price must be greater than 0")
    @Digits(integer = 10, fraction = 2,
            message = "Original price invalid")
    private BigDecimal originalPrice;


    @Min(value = 0, message = "Stock quantity must be >= 0")
    private Integer stockQuantity;

    @NotNull(message = "Is active is required")
    private Boolean isActive;
}
