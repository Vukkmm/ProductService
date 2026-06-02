package com.lv.ProductService.repository;

import com.lv.ProductService.dto.response.CategoryListResponse;
import com.lv.ProductService.dto.response.ProductListResponse;
import com.lv.ProductService.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findByName(String name);
    Optional<Product> findBySlug(String slug);
    boolean existsByNameAndIdNot(String name, Long id);
    boolean existsBySlugAndIdNot(String slug, Long id);

    @Query("""
            SELECT new com.lv.ProductService.dto.response.ProductListResponse
            (
                p.id,
                p.name,
                p.slug,
                p.description,
                p.categoryId,
                p.brandId,
                p.status,
                p.createdAt,
                p.updatedAt,
                c.name,
                b.name
            )
            FROM Product p
            INNER JOIN Category c
                ON p.categoryId = c.id
            LEFT JOIN Brand b
                ON p.brandId = b.id
            
            WHERE
                (:name IS NULL OR
                    LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%'))
                )
            
                AND
            
                (:slug IS NULL OR
                    LOWER(p.slug) LIKE LOWER(CONCAT('%', :slug, '%'))
                )
            
                AND
            
                (:description IS NULL OR
                    LOWER(p.description) LIKE LOWER(CONCAT('%', :description, '%'))
                )
            
                AND
            
                (:categoryId IS NULL OR
                    p.categoryId = :categoryId
                )
            
                AND
            
                (:brandId IS NULL OR
                    p.brandId = :brandId
                )
            
                AND
            
                (:status IS NULL OR
                    LOWER(p.status) = LOWER(:status)
                )
            
                AND
            
                 (CAST(:createdAt AS timestamp) IS NULL OR
                     p.createdAt >= :createdAt
                 )
            
                 AND
            
                 (CAST(:updatedAt AS timestamp) IS NULL OR
                     p.updatedAt >= :updatedAt
                 )
            """)
    Page<ProductListResponse> search(
            Pageable pageable,
            String name,
            String slug,
            String description,
            Long categoryId,
            Long brandId,
            String status,
            LocalDateTime createdAt,
            LocalDateTime updatedAt
    );

}
