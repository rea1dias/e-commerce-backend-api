package com.disa.ecommercebackendapi.service;

import com.disa.ecommercebackendapi.dto.product.ProductRequest;
import com.disa.ecommercebackendapi.dto.product.ProductResponse;

import java.util.List;

public interface ProductService {

    ProductResponse add(ProductRequest request);
    void delete(Long productId);
    List<ProductResponse> getAll(Long userId);
    ProductResponse update(Long userId, ProductRequest request, Long productId);

}
