package com.disa.ecommercebackendapi.service.impl;

import com.disa.ecommercebackendapi.config.SecurityService;
import com.disa.ecommercebackendapi.domain.Cart;
import com.disa.ecommercebackendapi.domain.CartItem;
import com.disa.ecommercebackendapi.domain.Product;
import com.disa.ecommercebackendapi.dto.cart.CartResponse;
import com.disa.ecommercebackendapi.exception.BadRequestException;
import com.disa.ecommercebackendapi.exception.NotFoundException;
import com.disa.ecommercebackendapi.mapper.CartMapper;
import com.disa.ecommercebackendapi.repository.CartRepository;
import com.disa.ecommercebackendapi.repository.ProductRepository;
import com.disa.ecommercebackendapi.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final CartMapper cartMapper;
    private final SecurityService securityService;

    @Override
    @Transactional
    public CartResponse addProductToCart(Long productId, Integer quantity) {
        Long userId = securityService.getCurrentUserId();
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new NotFoundException("Cart not found"));
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new NotFoundException("Product not found"));
        cart.getCartItems()
                .stream()
                .filter(item -> item.getProduct().getId().equals(product.getId()))
                .findFirst()
                .ifPresentOrElse(

                        item -> item.setQuantity(item.getQuantity() + quantity),
                        () -> cart.getCartItems().add(
                                cartMapper.toCartItem(cart, product, quantity)));
        List<CartItem> cartItems = cart.getCartItems();
        CartResponse response = cartMapper.toCartResponse(cart);
        BigDecimal totalPrice = cartItems.stream()
                .map(item -> item.getProduct().getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        response.setTotalPrice(totalPrice);
        return response;
    }

    @Override
    @Transactional
    public void removeProductFromCart(Long productId) {
        Long userId = securityService.getCurrentUserId();
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new NotFoundException("Cart not found"));
        CartItem itemToRemove = cart.getCartItems()
                .stream()
                .filter(item -> item.getProduct().getId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Product not found in cart"));
        cart.getCartItems().remove(itemToRemove);
    }

    @Override
    @Transactional(readOnly = true)
    public CartResponse getCart() {
        Long userId = securityService.getCurrentUserId();
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new NotFoundException("Cart not found"));
        List<CartItem> cartItem = cart.getCartItems();
        BigDecimal totalPrice = cartItem.stream()
                .map(item -> item.getProduct().getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        CartResponse response = cartMapper.toCartResponse(cart);
        response.setTotalPrice(totalPrice);
        return response;
    }

    @Override
    @Transactional
    public CartResponse changeQuantity(Long productId, Integer quantity) {

        if (quantity == null || quantity <= 0) {
            throw new BadRequestException("Quantity must be greater than 0");
        }

        Long userId = securityService.getCurrentUserId();

        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new NotFoundException("Cart not found"));

        CartItem cartItem = cart.getCartItems()
                .stream()
                .filter(item -> item.getProduct().getId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Product not found"));

        Product product = cartItem.getProduct();

        if (quantity > product.getStockQuantity()) {
            throw new BadRequestException("Quantity exceeds available stock");
        }
        cartItem.setQuantity(quantity);

        BigDecimal totalPrice = cart.getCartItems().stream()
                .map(item -> item.getProduct().getPrice()
                        .multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        CartResponse response = cartMapper.toCartResponse(cart);
        response.setTotalPrice(totalPrice);
        return response;
    }
}
