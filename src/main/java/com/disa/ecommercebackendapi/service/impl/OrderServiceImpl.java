package com.disa.ecommercebackendapi.service.impl;

import com.disa.ecommercebackendapi.config.SecurityService;
import com.disa.ecommercebackendapi.domain.Order;
import com.disa.ecommercebackendapi.dto.order.OrderCancelRequest;
import com.disa.ecommercebackendapi.dto.order.OrderRequest;
import com.disa.ecommercebackendapi.dto.order.OrderResponse;
import com.disa.ecommercebackendapi.enums.OrderStatus;
import com.disa.ecommercebackendapi.exception.BadRequestException;
import com.disa.ecommercebackendapi.exception.BaseException;
import com.disa.ecommercebackendapi.exception.NotFoundException;
import com.disa.ecommercebackendapi.exception.UnauthorizedException;
import com.disa.ecommercebackendapi.mapper.OrderMapper;
import com.disa.ecommercebackendapi.repository.CartRepository;
import com.disa.ecommercebackendapi.repository.OrderRepository;
import com.disa.ecommercebackendapi.repository.UserRepository;
import com.disa.ecommercebackendapi.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.val;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final OrderMapper orderMapper;
    private final SecurityService securityService;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public OrderResponse createOrder(OrderRequest request) {
        Long userId = securityService.getCurrentUserId();
        val cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new NotFoundException("Cart not found"));

        val cartItems = cart.getCartItems();
        if (cartItems.isEmpty()) {
            throw new NotFoundException("Cart is empty");
        }
        val order = orderMapper.toEntity(request, cart);
        for (val cartItem : cartItems) {
            val orderItem = orderMapper.toOrderItem(cartItem, order);
            order.getItems().add(orderItem);
        }
        val totalPrice = cartItems.
                stream()
                .map(s-> s.getProduct().getPrice().multiply(BigDecimal.valueOf(s.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        order.setTotalPrice(totalPrice);
        cart.getCartItems().clear();
        orderRepository.save(order);
        return orderMapper.toResponse(order);
    }

    @Override
    @Transactional
    public OrderResponse cancelOrder(Long orderId, OrderCancelRequest request) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new NotFoundException("Order not found"));

        Long userId = securityService.getCurrentUserId();

        if (!order.getUser().getId().equals(userId)) {
            throw new UnauthorizedException("You do not own this order");
        }

        if (OrderStatus.SHIPPED.equals(order.getStatus())) {
            throw new BaseException("Order is already shipped");
        }
        order.setStatus(OrderStatus.CANCELLED);
        order.setCancelReason(request.getCancelReason());
        orderRepository.save(order);
        return orderMapper.toResponse(order);
    }

    public OrderResponse paySuccess(Long orderId) {
        Long userId = securityService.getCurrentUserId();

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new NotFoundException("Order not found"));

        if (order.getUser().getId().equals(userId)) {
            throw new UnauthorizedException("You do not own this order");
        }

        if (!order.getStatus().equals(OrderStatus.NEW)) {
            throw new BadRequestException("Order is not new");
        }
        order.setStatus(OrderStatus.PAID);
        orderRepository.save(order);
        return orderMapper.toResponse(order);
    }

    @Override
    public OrderResponse confirmOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new NotFoundException("Order not found"));
        if (!order.getStatus().equals(OrderStatus.PAID)) {
            throw new BadRequestException("Order is not paid");
        }
        order.setStatus(OrderStatus.CONFIRMED);
        orderRepository.save(order);
        return orderMapper.toResponse(order);
    }






}
