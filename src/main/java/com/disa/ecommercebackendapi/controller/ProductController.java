package com.disa.ecommercebackendapi.controller;

import com.disa.ecommercebackendapi.dto.product.ProductRequest;
import com.disa.ecommercebackendapi.dto.product.ProductResponse;
import com.disa.ecommercebackendapi.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse add(@RequestBody @Valid ProductRequest request) {
        return productService.add(request);
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.OK)
    public void delete(@RequestParam Long productId) {
        productService.delete(productId);
    }



}
