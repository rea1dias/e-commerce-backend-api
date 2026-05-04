package com.disa.ecommercebackendapi.service;

import com.disa.ecommercebackendapi.dto.order.OrderCancelRequest;
import com.disa.ecommercebackendapi.dto.order.OrderRequest;
import com.disa.ecommercebackendapi.dto.order.OrderResponse;

public interface OrderService {

    OrderResponse createOrder(OrderRequest request);
    OrderResponse cancelOrder(Long orderId, OrderCancelRequest request);
    OrderResponse paySuccess(Long orderId);
    OrderResponse confirmOrder(Long orderId);




}
