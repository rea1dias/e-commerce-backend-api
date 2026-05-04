package com.disa.ecommercebackendapi.service.impl;

import com.disa.ecommercebackendapi.config.SecurityService;
import com.disa.ecommercebackendapi.domain.Product;
import com.disa.ecommercebackendapi.domain.User;
import com.disa.ecommercebackendapi.domain.WishList;
import com.disa.ecommercebackendapi.domain.WishListItem;
import com.disa.ecommercebackendapi.dto.wishlist.WishListItemResponse;
import com.disa.ecommercebackendapi.dto.wishlist.WishListResponse;
import com.disa.ecommercebackendapi.exception.NotFoundException;
import com.disa.ecommercebackendapi.mapper.WishListMapper;
import com.disa.ecommercebackendapi.repository.ProductRepository;
import com.disa.ecommercebackendapi.repository.UserRepository;
import com.disa.ecommercebackendapi.repository.WishListRepository;
import com.disa.ecommercebackendapi.service.WishListService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WishListServiceImpl implements WishListService {

    private final WishListRepository wishListRepository;
    private final SecurityService securityService;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final WishListMapper wishListMapper;

    @Override
    public void createWishList(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));
        WishList wishList = WishList.builder()
                .user(user)
                .build();
        wishListRepository.save(wishList);
    }

    @Override
    @Transactional
        public WishListResponse addProductToWishList(Long productId) {
        Long userId = securityService.getCurrentUserId();
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new NotFoundException("Product not found"));

        WishList wishList = wishListRepository.findByUserId(userId)
                        .orElseThrow(() -> new NotFoundException("WishList not found"));

        boolean exists = wishList.getWishlistItems()
                .stream()
                .anyMatch(item -> item.getProduct().getId().equals(product.getId()));
        if (!exists) {
            WishListItem item = wishListMapper.toWishListItem(wishList, product);
            wishList.getWishlistItems().add(item);
            wishListRepository.save(wishList);
        }
        List<WishListItemResponse> itemResponse = wishList.getWishlistItems()
                .stream()
                .map(wishListMapper::toWishListItemResponse)
                .toList();

        return WishListResponse.builder()
                .userId(userId)
                .wishListItemResponses(itemResponse)
                .build();
    }

    @Override
    @Transactional
    public void removeProductFromWishList(Long productId) {
        Long userId = securityService.getCurrentUserId();
        WishList wishList = wishListRepository.findByUserId(userId)
                .orElseThrow(() -> new NotFoundException("WishList not found"));
        boolean removed = wishList.getWishlistItems()
                .removeIf(item -> item.getProduct().getId().equals(productId));
        if (!removed) {
            throw new NotFoundException("WishList not found");
        }
    }


}
