package com.lv.ProductService.service.impl;

import com.lv.ProductService.dto.base.PageResponse;
import com.lv.ProductService.dto.request.BrandRequest;
import com.lv.ProductService.dto.response.BrandListResponse;
import com.lv.ProductService.dto.response.BrandResponse;
import com.lv.ProductService.entity.Brand;
import com.lv.ProductService.exception.BadRequestException;
import com.lv.ProductService.repository.BrandRepository;
import com.lv.ProductService.service.BrandService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BrandServiceImpl implements BrandService {

    private final BrandRepository brandRepository;

    @Transactional
    @Override
    public BrandResponse create(BrandRequest request) {
        Brand brand = new Brand();

        checkExist(null, request.getName(), request.getSlug());

        mapRequestToEntity(brand, request);

        brandRepository.save(brand);
        return convertResponse(brand);
    }

    @Transactional
    @Override
    public BrandResponse update(Long id, BrandRequest request) {
        Brand brand = brandRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Brand ID BAD REQUEST"));

        checkExist(id, request.getName(), request.getSlug());

        mapRequestToEntity(brand, request);

        brandRepository.save(brand);
        return convertResponse(brand);
    }

    @Override
    public BrandResponse getDetail(Long id) {
        Brand brand = brandRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Brand ID BAD REQUEST"));
        return convertResponse(brand);
    }

    @Transactional
    @Override
    public void delete(Long id) {
        Brand brand = brandRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Brand ID BAD REQUEST"));
        brandRepository.delete(brand);
    }

    @Override
    public PageResponse<BrandListResponse>  getList(int size, int page, BrandRequest request) {
        Page<BrandListResponse> responses = brandRepository.search(PageRequest.of(page, size),
                request.getName(),
                request.getSlug(),
                request.getLogoUrl());
        return PageResponse.of(responses.getContent(),responses.getNumberOfElements());
    }

    private void mapRequestToEntity(Brand brand, BrandRequest request) {
        brand.setName(request.getName());
        brand.setSlug(request.getSlug());
        brand.setLogoUrl(request.getLogoUrl());
    }

    private void checkExist(Long id, String name, String slug) {
        boolean isUpdate = id != null;
        if (name != null) {
            boolean exist = isUpdate
                    ? brandRepository.existsByNameAndIdNot(name, id)
                    : brandRepository.findByName(name).isPresent();
            if (exist) {
                throw new BadRequestException("Name brand already exists");
            }
        }

        if (slug != null) {
            boolean exist = isUpdate
                    ? brandRepository.existsBySlugAndIdNot(slug, id)
                    : brandRepository.findBySlug(slug).isPresent();
            if (exist) {
                throw new BadRequestException("Slug brand Bad Request");
            }
        }
    }

    private BrandResponse convertResponse(Brand brand) {
        return new BrandResponse(
                brand.getId(),
                brand.getName(),
                brand.getSlug(),
                brand.getLogoUrl()
        );
    }
}
