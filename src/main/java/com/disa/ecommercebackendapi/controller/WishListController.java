package com.disa.ecommercebackendapi.controller;

import com.disa.ecommercebackendapi.dto.wishlist.WishListResponse;
import com.disa.ecommercebackendapi.service.WishListService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/wishList")
@RequiredArgsConstructor
public class WishListController {

    private final WishListService wishListService;

    @PostMapping("/{productId}")
    public ResponseEntity<WishListResponse> addProductToWishList(@PathVariable Long productId) {
        return ResponseEntity.ok(wishListService.addProductToWishList(productId));
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> deleteProductFromWishList(@PathVariable Long productId) {
        wishListService.removeProductFromWishList(productId);
        return ResponseEntity.ok().build();
    }

}
