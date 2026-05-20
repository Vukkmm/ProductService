package com.lv.ProductService.repository;

import com.lv.ProductService.dto.response.CategoryListResponse;
import com.lv.ProductService.dto.response.CategoryResponse;
import com.lv.ProductService.entity.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    boolean existsByParentId(Long parentId);
    Optional<Category>findByName(String name);
    Optional<Category>findBySlug(String slug);
    List<Category> findByParentId(Long parentId);
    boolean existsByNameAndIdNot(String name, Long id);
    boolean existsBySlugAndIdNot(String slug, Long id);

    @Modifying
    @Query("DELETE from Category c where c.parentId = :parentId")
    void deleteByParentId(Long parentId);

    @Query(""" 
     SELECT new com.lv.ProductService.dto.response.CategoryResponse
    (c.id, c.name, c.slug, c.parentId, c.isActive, c.sortOrder)
    FROM Category c
    """)
    Page<CategoryResponse> findAllCategory(Pageable pageable);

    @Query("""
              SELECT new com.lv.ProductService.dto.response.CategoryListResponse
             (c.id, c.name, c.slug, c.parentId, c.isActive, c.sortOrder, p.name)
              FROM Category c
              LEFT JOIN Category p\s
                    ON c.parentId = p.id
              WHERE  (:name IS NULL OR
                                     LOWER(c.name) LIKE LOWER(CONCAT('%', :name, '%'))
                                 )
                                                  
                                 AND
            
                                 (:slug IS NULL OR
                                     LOWER(c.slug) LIKE LOWER(CONCAT('%', :slug, '%'))
                                 )
            
                                 AND
            
                                 (:parentId IS NULL OR
                                     c.parentId = :parentId
                                 )
            
                                 AND
            
                                 (:isActive IS NULL OR
                                     c.isActive = :isActive
                                 )
            
                                 AND
            
                                 (:sortOrder IS NULL OR
                                     c.sortOrder = :sortOrder
                                 )
            """)
    Page<CategoryListResponse> search(Pageable pageable,
                                      String name,
                                      String slug,
                                      Long parentId,
                                      Boolean isActive,
                                      Integer sortOrder);


}
