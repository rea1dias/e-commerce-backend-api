package com.disa.ecommercebackendapi.controller;

import com.disa.ecommercebackendapi.dto.order.OrderCancelRequest;
import com.disa.ecommercebackendapi.dto.order.OrderRequest;
import com.disa.ecommercebackendapi.dto.order.OrderResponse;
import com.disa.ecommercebackendapi.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<OrderResponse> createOrder(@RequestBody OrderRequest orderRequest) {
        OrderResponse orderResponse = orderService.createOrder(orderRequest);
        return ResponseEntity.ok(orderResponse);
    }

    @PostMapping("/{orderId}/cancel")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<OrderResponse> cancelOrder(@PathVariable Long orderId, @RequestBody OrderCancelRequest request) {
        OrderResponse response = orderService.cancelOrder(orderId, request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{orderId}/confirm")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<OrderResponse> confirmOrder(@PathVariable Long orderId) {
        OrderResponse response = orderService.confirmOrder(orderId);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/payment/success/{orderId}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<OrderResponse> paySuccess(@PathVariable Long orderId) {
        OrderResponse response = orderService.paySuccess(orderId);
        return ResponseEntity.ok(response);
    }

}
