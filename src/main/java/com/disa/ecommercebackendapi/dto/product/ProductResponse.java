package com.disa.ecommercebackendapi.dto.product;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductResponse {

    private String name;
    private String description;
    private BigDecimal price;
}
