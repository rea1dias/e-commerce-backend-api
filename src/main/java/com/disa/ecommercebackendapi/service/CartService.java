package com.disa.ecommercebackendapi.service;

import com.disa.ecommercebackendapi.dto.cart.CartResponse;

public interface CartService {

    CartResponse addProductToCart(Long productId, Integer quantity);
    void removeProductFromCart(Long productId);
    CartResponse getCart();
    CartResponse changeQuantity(Long productId,Integer quantity);
}
