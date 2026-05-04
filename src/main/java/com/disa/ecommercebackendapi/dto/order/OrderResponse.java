package com.disa.ecommercebackendapi.dto.order;

import com.disa.ecommercebackendapi.enums.OrderCancelReason;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class OrderResponse {

    private Long id;

    private Long userId;

    private String status;

    private BigDecimal totalPrice;

    private LocalDateTime createdAt;

    private List<OrderItemResponse> items;

    private OrderCancelReason cancelReason;

}
