package com.disa.ecommercebackendapi.service.impl;

import com.disa.ecommercebackendapi.config.SecurityService;
import com.disa.ecommercebackendapi.domain.Cart;
import com.disa.ecommercebackendapi.domain.Product;
import com.disa.ecommercebackendapi.domain.User;
import com.disa.ecommercebackendapi.dto.product.ProductRequest;
import com.disa.ecommercebackendapi.dto.product.ProductResponse;
import com.disa.ecommercebackendapi.enums.Role;
import com.disa.ecommercebackendapi.exception.BadRequestException;
import com.disa.ecommercebackendapi.exception.NotFoundException;
import com.disa.ecommercebackendapi.mapper.ProductMapper;
import com.disa.ecommercebackendapi.repository.CartItemRepository;
import com.disa.ecommercebackendapi.repository.CartRepository;
import com.disa.ecommercebackendapi.repository.ProductRepository;
import com.disa.ecommercebackendapi.repository.UserRepository;
import com.disa.ecommercebackendapi.service.ProductService;
import lombok.AllArgsConstructor;
import lombok.val;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;
    private final ProductMapper productMapper;
    private final SecurityService securityService;

    @Override
    public ProductResponse add(ProductRequest request) {
        Long userId = securityService.getCurrentUserId();
        val user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));
        if (user.getRole() != Role.USER) {
            throw new BadRequestException("Only sellers can create products");
        }
        val product = productMapper.toEntity(request);
        return productMapper.toResponse(productRepository.save(product));
    }

    @Override
    public List<ProductResponse> getAll(Long userId) {
        return productRepository.findAll()
                .stream()
                .map(productMapper::toResponse)
                .toList();
    }

    @Override
    public void delete(Long productId) {
        Long userId = securityService.getCurrentUserId();
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new NotFoundException("Product not found"));
        if (user.getRole() != Role.USER) {
            throw new BadRequestException("Only sellers can delete products");
        }
        productRepository.delete(product);
    }

    @Override
    public ProductResponse update(Long userId, ProductRequest request, Long productId) {
        val user  = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));
        val product = productRepository.findById(productId)
                .orElseThrow(() -> new NotFoundException("Product not found"));
        if (user.getRole() != Role.USER) {
            throw new BadRequestException("Only sellers can update products");
        }
        productMapper.update(request, product);
        return productMapper.toResponse(productRepository.save(product));
    }
}
