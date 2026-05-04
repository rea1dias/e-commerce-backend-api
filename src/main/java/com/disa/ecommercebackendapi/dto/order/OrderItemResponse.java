package com.disa.ecommercebackendapi.dto.order;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class OrderItemResponse {

    private Long productId;
    private String productName;

    private BigDecimal price;

    @Size(min = 1)
    private Integer quantity;

}
