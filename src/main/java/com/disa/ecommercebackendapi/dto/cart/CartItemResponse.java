package com.disa.ecommercebackendapi.dto.cart;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class CartItemResponse {

    private String productName;
    private Integer quantity;
    private BigDecimal price;
}
