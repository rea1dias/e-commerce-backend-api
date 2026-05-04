package com.disa.ecommercebackendapi.service;

import com.disa.ecommercebackendapi.dto.wishlist.WishListResponse;

public interface WishListService {

    void createWishList(Long userId);
    WishListResponse addProductToWishList(Long productId);
    void removeProductFromWishList(Long productId);


}
