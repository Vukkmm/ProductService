package com.lv.ProductService.controller;

import com.lv.ProductService.dto.base.PageResponse;
import com.lv.ProductService.dto.request.ProductRequest;
import com.lv.ProductService.dto.response.ProductListResponse;
import com.lv.ProductService.dto.response.ProductResponse;
import com.lv.ProductService.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/product")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ProductResponse> create(@RequestBody ProductRequest request) {
        ProductResponse response = productService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> update(@PathVariable Long id,
                                                   @RequestBody ProductRequest request) {
        ProductResponse response = productService.update(id, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getDetail(@PathVariable Long id) {
        ProductResponse response = productService.getDetail(id);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.ok("Delete category successfully");
    }

    @PostMapping("/getAllOrSearch")
    public ResponseEntity<PageResponse<ProductListResponse>> list(

            @RequestParam(name = "size", defaultValue = "10")
            int size,

            @RequestParam(name = "page", defaultValue = "0")
            int page,

            @RequestBody ProductRequest request
    ) {

        PageResponse<ProductListResponse> responses =
                productService.getList(size, page, request);

        return ResponseEntity.ok(responses);
    }

}
