package com.lv.ProductService.controller;

import com.lv.ProductService.dto.base.PageResponse;
import com.lv.ProductService.dto.request.CategoryRequest;
import com.lv.ProductService.dto.response.CategoryListResponse;
import com.lv.ProductService.dto.response.CategoryResponse;
import com.lv.ProductService.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/categories/")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping
    public ResponseEntity<CategoryResponse> create(@RequestBody CategoryRequest request) {
        CategoryResponse response = categoryService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoryResponse> update(@PathVariable Long id,
                                               @RequestBody CategoryRequest request) {
        CategoryResponse response = categoryService.update(id, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponse> getDetail(@PathVariable Long id) {
        CategoryResponse response = categoryService.getDetail(id);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        categoryService.delete(id);
        return ResponseEntity.ok("Delete category successfully");
    }

    @PostMapping("/getAllOrSearch")
    public ResponseEntity<PageResponse<CategoryListResponse>> list(

            @RequestParam(name = "size", defaultValue = "10")
            int size,

            @RequestParam(name = "page", defaultValue = "0")
            int page,

            @RequestBody CategoryRequest request
    ) {

        PageResponse<CategoryListResponse> responses =
                categoryService.getList(size, page, request);

        return ResponseEntity.ok(responses);
    }

}
