package com.lv.ProductService.controller;

import com.lv.ProductService.dto.base.PageResponse;
import com.lv.ProductService.dto.request.BrandRequest;
import com.lv.ProductService.dto.request.CategoryRequest;
import com.lv.ProductService.dto.response.BrandListResponse;
import com.lv.ProductService.dto.response.BrandResponse;
import com.lv.ProductService.dto.response.CategoryListResponse;
import com.lv.ProductService.dto.response.CategoryResponse;
import com.lv.ProductService.service.BrandService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/brand")
@RequiredArgsConstructor
public class BrandController {
    private final BrandService brandService;

    @PostMapping
    public ResponseEntity<BrandResponse> create(@RequestBody BrandRequest request) {
        BrandResponse response = brandService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BrandResponse> update(@PathVariable Long id,
                                                   @RequestBody BrandRequest request) {
        BrandResponse response = brandService.update(id, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BrandResponse> getDetail(@PathVariable Long id) {
        BrandResponse response = brandService.getDetail(id);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        brandService.delete(id);
        return ResponseEntity.ok("Delete category successfully");
    }

    @PostMapping("/getAllOrSearch")
    public ResponseEntity<PageResponse<BrandListResponse>> list(

            @RequestParam(name = "size", defaultValue = "10")
            int size,

            @RequestParam(name = "page", defaultValue = "0")
            int page,

            @RequestBody BrandRequest request
    ) {

        PageResponse<BrandListResponse> responses =
                brandService.getList(size, page, request);

        return ResponseEntity.ok(responses);
    }
}
