package com.lv.ProductService.controller;

import com.lv.ProductService.dto.base.PageResponse;
import com.lv.ProductService.dto.request.ProductVariantRequest;
import com.lv.ProductService.dto.response.ProductVariantListResponse;
import com.lv.ProductService.dto.response.ProductVariantResponse;
import com.lv.ProductService.service.ProductVariantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/product-variants")
@RequiredArgsConstructor
public class ProductVariantController {
    private final ProductVariantService productVariantService;

    @PostMapping
    public ResponseEntity<ProductVariantResponse> create(@Valid @RequestBody ProductVariantRequest request) {
        ProductVariantResponse response = productVariantService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductVariantResponse> update(@PathVariable Long id,
                                                         @Valid @RequestBody ProductVariantRequest request) {
        ProductVariantResponse response = productVariantService.update(id, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductVariantResponse> getDetail(@PathVariable Long id) {
        ProductVariantResponse response = productVariantService.getDetail(id);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        productVariantService.delete(id);
        return ResponseEntity.ok("Delete product variant successfully");
    }

    @PostMapping("/getAllOrSearch")
    public ResponseEntity<PageResponse<ProductVariantListResponse>> list(

            @RequestParam(name = "size", defaultValue = "10")
            int size,

            @RequestParam(name = "page", defaultValue = "0")
            int page,

            @RequestBody ProductVariantRequest request
    ) {

        PageResponse<ProductVariantListResponse> responses =
                productVariantService.getList(size, page, request);

        return ResponseEntity.ok(responses);
    }
}
