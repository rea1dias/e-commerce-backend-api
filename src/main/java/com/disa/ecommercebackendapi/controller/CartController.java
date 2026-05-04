package com.disa.ecommercebackendapi.controller;

import com.disa.ecommercebackendapi.dto.cart.CartResponse;
import com.disa.ecommercebackendapi.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<CartResponse> addCart(@RequestParam Long productId,
                                                @RequestParam Integer quantity) {
        CartResponse response = cartService.addProductToCart(productId, quantity);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<Void> removeProductFromCart
            (@RequestParam Long productId) {
        cartService.removeProductFromCart(productId);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<CartResponse> getCart() {
        return ResponseEntity.ok(cartService.getCart());
    }

    @PostMapping("/change/{productId}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<CartResponse> changeQuantity(@PathVariable Long productId,
                                                       @RequestParam Integer quantity) {
        return ResponseEntity.ok(cartService.changeQuantity(productId, quantity));
    }



}
