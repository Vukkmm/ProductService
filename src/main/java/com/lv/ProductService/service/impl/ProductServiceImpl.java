package com.lv.ProductService.service.impl;

import com.lv.ProductService.dto.base.PageResponse;
import com.lv.ProductService.dto.request.ProductRequest;
import com.lv.ProductService.dto.response.ProductListResponse;
import com.lv.ProductService.dto.response.ProductResponse;
import com.lv.ProductService.entity.Category;
import com.lv.ProductService.entity.Product;
import com.lv.ProductService.exception.BadRequestException;
import com.lv.ProductService.exception.NotFoundException;
import com.lv.ProductService.repository.BrandRepository;
import com.lv.ProductService.repository.CategoryRepository;
import com.lv.ProductService.repository.ProductRepository;
import com.lv.ProductService.service.ProductService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final BrandRepository brandRepository;

    @Transactional
    @Override
    public ProductResponse create(ProductRequest request) {
        Product product = new Product();

        checkExists(null, request.getName(), request.getSlug(), request.getCategoryId(), request.getBrandId());

        product.setName(request.getName());
        product.setSlug(request.getSlug());
        product.setDescription(request.getDescription());
        product.setCategoryId(request.getCategoryId());
        product.setBrandId(request.getBrandId());

        if(request.getStatus() != null) {
            product.setStatus(request.getStatus());
        }

        productRepository.save(product);
        return convertResponse(product);
    }
    @Transactional
    @Override
    public ProductResponse update(Long id, ProductRequest request) {
        Product product = productRepository.findById(id).orElseThrow(
                () -> new BadRequestException("ID Product BAD REQUEST")
        );

        checkExists(id, request.getName(), request.getSlug(), request.getCategoryId(), request.getBrandId());

        product.setName(request.getName());
        product.setSlug(request.getSlug());
        product.setDescription(request.getDescription());
        product.setCategoryId(request.getCategoryId());
        product.setBrandId(request.getBrandId());
        if (request.getStatus() != null) {
            product.setStatus(request.getStatus());
        }
        product.setUpdatedAt(LocalDateTime.now());

        productRepository.save(product);
        return convertResponse(product);
    }

    @Override
    public ProductResponse getDetail(Long id) {
        Product product = productRepository.findById(id).orElseThrow(
                () -> new BadRequestException("ID Product Not Found")
        );
        return convertResponse(product);
    }

    @Transactional
    @Override
    public void delete(Long id) {
        Product product = productRepository.findById(id).orElseThrow(
                () -> new BadRequestException("ID Product Not Found")
        );
        productRepository.delete(product);
    }

    @Override
    public PageResponse<ProductListResponse> getList(int size, int page, ProductRequest request) {
        Page<ProductListResponse> responses = productRepository.search(PageRequest.of(page, size),
                request.getName(),
                request.getSlug(),
                request.getDescription(),
                request.getCategoryId(),
                request.getBrandId(),
                request.getStatus(),
                request.getCreatedAt(),
                request.getUpdatedAt());
        return PageResponse.of(responses.getContent(),responses.getNumberOfElements());
    }

    private void checkExists(Long id, String name, String slug, Long categoryId, Long brandId) {
        boolean isUpdate = id != null;

        if(name != null) {
            boolean exist = isUpdate
                    ? productRepository.existsByNameAndIdNot(name, id)
                    : productRepository.findByName(name).isPresent();
            if(exist) {
                throw new BadRequestException("Name product already exists");
            }
        }

        if(slug != null ) {
            boolean exist = isUpdate
                    ? productRepository.existsBySlugAndIdNot(slug, id)
                    : productRepository.findBySlug(slug).isPresent();
            if (exist) {
                throw new BadRequestException("Slug product already exists");
            }
        }

        if(categoryId == null) {
            throw new BadRequestException("categoryId can not null ");
        }

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new BadRequestException("Category not found"));

        if(category.getParentId() == null) {
            throw new BadRequestException("Cannot assign product to parent category");
        }

        if (brandId != null) {
            brandRepository.findById(brandId).orElseThrow(
                    () -> new NotFoundException("Not found with this brandId")
            );
        }
    }

    private ProductResponse convertResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getSlug(),
                product.getDescription(),
                product.getCategoryId(),
                product.getBrandId(),
                product.getStatus(),
                product.getCreatedAt(),
                product.getUpdatedAt()
        );
    }
}
