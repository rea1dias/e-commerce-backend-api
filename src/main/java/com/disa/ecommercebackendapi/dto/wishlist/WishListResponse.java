package com.disa.ecommercebackendapi.dto.wishlist;

import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class WishListResponse {

    private Long userId;

    private List<WishListItemResponse> wishListItemResponses;

}
