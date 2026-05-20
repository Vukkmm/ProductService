package com.lv.ProductService.repository;

import com.lv.ProductService.dto.response.ProductVariantListResponse;
import com.lv.ProductService.entity.ProductVariant;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Optional;

@Repository
public interface ProductVariantRepository extends JpaRepository<ProductVariant, Long> {
    Optional<ProductVariant> findBySku(String sku);
    boolean existsBySkuAndIdNot(String sku, Long id);

    @Query("""
                   SELECT new com.lv.ProductService.dto.response.ProductVariantListResponse
                   (
                       pv.id,
                       pv.productId,
                       pv.size,
                       pv.color,
                       pv.colorCode,
                       pv.sku,
                       pv.price,
                       pv.originalPrice,
                       pv.stockQuantity,
                       pv.isActive,
                       p.name
                   )
                   FROM ProductVariant pv
                   LEFT JOIN Product p
                       ON pv.productId = p.id
            
                   WHERE
            
                       (:productId IS NULL OR
                           pv.productId = :productId
                       )
            
                       AND
            
                   (:size IS NULL OR
                       LOWER(pv.size) = LOWER(CAST(:size AS text))
                   )
            
                   AND
            
                   (:color IS NULL OR
                       LOWER(pv.color) LIKE LOWER(CONCAT('%', CAST(:color AS text), '%'))
                   )
            
                   AND
            
                   (:colorCode IS NULL OR
                       LOWER(pv.colorCode) = LOWER(CAST(:colorCode AS text))
                   )
            
                   AND
            
                   (:sku IS NULL OR
                       LOWER(pv.sku) LIKE LOWER(CONCAT('%', CAST(:sku AS text), '%'))
                   )
                       AND
            
                       (:price IS NULL OR
                           pv.price = :price
                       )
            
                       AND
            
                       (:originalPrice IS NULL OR
                           pv.originalPrice = :originalPrice
                       )
            
                       AND
            
                       (:stockQuantity IS NULL OR
                           pv.stockQuantity = :stockQuantity
                       )
            
                       AND
            
                       (:isActive IS NULL OR
                           pv.isActive = :isActive
                       )
            
            """)
    Page<ProductVariantListResponse> search(
            Pageable pageable,
            Long productId,
            String size,
            String color,
            String colorCode,
            String sku,
            BigDecimal price,
            BigDecimal originalPrice,
            Integer stockQuantity,
            Boolean isActive
    );
}
