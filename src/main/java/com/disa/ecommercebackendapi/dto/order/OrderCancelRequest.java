package com.disa.ecommercebackendapi.dto.order;

import com.disa.ecommercebackendapi.enums.OrderCancelReason;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderCancelRequest {

    private OrderCancelReason cancelReason;
}
