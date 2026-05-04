package com.disa.ecommercebackendapi.dto.wishlist;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class WishListItemResponse {

    private Long productId;

    private String productName;

    private String productDescription;

    private BigDecimal productPrice;

}
