package com.lv.ProductService.repository;

import com.lv.ProductService.dto.response.BrandListResponse;
import com.lv.ProductService.dto.response.CategoryListResponse;
import com.lv.ProductService.entity.Brand;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BrandRepository extends JpaRepository<Brand, Long> {
    Optional<Brand> findByName(String name);
    Optional<Brand> findBySlug(String slug);
    boolean existsByNameAndIdNot(String name, Long id);
    boolean existsBySlugAndIdNot(String slug, Long id);


    @Query("""
              SELECT new com.lv.ProductService.dto.response.BrandListResponse
             (d.id, d.name, d.slug, d.logoUrl)
              FROM Brand d
              WHERE  (:name IS NULL OR
                                     LOWER(d.name) LIKE LOWER(CONCAT('%', :name, '%'))
                                 )
            
                                 AND
            
                                 (CAST(:slug AS text) IS NULL OR
                                     LOWER(d.slug) LIKE LOWER(CONCAT('%', CAST(:slug AS text), '%')))
            
                                 AND
            
                                 (:logoUrl IS NULL OR
                                     LOWER(d.logoUrl) LIKE LOWER(:logoUrl)
                                 )
            
            """)
    Page<BrandListResponse> search(Pageable pageable,
                                   String name,
                                   String slug,
                                   String logoUrl);

}
